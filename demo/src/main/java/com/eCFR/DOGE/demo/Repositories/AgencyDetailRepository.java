package com.eCFR.DOGE.demo.Repositories;

import com.eCFR.DOGE.demo.Model.AgencyDetailsModel;
import com.eCFR.DOGE.demo.Model.AgencyModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AgencyDetailRepository extends JpaRepository<AgencyDetailsModel,Long> {
    Optional<AgencyDetailsModel> findFirstByAgencyIdAndLatestIsTrue(long agencyId);

    Optional<List<AgencyDetailsModel>> findByAgencyIdOrderByIssueDateDesc(long agencyId);
}
