package org.didiermej.springbootwebceroaexperto.product.application.scheduling;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.didiermej.springbootwebceroaexperto.product.domain.port.ProductRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j //facilitar la creación de logs, inyecta un logger
public class FixProductsPriceSchedule {
    private final ProductRepository productRepository;

    @Scheduled(fixedRate = 5000)
    public void fixProductsPrice() {
        log.info("Fixing products price");

        productRepository.findAll().forEach(product -> {
            product.setPrice(product.getPrice() * 1.1);
            productRepository.upsert(product);
        });

        log.info("Finished fixing products price");

    }
}
