package com.eCFR.DOGE.demo.Services;
import com.eCFR.DOGE.demo.Repositories.SubRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SubService extends BaseService<SubRepository> {
    DetailsService detailsService;

    @Autowired
    public SubService(SubRepository repository, DetailsService detailsService){
        super(repository);
        this.detailsService = detailsService;
    }

}
