package com.krishna.Course.Selling.App.repo;

import com.krishna.Course.Selling.App.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstructorRepo extends JpaRepository<Instructor,Integer>
{

}
