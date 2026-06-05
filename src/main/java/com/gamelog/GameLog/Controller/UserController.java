/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gamelog.GameLog.Controller;

import com.gamelog.GameLog.Dto.GameSummaryDto;
import com.gamelog.GameLog.Entity.User;
import com.gamelog.GameLog.Service.GameService;
import com.gamelog.GameLog.Service.UserService;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author johan
 */

@RestController
//http://localhost:8080/api/users
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {
    
    private final UserService userService;
    private final GameService gameService;

    public UserController(UserService userService, GameService gameService) {
        this.userService = userService;
        this.gameService = gameService;
    }
    
    @PostMapping
    public User save(@RequestBody User pUser){
        return userService.save(pUser);
    }
    
    @GetMapping
    public List<User> findAll(Authentication authentication){
        return List.of(currentUser(authentication));
    }
    
    @GetMapping("/{pUserId}")
    public User findById(@PathVariable Integer pUserId, Authentication authentication){
        User currentUser = currentUser(authentication);
        if (!currentUser.getUserId().equals(pUserId)) {
            throw new AccessDeniedException("You can only access your own profile");
        }
        return currentUser;
    }
    
    @DeleteMapping("/{pUserId}")
    public void deleteById(@PathVariable Integer pUserId, Authentication authentication){
        User currentUser = currentUser(authentication);
        if (!currentUser.getUserId().equals(pUserId)) {
            throw new AccessDeniedException("You can only delete your own account");
        }
        userService.deleteById(pUserId);
    }

    @GetMapping("/{pUserId}/games")
    public List<GameSummaryDto> findGamesByUser(@PathVariable Integer pUserId, Authentication authentication) {
        User currentUser = currentUser(authentication);
        if (!currentUser.getUserId().equals(pUserId)) {
            throw new AccessDeniedException("You can only access your own games");
        }
        return gameService.findByUserId(pUserId).stream().map(GameSummaryDto::fromEntity).toList();
    }

    @GetMapping("/me")
    public User me(Authentication authentication) {
        return currentUser(authentication);
    }

    @GetMapping("/me/games")
    public List<GameSummaryDto> myGames(Authentication authentication) {
        User currentUser = currentUser(authentication);
        return gameService.findByUserId(currentUser.getUserId()).stream().map(GameSummaryDto::fromEntity).toList();
    }
    
    @PutMapping
    public User updateUser(@RequestBody User pUser, Authentication authentication){
        User currentUser = currentUser(authentication);
        if (!currentUser.getUserId().equals(pUser.getUserId())) {
            throw new AccessDeniedException("You can only update your own account");
        }
        User lUserDb = userService.findById(pUser.getUserId());
        lUserDb.setName(pUser.getName());
        lUserDb.setEmail(pUser.getEmail());
        if (pUser.getPassword() != null) {
            lUserDb.setPassword(pUser.getPassword());
        }
        return userService.update(lUserDb);
    }

    private User currentUser(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            throw new AccessDeniedException("Missing authentication");
        }
        return userService.findByEmail(authentication.getName());
    }
    
}
