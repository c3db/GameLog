package com.gamelog.repository;

import com.gamelog.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    Optional<List<Rating>> findByUserId(Long userId);

    Optional<Rating> findByUserIdAndGameId(Long userId, Long gameId);
}
