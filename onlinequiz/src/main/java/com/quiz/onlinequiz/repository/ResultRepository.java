package com.quiz.onlinequiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.quiz.onlinequiz.entity.Result;

public interface ResultRepository extends JpaRepository<Result, Long> {
}
