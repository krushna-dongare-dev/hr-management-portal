package com.hr.repository;

import com.hr.entity.Compose;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComposeRepo extends JpaRepository<Compose, Integer> {

    public List<Compose> findByparentUkId(Integer parentUkId);
}
