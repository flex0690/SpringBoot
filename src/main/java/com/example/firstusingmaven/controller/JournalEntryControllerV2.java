package com.example.firstusingmaven.controller;
import com.example.firstusingmaven.entity.journalEntry;
import com.example.firstusingmaven.entity.journalEntryV2;
import com.example.firstusingmaven.service.JournalEntryServiceV2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/V2/journal")
public class JournalEntryControllerV2 {

    private final Map<Long, journalEntry> journalEntries = new HashMap<>();

    @Autowired
    private JournalEntryServiceV2 journalEntryServiceV2;


    @GetMapping()
    public List<journalEntryV2> getAll() {
        return journalEntryServiceV2.getAll();
    }

    @PostMapping()
    public ResponseEntity<journalEntryV2> createJournalEntry(@RequestBody journalEntryV2 journalEntry) {
        try {
            journalEntryServiceV2.saveEntry(journalEntry);
            return new ResponseEntity<>(journalEntry, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("id/{myId}")
    public ResponseEntity<journalEntryV2> getJournalEntryById(@PathVariable String myId) {
        Optional<journalEntryV2> journalEntryById =  journalEntryServiceV2.getById(myId);
        return journalEntryById.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("id/{myId}")
    public Boolean deleteJournalEntryById(@PathVariable String myId) {
        journalEntryServiceV2.deleteById(myId);
        return true;
    }

    @PatchMapping("id/{myId}")
    public journalEntryV2 updateJournalEntryById(@PathVariable String myId, @RequestBody journalEntryV2 journalEntry) {
        return journalEntryServiceV2.updateEntry(myId, journalEntry);
    }
}
