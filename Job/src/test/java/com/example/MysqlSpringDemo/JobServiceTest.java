package com.example.MysqlSpringDemo;


import com.example.MysqlSpringDemo.model.Job;
import com.example.MysqlSpringDemo.repository.JobRepository;
import com.example.MysqlSpringDemo.service.JobService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JobServiceTest {

    @Mock
    private JobRepository repository;

    @InjectMocks
    private JobService service;

    @Test
    void create_shouldSaveJob() {
        Job job = new Job("job1", "Developer", "Pune", "emp1");
        when(repository.save(job)).thenReturn(job);

        Job result = service.create(job);

        assertNotNull(result);
        assertEquals("Developer", result.getTitle());
    }

    @Test
    void getAll_shouldReturnList() {
        when(repository.findAll()).thenReturn(List.of(
                new Job("job1", "Dev", "Pune", "emp1")
        ));

        List<Job> jobs = service.getAll();

        assertEquals(1, jobs.size());
    }

    @Test
    void getById_shouldReturnJob() {
        Job job = new Job("job1", "Dev", "Pune", "emp1");
        when(repository.findById("job1")).thenReturn(Optional.of(job));

        Job result = service.getById("job1");

        assertNotNull(result);
        assertEquals("Dev", result.getTitle());
    }

    @Test
    void update_shouldUpdateJob() {
        Job existing = new Job("job1", "Old", "Delhi", "emp1");
        Job updated = new Job(null, "New", "Pune", "emp2");

        when(repository.findById("job1")).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Job result = service.update("job1", updated);

        assertEquals("New", result.getTitle());
        assertEquals("Pune", result.getLocation());
        assertEquals("emp2", result.getEmployeeId());
    }

    @Test
    void deleteById_shouldCallRepository() {
        service.deleteById("job1");
        verify(repository).deleteById("job1");
    }

    @Test
    void deleteAll_shouldCallRepository() {
        service.deleteAll();
        verify(repository).deleteAll();
    }
}
