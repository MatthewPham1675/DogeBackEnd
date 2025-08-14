package com.eCFR.DOGE.demo;
import com.eCFR.DOGE.demo.Repositories.SubRepository;
import com.eCFR.DOGE.demo.Repositories.TitleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class LoadDatabase {

    private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);

    @Bean
    CommandLineRunner initDatabase(TitleRepository titleRepository, SubRepository subRepository) {
        System.out.println("BLAHHHHHHHHHHHHHHHHHHHHHHHHH");
         return args -> {
            // tag::new_constructor[]
            log.info("Preloading titleRepository" );
            log.info("Preloading subRepository");
            // end::new_constructor[]
        };
    }
}