package com.gamelog.repository;

import com.gamelog.dto.DiaryEntryDTO;
import com.gamelog.entity.DiaryEntry;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiaryEntryRepository extends JpaRepository<DiaryEntry, Long> {
    Page<DiaryEntryDTO> findByUserId(Long userId, Pageable pageable);
}
