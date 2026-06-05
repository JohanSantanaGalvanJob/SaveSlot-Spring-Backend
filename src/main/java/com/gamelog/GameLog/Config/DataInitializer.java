package com.gamelog.GameLog.Config;

import com.gamelog.GameLog.Entity.GameState;
import com.gamelog.GameLog.Repository.GameStateRepository;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final GameStateRepository gameStateRepository;

    public DataInitializer(GameStateRepository gameStateRepository) {
        this.gameStateRepository = gameStateRepository;
    }

    @Override
    public void run(String... args) {
        List<String> defaultStates = List.of("Terminado", "A medias", "Empezado", "Sin empezar");
        Set<String> existingStates = gameStateRepository.findAll().stream()
                .map(GameState::getGameStateName)
                .filter(name -> name != null)
                .map(String::toLowerCase)
                .collect(Collectors.toSet());
        defaultStates.forEach(state -> {
            if (!existingStates.contains(state.toLowerCase())) {
                GameState gameState = new GameState();
                gameState.setGameStateName(state);
                gameStateRepository.save(gameState);
            }
        });
    }
}
