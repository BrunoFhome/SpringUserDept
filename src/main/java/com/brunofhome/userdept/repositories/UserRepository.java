package com.brunofhome.userdept.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brunofhome.userdept.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
