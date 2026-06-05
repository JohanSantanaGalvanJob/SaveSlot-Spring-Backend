package com.gamelog.GameLog.Service;

import com.gamelog.GameLog.Entity.Game;
import java.util.List;

public interface GameService {
    Game save(Game game);
    List<Game> findAll();
    Game findById(Integer gameId);
    List<Game> findByUserId(Integer userId);
    void deleteById(Integer gameId);
    Game update(Game game);
}
