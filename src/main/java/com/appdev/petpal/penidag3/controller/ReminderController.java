package com.appdev.petpal.penidag3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.appdev.petpal.penidag3.entity.Reminder;
import com.appdev.petpal.penidag3.service.ReminderService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reminders")
public class ReminderController {

    @Autowired
    private ReminderService reminderService;

    @GetMapping
    public List<Reminder> getAllReminders() {
        return reminderService.getAllReminders();
    }

    @GetMapping("/{reminderId}")
    public Optional<Reminder> getReminderById(@PathVariable int reminderId) {
        return reminderService.getReminderById(reminderId);
    }

    @PostMapping
    public Reminder createReminder(@RequestBody Reminder reminder) {
        return reminderService.createReminder(reminder);
    }

    @PutMapping("/{reminderId}")
    public Reminder updateReminder(@PathVariable int reminderId, @RequestBody Reminder reminderDetails) {
        return reminderService.updateReminder(reminderId, reminderDetails);
    }

    @DeleteMapping("/{reminderId}")
    public void deleteReminder(@PathVariable int reminderId) {
        reminderService.deleteReminder(reminderId);
    }
}
