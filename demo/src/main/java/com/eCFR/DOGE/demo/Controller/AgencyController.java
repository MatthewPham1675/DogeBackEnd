package com.eCFR.DOGE.demo.Controller;

import com.eCFR.DOGE.demo.DAO.AgencyDao;
import com.eCFR.DOGE.demo.DAO.DetailsDao;
import com.eCFR.DOGE.demo.Services.AgencyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AgencyController  {

    private AgencyService service;

    public AgencyController(AgencyService service) {
        this.service=service;
    }

    @GetMapping("agency/findAll")
    public List<AgencyDao> findAll() {
        return service.getLatestDetails();
    }
    @GetMapping("agency/history/{id}")
    public List<DetailsDao> getHistory(@PathVariable Long id) {
        return service.getHistoryOfDetails(id);
    }
    @GetMapping
    @PostMapping("agency/refresh")
    public boolean refresh(){
        return service.refresh();
    }

}
