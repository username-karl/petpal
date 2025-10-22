package com.appdev.petpal.penidag3.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.appdev.petpal.penidag3.entity.Reminder;
import com.appdev.petpal.penidag3.repository.ReminderRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ReminderService {

    @Autowired
    private ReminderRepository reminderRepository;

    public List<Reminder> getAllReminders() {
        return reminderRepository.findAll();
    }

    public Optional<Reminder> getReminderById(int reminderId) {
        return reminderRepository.findById(reminderId);
    }

    public Reminder createReminder(Reminder reminder) {
        return reminderRepository.save(reminder);
    }

    public Reminder updateReminder(int reminderId, Reminder reminderDetails) {
        Reminder reminder = reminderRepository.findById(reminderId).orElseThrow(() -> new RuntimeException("Reminder not found"));
        reminder.setPetId(reminderDetails.getPetId());
        reminder.setDescription(reminderDetails.getDescription());
        reminder.setType(reminderDetails.getType());
        reminder.setDueDate(reminderDetails.getDueDate());
        reminder.setCreatedAt(reminderDetails.getCreatedAt());
        return reminderRepository.save(reminder);
    }

    public void deleteReminder(int reminderId) {
        reminderRepository.deleteById(reminderId);
    }
}
