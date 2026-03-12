package ru.veronika.naujava.command_process;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.veronika.naujava.properties.Config;

import java.util.Scanner;

@Configuration
public class ConfigScanner
{
    @Autowired
    private CommandProcessor commandProcessor;
    @Autowired
    private Config config;
    @PostConstruct
    public void init(){
        System.out.println("Приложение: "+config.getName()+" Версия: "+config.getVersion());
    }

    @Bean
    public CommandLineRunner commandScanner()
    {
        return args ->
        {
            try (Scanner scanner = new Scanner(System.in))
            {
                System.out.println("Введите команду. 'exit' для выхода.");
                while (true)
                {
                    System.out.print("> ");
                    String input = scanner.nextLine();
                    if ("exit".equalsIgnoreCase(input.trim()))
                    {
                        System.out.println("Выход из программы...");
                        break;
                    }

                    commandProcessor.processCommand(input);
                }
            }
        };
    }
}
