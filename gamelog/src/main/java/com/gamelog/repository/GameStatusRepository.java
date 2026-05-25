package com.gamelog.repository;

import com.gamelog.dto.GameStatusDTO;
import com.gamelog.entity.GameStatus;
import com.gamelog.entity.GameStatusTypes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GameStatusRepository extends JpaRepository<GameStatus, Long> {
    Optional<GameStatus> findByUserIdAndGameId(Long userId, Long gameId);
    Page<GameStatusDTO> findByUserIdAndGameStatusNot(Long userId, GameStatusTypes excluded, Pageable pageable);
    Page<GameStatusDTO> findByUserIdAndGameStatus(Long userId, GameStatusTypes excluded, Pageable pageable);

    Integer countByUserIdAndGameStatusNot(Long userId, GameStatusTypes excluded);
}
