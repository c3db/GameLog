package com.gamelog.repository;

import com.gamelog.dto.ReviewDTO;
import com.gamelog.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    Page<ReviewDTO> findByGameId(Long gameId, Pageable pageable);
    Page<ReviewDTO> findByUserIdAndGameId(Long userId, Long gameId, Pageable pageable);
}