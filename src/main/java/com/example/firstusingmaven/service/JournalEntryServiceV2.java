package com.example.firstusingmaven.service;

import com.example.firstusingmaven.entity.journalEntryV2;
import com.example.firstusingmaven.repository.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryServiceV2 {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public void saveEntry(journalEntryV2 entry) {
        journalEntryRepository.save(entry);
    }

    public List<journalEntryV2> getAll() {
        return journalEntryRepository.findAll();
    }

    public Optional<journalEntryV2> getById(String id) {
        return journalEntryRepository.findById(id);
    }

    public void deleteById(String id) {
        journalEntryRepository.deleteById(id);
    }

    public journalEntryV2 updateEntry(String id, journalEntryV2 updatedEntry) {
        journalEntryV2 existing = journalEntryRepository.findById(id).orElse(null);
        if (existing != null) {
            if (updatedEntry.getTitle() != null) {
                existing.setTitle(updatedEntry.getTitle());
            }
            if (updatedEntry.getContent() != null) {
                existing.setContent(updatedEntry.getContent());
            }
            if (updatedEntry.getDate() != null) {
                existing.setDate(updatedEntry.getDate());
            }
            return journalEntryRepository.save(existing);
        }
        return null;
    }

}
