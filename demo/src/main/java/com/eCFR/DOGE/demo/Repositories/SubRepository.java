package com.eCFR.DOGE.demo.Repositories;

import com.eCFR.DOGE.demo.Model.SubModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubRepository extends JpaRepository<SubModel,Long> {
}
