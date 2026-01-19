package com.chetna.journalApp.controller;

import com.chetna.journalApp.entity.JournalEntry;
import com.chetna.journalApp.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping
    public List<JournalEntry> getAll(){
        return journalEntryService.getAll();
    }

    @PostMapping
    public String createEntry(@RequestBody JournalEntry myEntry){
        myEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(myEntry);
        return "Entry added";
    }

    @GetMapping("/id/{myId}")
    public JournalEntry getJournalById( @PathVariable ObjectId myId){
        return journalEntryService.getById(myId);
    }

    @DeleteMapping("/id/{myId}")
    public boolean deleteEntry(@PathVariable ObjectId myId){
        return journalEntryService.deleteEntry(myId) ;
    }

    @PutMapping("/id/{myId}")
    public JournalEntry editEntry(@PathVariable ObjectId myId , @RequestBody JournalEntry newEntry){
      JournalEntry prevEntry  = journalEntryService.getById(myId);
      if(prevEntry != null) {
          prevEntry.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : prevEntry.getTitle());
          prevEntry.setContent(newEntry.getContent() != null && !newEntry.getContent().equals("") ? newEntry.getContent() : prevEntry.getContent());
      }
        journalEntryService.saveEntry(prevEntry);
        return prevEntry;
    }



}
