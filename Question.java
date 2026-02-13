package MainPAT;

/**
 *
 * @author Nishaylin Moodley 12.2
 */
public class Question {
    
    //all the variables contained within the object question
    private int questionID;
    private String qType;
    private String question;
    private String answer1;
    private String answer2;
    private String answer3;
    private String answer4;
    private int correct;
    
    
    public Question(){
    }
    
    //fully parameterised constructors of const
    public Question(int qID, String qT, String que, String ans1, String ans2, String ans3, String ans4, int cor){
        questionID = qID;
        qType = qT;
        question = que;
        answer1 = ans1;
        answer2 = ans2;
        answer3 = ans3;
        answer4 = ans4;
        correct = cor;
    }
    
    //retrieve the unique ID of the question
    public int getQuestionID(){
        return questionID;
    }
    
    //retrieve the question from the individual question object
    //will be very important as it is used alot in the actual quiz interface
    public String getQuestion(){
        return question;
    }
    
    //used to get the type of question
    public String getQType(){
        return qType;
    }
    
    //specific answer strings, possibly could have used an array of strings
    public String getAnswer1(){
        return answer1;
    }
    
    public String getAnswer2(){
        return answer2;
    }
    
    public String getAnswer3(){
        return answer3;
    }
    
    public String getAnswer4(){
        return answer4;
    }
    
    //used to retrieve the correct answer value as an int which relates to the 
    //position relative to the order it is arranged
    public int getCorrect(){
        return correct;
    }
    
}
