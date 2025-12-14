package ai;

import java.io.IOException;


public interface IAServiceInterface {

    
    String askAi(String prompt) throws IOException, InterruptedException;
}
