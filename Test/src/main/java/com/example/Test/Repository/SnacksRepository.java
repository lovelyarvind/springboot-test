package com.example.Test.Repository;

import com.example.Test.Model.Snacks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SnacksRepository extends JpaRepository<Snacks,Long> {
}
