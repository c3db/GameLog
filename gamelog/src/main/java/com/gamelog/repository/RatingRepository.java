package com.gamelog.repository;

import com.gamelog.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    Optional<Set<Rating>> findByGameId(Long gameId);

    Optional<Rating> findByUserIdAndGameId(Long userId, Long gameId);
}
