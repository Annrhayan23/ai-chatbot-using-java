import java.util.Scanner;

public class UserInput{
    private Scanner scanner;

    public UserInput(){
        scanner=new Scanner(System.in);
    }
    public String getInput(){
        System.out.print("You: ");
        return scanner.nextLine();
    }
}