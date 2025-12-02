package com.bootcamp.micro.capacity.infraestructure.config;

import io.r2dbc.spi.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.r2dbc.connection.R2dbcTransactionManager;
import org.springframework.transaction.ReactiveTransactionManager;
import org.springframework.transaction.reactive.TransactionalOperator;

/**
 * Configuración de transacciones reactivas para R2DBC.
 * 
 * Esta clase configura el manejo de transacciones en aplicaciones reactivas
 * que usan R2DBC (Reactive Relational Database Connectivity).
 */
@Configuration
public class TransactionConfig {

    /**
     * Configura el administrador de transacciones reactivas.
     * 
     * @param connectionFactory Factory de conexiones R2DBC proporcionado por Spring Boot
     * @return ReactiveTransactionManager para manejar transacciones reactivas
     * 
     * Permite usar @Transactional en métodos reactivos (que retornan Mono/Flux)
     */
    @Bean
    public ReactiveTransactionManager transactionManager(ConnectionFactory connectionFactory) {
        return new R2dbcTransactionManager(connectionFactory);
    }

    /**
     * Configura el operador transaccional para control programático.
     * 
     * @param transactionManager El administrador de transacciones reactivas
     * @return TransactionalOperator para manejo manual de transacciones
     * 
     * Alternativa a @Transactional para control más granular:
     * transactionalOperator.transactional(mono/flux)
     */
    @Bean
    public TransactionalOperator transactionalOperator(ReactiveTransactionManager transactionManager) {
        return TransactionalOperator.create(transactionManager);
    }
}