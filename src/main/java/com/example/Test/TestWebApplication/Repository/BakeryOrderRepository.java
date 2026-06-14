package com.example.Test.TestWebApplication.Repository;

import com.example.Test.TestWebApplication.Model.BakeryOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BakeryOrderRepository extends JpaRepository<BakeryOrder, Long> {
}
