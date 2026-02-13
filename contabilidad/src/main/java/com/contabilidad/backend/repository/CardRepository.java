package com.contabilidad.backend.repository;

import com.contabilidad.backend.model.Card;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CardRepository extends JpaRepository<Card,Long> {

}
