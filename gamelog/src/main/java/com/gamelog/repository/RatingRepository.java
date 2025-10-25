package com.gamelog.repository;

import com.gamelog.entity.Rating;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    Optional<Rating> findByUserIdAndGameId(Long userId, Long gameId);

    Page<Rating> findByGameId(Long gameId, Pageable pageable);

    @Query("SELECT AVG(e.rating) FROM Rating e WHERE e.gameId = ?1")
    Double calculateAverageRating(Long gameId);

    Long countByGameId(Long gameId);
}
