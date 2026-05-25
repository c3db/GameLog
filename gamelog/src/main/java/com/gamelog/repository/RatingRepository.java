package com.gamelog.repository;

import com.gamelog.entity.GameStatusTypes;
import com.gamelog.entity.Rating;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
//    Optional<Rating> findByUserIdAndGameId(Long userId, Long gameId);
    @Query("SELECT AVG(r.rating) FROM Rating r JOIN r.gameStatus gs WHERE r.gameId = :gameId AND gs IS NOT NULL AND gs.gameStatus <> :excluded")
    Double calculateAverageRating(@Param("gameId") Long gameId, @Param("excluded")GameStatusTypes excluded);

    Long countByGameIdAndGameStatus_GameStatusNot(Long gameId, GameStatusTypes excluded);

    @Query("SELECT r.gameId, COUNT(r) as count FROM Rating r WHERE r.date >= :since GROUP BY r.gameId ORDER BY count DESC")
    Page<Long> findTopGamesSince(@Param("since") Timestamp since, Pageable pageable);
}
