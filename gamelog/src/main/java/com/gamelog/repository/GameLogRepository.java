package com.gamelog.repository;

import com.gamelog.entity.GameLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GameLogRepository extends JpaRepository<GameLog, Long> {
    Optional<GameLog> findByUserIdAndGameId(Long userId, Long gameId);
}
