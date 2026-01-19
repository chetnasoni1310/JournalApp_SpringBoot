package com.chetna.journalApp.service;

import com.chetna.journalApp.entity.JournalEntry;
import com.chetna.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public void saveEntry(JournalEntry entry){
        journalEntryRepository.save(entry);
    }
    public List<JournalEntry> getAll(){
       return journalEntryRepository.findAll();
    }

    public JournalEntry getById(ObjectId id){
        return journalEntryRepository.findById(id).orElse(null);
    }

//    public void editEntry(JournalEntry entry , ObjectId id){
//        journalEntryRepository.save(entry , id);
//    }

    public boolean deleteEntry(ObjectId id) {
        journalEntryRepository.deleteById(id);
        return true;
    }

}
