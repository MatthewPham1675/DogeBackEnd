package com.eCFR.DOGE.demo.Repositories;

import com.eCFR.DOGE.demo.Model.TitleModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TitleRepository extends JpaRepository<TitleModel,Long> {
}
