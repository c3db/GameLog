package com.gamelog.repository;

import com.gamelog.entity.DiaryEntry;
import com.gamelog.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DiaryEntryRepository extends JpaRepository<DiaryEntry, Long> {
    Optional<List<DiaryEntry>> findByUserId(Long userId);
}
