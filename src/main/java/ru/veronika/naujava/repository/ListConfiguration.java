package ru.veronika.naujava.repository;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import ru.veronika.naujava.enity.Book;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Configuration
public class ListConfiguration
{
    @Bean
    @Scope(value = BeanDefinition.SCOPE_SINGLETON)
    public Map<Long,Book> bookContainer(){
        return new HashMap<>();
    }

}
