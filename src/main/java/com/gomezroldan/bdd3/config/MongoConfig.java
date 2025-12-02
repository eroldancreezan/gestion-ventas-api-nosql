// Archivo MongoConfig.java
package com.gomezroldan.bdd3.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;

@Configuration
public class MongoConfig extends AbstractMongoClientConfiguration {

    // 1. Especifica el nombre de la base de datos que se usará.
    @Override
    protected String getDatabaseName() {
        return "gestion_ventas";
    }

    // 2. Define la conexión al servidor local.
    @Override
    public MongoClient mongoClient() {
        return MongoClients.create("mongodb://localhost:27017");
    }

}