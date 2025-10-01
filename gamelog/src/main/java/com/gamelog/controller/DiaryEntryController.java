package com.gamelog.controller;

import com.gamelog.dto.DiaryEntryDTO;
import com.gamelog.dto.DiaryEntryForm;
import com.gamelog.entity.DiaryEntry;
import com.gamelog.entity.User;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.DiaryEntryRepository;
import com.gamelog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class DiaryEntryController {
    @Autowired
    private DiaryEntryRepository diaryEntryRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/diaryEntries")
    public ResponseEntity<?> addDiaryEntry(@RequestBody DiaryEntryForm diaryEntryForm){
        String username = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }

        User user = userOptional.get();

        DiaryEntry diaryEntry = new DiaryEntry(diaryEntryForm, user);
        diaryEntryRepository.save(diaryEntry);

        URI location = UriComponentsBuilder.fromUriString("/api/diaryEntries/{diaryEntryId}").build(diaryEntry.getId());

        return ResponseEntity.created(location).build();
    }

    @GetMapping("/diaryEntries/{entryId}")
    public DiaryEntryDTO getDiaryEntry(@PathVariable @NonNull Long entryId){
        Optional<DiaryEntry> entryOptional = diaryEntryRepository.findById(entryId);
        if(entryOptional.isEmpty()){
            throw new GenericNotFoundException("Diary entry not found.");
        }

        return new DiaryEntryDTO(entryOptional.get());
    }

    @GetMapping("/diaryEntries")
    public List<DiaryEntryDTO> getDiaryEntries(@RequestParam Long userId){
        Optional<List<DiaryEntry>> entries = diaryEntryRepository.findByUserId(userId);
        if(entries.isEmpty()){
            throw new GenericNotFoundException("Diary entries not found.");
        }

        return entries.get().stream().map(DiaryEntryDTO::new).collect(Collectors.toList());
    }

    @PatchMapping("/diaryEntries/{entryId}")
    public ResponseEntity<?> updateReview(@PathVariable @NonNull Long entryId, @RequestBody DiaryEntryForm diaryEntryForm){
        Optional<DiaryEntry> diaryEntryOptional = diaryEntryRepository.findById(entryId);
        if(diaryEntryOptional.isEmpty()){
            throw new GenericNotFoundException("Diary entry not found for id: " + entryId);
        }
        DiaryEntry diaryEntry = diaryEntryOptional.get();
        if(!Objects.equals(SecurityContextHolder.getContext().getAuthentication().getName(), diaryEntry.getUser().getUsername())){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        diaryEntry.setRating(diaryEntryForm.getRating());
        diaryEntryRepository.save(diaryEntry);
        URI location = UriComponentsBuilder.fromPath("/api/diaryEntries/{entryId}").build(diaryEntry.getId());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).header("Location", String.valueOf(location)).build();
    }

    @DeleteMapping("/diaryEntries/{entryId}")
    public ResponseEntity<?> deleteDiaryEntry(@PathVariable @NonNull Long entryId){
        Optional<DiaryEntry> diaryEntryOptional = diaryEntryRepository.findById(entryId);
        if(diaryEntryOptional.isEmpty()){
            throw new GenericNotFoundException("Diary entry not found for id: " + entryId);
        }
        DiaryEntry diaryEntry = diaryEntryOptional.get();
        if(!Objects.equals(SecurityContextHolder.getContext().getAuthentication().getName(), diaryEntry.getUser().getUsername())){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        diaryEntryRepository.delete(diaryEntry);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
