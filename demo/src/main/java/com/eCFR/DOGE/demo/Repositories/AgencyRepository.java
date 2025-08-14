package com.eCFR.DOGE.demo.Repositories;

import com.eCFR.DOGE.demo.Model.AgencyModel;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AgencyRepository extends JpaRepository<AgencyModel,Long> {
    Optional<AgencyModel> findFirstByNameIs(String name);

}
