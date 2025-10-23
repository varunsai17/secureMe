package com.example.secureMe.Repository;

import com.example.secureMe.models.JobExperience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<JobExperience,Long> {
}
