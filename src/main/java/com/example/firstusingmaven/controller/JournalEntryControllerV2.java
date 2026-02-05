package com.example.firstusingmaven.controller;
import com.example.firstusingmaven.entity.journalEntry;
import com.example.firstusingmaven.entity.journalEntryV2;
import com.example.firstusingmaven.service.JournalEntryServiceV2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    public Boolean createJournalEntry(@RequestBody journalEntryV2 journalEntry) {
        journalEntryServiceV2.saveEntry(journalEntry);
        return true;
    }

    @GetMapping("id/{myId}")
    public journalEntryV2 getJournalEntryById(@PathVariable String myId) {
        return journalEntryServiceV2.getById(myId);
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
