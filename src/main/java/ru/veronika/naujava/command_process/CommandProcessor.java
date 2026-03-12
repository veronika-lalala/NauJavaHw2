package ru.veronika.naujava.command_process;

import org.springframework.stereotype.Component;
import ru.veronika.naujava.exception.NotFoundBookException;
import ru.veronika.naujava.service.BookService;

@Component
public class CommandProcessor
{
    private final BookService bookService;
    public CommandProcessor(BookService bookService){
        this.bookService=bookService;

    }
    public void processCommand(String input){
        String [] cmd=input.split(" ");
        switch(cmd[0]){
            case "add"->
            {
                if (cmd.length<4){
                    System.out.println("Неверные параметры, введите help для получения справки");
                    break;
                }
                bookService.addNewBook(Long.valueOf(cmd[1]),cmd[2],cmd[3]);
                System.out.println("Новая книга успешно добавлена");

            }
            case "delete"->
            {
                if(cmd.length<2){
                    System.out.println("Неверные параметры, введите help для получения справки");
                    break;
                }
                bookService.deleteBookById(Long.valueOf(cmd[1]));
                System.out.println("Книга успешно удалена");
            }
            case "isAvailable"->
            {
                if(cmd.length<2){
                    System.out.println("Неверные параметры, введите help для получения справки");
                    break;
                }
                try{
                    boolean status=bookService.isAvailableById(Long.valueOf(cmd[1]));
                    if(status){
                        System.out.println("Книгу можно взять");
                    }
                    else{
                        System.out.println("Книгу нельзя взять,возможно её кто-то читает");
                    }
                } catch (NotFoundBookException e)
                {
                    System.out.println("Такой книги не существует");
                }
            }
            case "borrow"->
            {
                if(cmd.length<3){
                    System.out.println("Неверные параметры, введите help для получения справки");
                    break;
                }
                try{
                    boolean status=bookService.borrowBookById(Long.valueOf(cmd[1]),cmd[2]);
                    if(status){
                        System.out.println("Книга вам выдана");
                    }
                    else{
                        System.out.println("Книгу нельзя взять,возможно её кто-то читает");
                    }
                } catch (NotFoundBookException e)
                {
                    System.out.println("Такой книги не существует");
                }
            }
            case "help" -> printHelp();
            default -> {
                System.out.println("Неизвестная команда: " + cmd[0]);
                System.out.println("Введите 'help' для списка доступных команд");
            }
        }
    }
    private void printHelp() {
        System.out.println("Доступные команды:");
        System.out.println("  add <id> <название> <автор>         - добавить новую книгу");
        System.out.println("  delete <id>                         - удалить книгу по ID");
        System.out.println("  isAvailable <id>                    - проверить доступность книги");
        System.out.println("  borrow <id> <читатель>              - взять книгу");
        System.out.println("  help                                 - показать эту справку");
        System.out.println();
    }
}
