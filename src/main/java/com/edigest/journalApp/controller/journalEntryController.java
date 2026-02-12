package com.edigest.journalApp.controller;

import com.edigest.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/_journal") // class mapping
public class journalEntryController {

    private Map<Long, JournalEntry> jounralEntries = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll() { // localhost:8080/journal GET
        return new ArrayList<>(jounralEntries.values());
    }

    @PostMapping
    public  boolean createEntry(@RequestBody JournalEntry myEntry) { //  // localhost:8080/journal Post
        jounralEntries.put(myEntry.getId() , myEntry);
        return true;
    }

    @GetMapping("id/{myId}")
    public JournalEntry getJournalEntryById(@PathVariable Long myId) {
        return  jounralEntries.get(myId);
    }

    @DeleteMapping("id/{myId}")
    public JournalEntry deleteEntry(@PathVariable Long myId) {
        return jounralEntries.remove(myId);
    }

    @PutMapping("/id/{id}")
    public JournalEntry updateJournalById(@PathVariable Long id, @RequestBody JournalEntry myEntry) {
        jounralEntries.put(id, myEntry);
        return myEntry;
    }
}
