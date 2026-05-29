package com.example.hncnnt3letrungdong_05.repository;

import com.example.hncnnt3letrungdong_05.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CarRepository extends JpaRepository<Car, Long> {
//    @Query("""
//    select c from Car c where c.is_deleted = false and
//    ( :keyword is null or
//    lower(c.model) like lower(concat('%', : keyword , '%')) or
//    lower(c.model) like lower(concat('%', : keyword , '%'))
//     )
//""")
}
