import java.util.HashMap;
/**
 * The responder class represents a response generator object.
 * It is used to generate an automatic response to an input string.
 * 
 * @author  Michael Kölling and David J. Barnes
 * @version 7.0
 */
public class Responder
{
    private HashMap<String, String> responseMap;
    /**
     * Construct a Responder - nothing to do
     */
    public Responder()
    {
        responseMap = new HashMap<>();
        fillResponsesMap();
    }
    /**
     * 
     */
    public void fillResponsesMap(){
        responseMap.put("crash", "It seems that your system may have crashed.");
        responseMap.put("x", "y");
    }
    
     /**
     *
     * 
     */
    public String generateResponse(String word)
    {
        String response = responseMap.get(word);

        if(response != null) {
            return response;
        } else {
            return pickDefaultResponse();
        }
    }

    /**
     * .
     * 
     */
    public String pickDefaultResponse()
    {
        return "That sounds interesting. Tell me more...";
    }
}

