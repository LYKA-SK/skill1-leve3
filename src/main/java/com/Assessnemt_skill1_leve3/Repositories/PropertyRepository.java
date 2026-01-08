package com.Assessnemt_skill1_leve3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Assessnemt_skill1_leve3.Entity.Property;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {
}