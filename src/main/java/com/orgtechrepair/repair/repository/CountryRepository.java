package com.orgtechrepair.repair.repository;

import com.orgtechrepair.repair.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepository extends JpaRepository<Country, Long> {
}
