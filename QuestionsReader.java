package MainPAT;

//imports for file finder and the scanner
import java.io.File;
import java.util.Scanner;

/**
 *
 * @author SD10010405 Nishaylin Moodley 12.2
 */
public class QuestionsReader {
    
    private Question quiz[] = new Question[25];
    
    
    //scanner itself that breaks down the text file into a question object 
    public QuestionsReader(){
        try {
            Scanner sc = new Scanner(new File("QuizDatabase.txt"));
            String line = "";
            for (int i = 0; i < 25; i++) {
                line = sc.nextLine();
                //splitting the parts of the question object with the delimiter
                String[] parts = line.split("#");
                int questionID = Integer.parseInt(parts[0]);
                String type = parts[1];
                String que = parts[2];
                String ans1 = parts[3];
                String ans2 = parts[4];
                String ans3 = parts[5];
                String ans4 = parts[6];
                int correct = Integer.parseInt(parts[7]);
                //creating a new question object
                quiz[i] = new Question(questionID, type, que, ans1, ans2, ans3, ans4, correct);
            }
            
            //catch file not found errors
        } catch (java.io.FileNotFoundException e) {
            System.out.println("File Not Found");
        } 
    }
    
    // method to return the questions read within the text file 
    public Question[] getQuestions(){
        return quiz;
    }
  
}
