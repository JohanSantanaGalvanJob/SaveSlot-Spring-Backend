package com.gamelog.GameLog.Repository;

import com.gamelog.GameLog.Entity.Game;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<Game, Integer> {
    @Override
    @EntityGraph(attributePaths = {"user", "platform", "gameState"})
    List<Game> findAll();

    @Override
    @EntityGraph(attributePaths = {"user", "platform", "gameState"})
    Optional<Game> findById(Integer id);

    @EntityGraph(attributePaths = {"user", "platform", "gameState"})
    List<Game> findByUserUserId(Integer userId);
}
