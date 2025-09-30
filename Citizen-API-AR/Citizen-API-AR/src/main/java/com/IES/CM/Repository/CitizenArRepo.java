package com.IES.CM.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.IES.CM.Entity.CitizenApplication;
import com.IES.CM.Entity.User;

@Repository
public interface CitizenArRepo extends JpaRepository<CitizenApplication, Integer> {

	Optional<CitizenApplication> findByUser(User user);
}
