package com.appdev.petpal.penidag3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.appdev.petpal.penidag3.entity.Reminder;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Integer> {
}
