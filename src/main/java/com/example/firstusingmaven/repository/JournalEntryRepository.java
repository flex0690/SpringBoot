package com.example.firstusingmaven.repository;

import com.example.firstusingmaven.entity.journalEntryV2;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface JournalEntryRepository extends MongoRepository<journalEntryV2,String> {
}
