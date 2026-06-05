package com.gamelog.GameLog.Service;

import com.gamelog.GameLog.Entity.Game;
import com.gamelog.GameLog.Entity.GameState;
import com.gamelog.GameLog.Entity.Platform;
import com.gamelog.GameLog.Entity.User;
import com.gamelog.GameLog.Exception.ResourceNotFoundException;
import com.gamelog.GameLog.Repository.GameRepository;
import com.gamelog.GameLog.Repository.GameStateRepository;
import com.gamelog.GameLog.Repository.PlatformRepository;
import com.gamelog.GameLog.Repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;
    private final UserRepository userRepository;
    private final PlatformRepository platformRepository;
    private final GameStateRepository gameStateRepository;

    public GameServiceImpl(GameRepository gameRepository, UserRepository userRepository, PlatformRepository platformRepository, GameStateRepository gameStateRepository) {
        this.gameRepository = gameRepository;
        this.userRepository = userRepository;
        this.platformRepository = platformRepository;
        this.gameStateRepository = gameStateRepository;
    }

    @Override
    public Game save(Game game) {
        Integer userId = game.getUser() != null ? game.getUser().getUserId() : null;
        Integer platformId = game.getPlatform() != null ? game.getPlatform().getPlatformId() : null;
        Integer gameStateId = game.getGameState() != null ? game.getGameState().getGameStateId() : null;

        if (userId == null || platformId == null || gameStateId == null) {
            throw new IllegalArgumentException("Game must include user, platform and game state ids");
        }

        User user = userRepository.findById(userId).orElseThrow(
                () -> new ResourceNotFoundException("User with ID " + userId + " not found"));
        Platform platform = platformRepository.findById(platformId).orElseThrow(
                () -> new ResourceNotFoundException("Platform with ID " + platformId + " not found"));
        GameState gameState = gameStateRepository.findById(gameStateId).orElseThrow(
                () -> new ResourceNotFoundException("GameState with ID " + gameStateId + " not found"));

        game.setUser(user);
        game.setPlatform(platform);
        game.setGameState(gameState);

        return gameRepository.save(game);
    }

    @Override
    public List<Game> findAll() {
        return gameRepository.findAll();
    }

    @Override
    public Game findById(Integer gameId) {
        return gameRepository.findById(gameId).orElseThrow(
                () -> new ResourceNotFoundException("Game with ID " + gameId + " not found"));
    }

    @Override
    public List<Game> findByUserId(Integer userId) {
        return gameRepository.findByUserUserId(userId);
    }

    @Override
    public void deleteById(Integer gameId) {
        gameRepository.deleteById(gameId);
    }

    @Override
    public Game update(Game game) {
        return save(game);
    }
}
