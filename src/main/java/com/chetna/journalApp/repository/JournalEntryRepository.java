package com.chetna.journalApp.repository;

import com.chetna.journalApp.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepository extends MongoRepository<JournalEntry , ObjectId> {
//    T -> our entity class
//    ID -> type of id
// bss ismai hum repository ko extend hi krwate hai , kuch code vgrh nhi likhna hota
}
