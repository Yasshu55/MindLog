package com.example.MindLog.Journal.Repository;

import com.example.MindLog.Journal.Entity.Journal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JournalRepository extends JpaRepository<Journal, String> {
    List<Journal> findByUser_Id(String id);
}
