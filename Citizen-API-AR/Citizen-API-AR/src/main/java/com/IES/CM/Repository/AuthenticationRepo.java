package com.IES.CM.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.IES.CM.Entity.User;

@Repository
public interface AuthenticationRepo extends JpaRepository<User, Integer> {

	User findByEmail(String email);

}
