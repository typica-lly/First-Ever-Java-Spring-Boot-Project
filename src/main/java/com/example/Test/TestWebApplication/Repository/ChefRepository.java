package com.example.Test.TestWebApplication.Repository;

import com.example.Test.TestWebApplication.Model.Chef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChefRepository extends JpaRepository<Chef, Long> {
}
