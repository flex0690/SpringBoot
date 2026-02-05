package com.example.firstusingmaven.controller;
import com.example.firstusingmaven.entity.journalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController  {

    private final Map<Long, journalEntry> journalEntries = new HashMap<>();

    @GetMapping()
    public List<journalEntry> getAll() {
        return new ArrayList<>(journalEntries.values());
    }

    @PostMapping()
    public Boolean createJournalEntry(@RequestBody journalEntry journalEntry) {
        journalEntries.put(journalEntry.getId(), journalEntry);
        return true;
    }

    @GetMapping("id/{myId}")
    public journalEntry getJournalEntryById(@PathVariable Long myId) {
        return journalEntries.get(myId);
    }

    @DeleteMapping("id/{myId}")
    public journalEntry deleteJournalEntryById(@PathVariable Long myId) {
        return journalEntries.remove(myId);
    }

    @PatchMapping("id/{myId}")
    public journalEntry updateJournalEntryById(@PathVariable Long myId, @RequestBody journalEntry journalEntry) {
        return journalEntries.put(myId, journalEntry);
    }
}
