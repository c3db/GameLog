package com.gamelog.repository;

import com.gamelog.entity.GameStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GameStatusRepository extends JpaRepository<GameStatus, Long> {
    Optional<GameStatus> findByUserIdAndGameId(Long userId, Long gameId);
}
