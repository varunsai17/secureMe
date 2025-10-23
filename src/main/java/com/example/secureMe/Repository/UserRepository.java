package com.example.secureMe.Repository;

import com.example.secureMe.models.JobExperience;
import com.example.secureMe.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {



    @Query(
            value = "SELECT je.job_id as job_id, je.start_date as start_date, je.end_date as end_date, je.role as role, je.company as company, je.user_id as user_id FROM job_experience je " +
                    "INNER JOIN user u ON je.user_id = u.user_id " +
                    "WHERE u.email = :userEmail",
            nativeQuery = true
    )
    List<JobExperience> getJobByEmail(@Param("userEmail") String email);


    @Query(value = "select * from user u where u.email = :email " ,nativeQuery = true)
    User getUserByEmail(@Param("email") String email);
}
