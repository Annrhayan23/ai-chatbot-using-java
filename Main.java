import java.util.Scanner;

public class Main{
    public static void main(String[]args) {
        chatbot chatbot=new chatbot();
        UserInput userInput = new UserInput();
        System.out.println("Welcome to the the AI Chatbot! Type 'Exit' to quit.");

        while(true){
            String input=userInput.getInput();
            if(input.equalsIgnoreCase("exit")){
                System.out.println("Goodbye!");
                break;
            }
            String response = chatbot.getResponse(input);
            System.out.println("Chatbot"+response);        
        }
    }
}