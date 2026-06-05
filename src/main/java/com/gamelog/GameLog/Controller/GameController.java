package com.gamelog.GameLog.Controller;

import com.gamelog.GameLog.Dto.GameRequestDto;
import com.gamelog.GameLog.Dto.GameSummaryDto;
import com.gamelog.GameLog.Entity.Game;
import com.gamelog.GameLog.Entity.GameState;
import com.gamelog.GameLog.Entity.Platform;
import com.gamelog.GameLog.Entity.User;
import com.gamelog.GameLog.Service.GameService;
import com.gamelog.GameLog.Service.UserService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "http://localhost:4200")
public class GameController {

    private final GameService gameService;
    private final UserService userService;

    public GameController(GameService gameService, UserService userService) {
        this.gameService = gameService;
        this.userService = userService;
    }

    @PostMapping
    public GameSummaryDto save(@RequestBody GameRequestDto request, Authentication authentication) {
        User currentUser = currentUser(authentication);
        Game game = toEntity(request);
        game.setUser(currentUser);
        return GameSummaryDto.fromEntity(gameService.save(game));
    }

    @GetMapping
    public List<GameSummaryDto> findAll(Authentication authentication) {
        User currentUser = currentUser(authentication);
        return gameService.findByUserId(currentUser.getUserId()).stream().map(GameSummaryDto::fromEntity).toList();
    }

    @GetMapping("/{gameId}")
    public GameSummaryDto findById(@PathVariable Integer gameId, Authentication authentication) {
        Game game = gameService.findById(gameId);
        ensureOwnedByCurrentUser(game, authentication);
        return GameSummaryDto.fromEntity(game);
    }

    @GetMapping("/me")
    public List<GameSummaryDto> findMyGames(Authentication authentication) {
        User currentUser = currentUser(authentication);
        return gameService.findByUserId(currentUser.getUserId()).stream().map(GameSummaryDto::fromEntity).toList();
    }

    @DeleteMapping("/{gameId}")
    public void deleteById(@PathVariable Integer gameId, Authentication authentication) {
        Game game = gameService.findById(gameId);
        ensureOwnedByCurrentUser(game, authentication);
        gameService.deleteById(gameId);
    }

    @PutMapping
    public GameSummaryDto update(@RequestBody GameRequestDto request, Authentication authentication) {
        Game existing = gameService.findById(request.getGameId());
        ensureOwnedByCurrentUser(existing, authentication);
        Game game = toEntity(request);
        game.setGameId(request.getGameId());
        game.setUser(existing.getUser());
        return GameSummaryDto.fromEntity(gameService.update(game));
    }

    private Game toEntity(GameRequestDto request) {
        Game game = new Game();
        game.setGameTitle(request.getGameTitle());
        game.setHoursTaken(request.getHoursTaken());
        game.setNote(request.getNote());
        game.setFinishedDate(request.getFinishedDate());
        game.setImageUrl(request.getImageUrl());

        Platform platform = new Platform();
        platform.setPlatformId(request.getPlatformId());
        game.setPlatform(platform);

        GameState gameState = new GameState();
        gameState.setGameStateId(request.getGameStateId());
        game.setGameState(gameState);

        return game;
    }

    private User currentUser(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            throw new AccessDeniedException("Missing authentication");
        }
        return userService.findByEmail(authentication.getName());
    }

    private void ensureOwnedByCurrentUser(Game game, Authentication authentication) {
        User currentUser = currentUser(authentication);
        if (game.getUser() == null || game.getUser().getUserId() == null || !game.getUser().getUserId().equals(currentUser.getUserId())) {
            throw new AccessDeniedException("You can only access your own games");
        }
    }
}
