package com.eCFR.DOGE.demo.Controller;

import com.eCFR.DOGE.demo.DAO.AgencyDao;
import com.eCFR.DOGE.demo.Services.TitleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TitleController {
    private final TitleService service;

    @Autowired
    TitleController(TitleService service) {
        this.service = service;
    }

    @GetMapping("title/findAll")
    public List<AgencyDao> findAll() {
        return new ArrayList<>();
    }
}
