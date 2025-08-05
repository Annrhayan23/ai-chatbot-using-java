import java.util.HashMap;
import java.util.Map;

public class chatbot {
    private Map<String,String>responses;

    public chatbot() {
        responses=new HashMap<>();
        initializeResponses();

    }
    private void initializeResponses(){
        responses.put("hello","hi there how are u");
        responses.put("how are you","i am just a program but thanks for asking"); 
        responses.put("what is your name","i am a simple ai chatbot");
        responses.put("bye","goodbye meet you again");

    }
    public String getResponse(String input){
        return responses.getOrDefault(input.toLowerCase(),"Im sorry i am not getting it");

    }
}