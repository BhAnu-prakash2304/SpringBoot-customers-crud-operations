package org.Bhanu.repo;

import org.Bhanu.model.customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface customerrepository extends JpaRepository<customer,Integer> {

}
