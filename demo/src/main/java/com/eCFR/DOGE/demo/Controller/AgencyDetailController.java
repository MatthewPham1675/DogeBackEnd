package com.eCFR.DOGE.demo.Controller;

import com.eCFR.DOGE.demo.DAO.AgencyDao;
import com.eCFR.DOGE.demo.Model.AgencyDetailsModel;
import com.eCFR.DOGE.demo.Services.AgencyService;
import com.eCFR.DOGE.demo.Services.DetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/details")
public class AgencyDetailController {
    private DetailsService service;

    @Autowired
    public AgencyDetailController(DetailsService service) {
        this.service= service;
    }
    @GetMapping("details/history/{id}")
    public List<AgencyDetailsModel> getHistory(@PathVariable Long id) {
        return service.getHistoryOfDetails(id);
    }

}
