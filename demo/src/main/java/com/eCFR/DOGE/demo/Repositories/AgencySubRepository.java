package com.eCFR.DOGE.demo.Repositories;
import com.eCFR.DOGE.demo.Model.AgencySubModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgencySubRepository extends JpaRepository<AgencySubModel,Long> {

}
