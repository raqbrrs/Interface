/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Interfaceselambda;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 *
 * @author Raquel Barros
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        List<User> users = List.of(new User("Maria", 21), new User( "  Joao", 32),new User("Eduardo", 48), new User("Ana", 19));
        printStringValue(User::name, users);
        
        var consumer = new Consumer<User>(){
            @Override
            public void accept(final User user){
                System.out.println(user);
            }
        };
        users.forEach(consumer);
    }
    private static void printStringValue(Function<User, String> callback, List<User> users){
        users.forEach(u -> System.out.println(callback.apply(u)));
    }
}
