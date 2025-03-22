package com.d288.tomi.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.d288.tomi.entities.Vacation;

import java.util.Optional;

@CrossOrigin
@Repository
public interface VacationRepository extends JpaRepository<Vacation, Long> {

    @Query("SELECT v from Vacation v where v.vacation_title = ?1")
    Vacation getVacationByVacation_title(String vacation_title);
}

