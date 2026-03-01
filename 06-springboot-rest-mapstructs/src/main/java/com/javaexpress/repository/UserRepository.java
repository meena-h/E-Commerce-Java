package com.javaexpress.repository;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.javaexpress.models.User;

@Repository
public interface UserRepository extends JpaRepository<User, Serializable>{

}
