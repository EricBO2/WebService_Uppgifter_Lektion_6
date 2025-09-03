package com.ericbo2.WebService_Uppgifter_Lektion_6.repository;

import com.ericbo2.WebService_Uppgifter_Lektion_6.model.CustomUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<CustomUser, Long> {

    List<CustomUser> findByUsername(String username);

}
