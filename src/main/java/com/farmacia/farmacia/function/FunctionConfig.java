package com.farmacia.farmacia.function;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.function.Function;
import java.util.Map;

@Configuration
public class FunctionConfig {

    @Bean
    public StockTotalFunction stockTotalFunctionImpl() {
        return new StockTotalFunction();
    }

    @Bean
    public RegistrarMovimientoFunction registrarMovimientoFunctionImpl() {
        return new RegistrarMovimientoFunction();
    }

    @Bean
    public Function<Map<String, Object>, Map<String, Object>> stockTotalFunction(StockTotalFunction impl) {
        return impl;
    }

    @Bean
    public Function<Map<String, Object>, String> registrarMovimientoFunction(RegistrarMovimientoFunction impl) {
        return impl;
    }
}
