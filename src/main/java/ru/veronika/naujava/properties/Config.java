package ru.veronika.naujava.properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config
{   @Value("${app.name}")
    private String name;
    @Value("${app.version}")
    private int version;

    public String getName()
    {
        return name;
    }

    public int getVersion()
    {
        return version;
    }
}
