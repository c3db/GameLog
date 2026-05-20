package com.gamelog.repository;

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

    @Query("SELECT AVG(r.rating) FROM Rating r WHERE r.gameId = ?1")
    Double calculateAverageRating(Long gameId);

    Long countByGameId(Long gameId);

    @Query("SELECT r.gameId, COUNT(r) as count FROM Rating r WHERE r.date >= :since GROUP BY r.gameId ORDER BY count DESC")
    Page<Long> findTopGamesSince(@Param("since") Timestamp since, Pageable pageable);
}
