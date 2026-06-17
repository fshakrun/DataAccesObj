package ru.netology.repository;


import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.stream.Collectors;


@Repository
public class ProductRepository {


    private final NamedParameterJdbcTemplate jdbcTemplate;


    private final String sql;


    public ProductRepository(
            NamedParameterJdbcTemplate jdbcTemplate
    ) {
        this.jdbcTemplate = jdbcTemplate;
        this.sql = read("product.sql");
    }

    private static String read(String scriptFileName) {

        try (
                InputStream is =
                        new ClassPathResource(scriptFileName)
                                .getInputStream();

                BufferedReader bufferedReader =
                        new BufferedReader(
                                new InputStreamReader(is)
                        )
        ) {

            return bufferedReader.lines()
                    .collect(Collectors.joining("\n"));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String getProductName(String name) {


        return jdbcTemplate.queryForObject(
                sql,
                Map.of("name", name),
                String.class
        );
    }
}