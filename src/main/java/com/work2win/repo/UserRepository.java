package com.work2win.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.work2win.model.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
