package com.eCFR.DOGE.demo.Services;

import com.eCFR.DOGE.demo.Repositories.TitleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;






@Service
public class TitleService extends BaseService<TitleRepository>{
    @Autowired
    public TitleService(TitleRepository titleRepository){
        super(titleRepository);
    }
}
