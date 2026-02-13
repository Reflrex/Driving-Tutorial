
package MainPAT;

//imports for random Arrays,  
// Random generators for the questions
// stream to bring together the arrays
import java.util.Arrays;
import java.util.Random;
import java.util.stream.Stream;

public class QuestionGenerator {
    //array of question objects
    private Question[] allQuestions;
    
    //random number generator for my question array
    public static Question[] generateUniqueQuestionPerSection(Question[] allQuestions, int min, int max, int count) {
        if (count > max - min + 1) {
            throw new IllegalArgumentException("Count cannot be greater than the range");
        }
        
        int[] randomNumbers = new int[count];
        boolean[] selected = new boolean[max - min + 1];
        Random random = new Random();

        for (int i = 0; i < count; i++) {
            int randomIndex;
            do {
                randomIndex = random.nextInt(max - min + 1);
            } while (selected[randomIndex]);
            selected[randomIndex] = true;
            randomNumbers[i] = min + randomIndex;
        }
        
        //use the random number in context of the question
        Question[] randomQuestions = new Question[count];
        for (int i = 0; i < randomNumbers.length; i++){
            randomQuestions[i] = allQuestions[randomNumbers[i]];
        }  
        return randomQuestions;
    }

    //generate random questions for each specific question type that contains 
    // a certain amount of each question so that it makes up the quiz proportionally
    public static Question[] generateQuestionSet(){
        QuestionsReader reader = new QuestionsReader();
        Question[] allQuestions = reader.getQuestions();
        
        Question[] parts = generateUniqueQuestionPerSection(allQuestions, 0, 4, 2);
        Question[] practical = generateUniqueQuestionPerSection(allQuestions, 5, 14, 4);
        Question[] rules = generateUniqueQuestionPerSection(allQuestions, 15, 24, 4);
        
        //string together the random questions generated from each question type
        return Stream.of(parts, practical, rules)
                 .flatMap(Arrays::stream)
                 .toArray(Question[]::new);
    }
    
    //test the random numbers being generated that correspond with the questionID
    public static void main(String[] args) {
        Question[] questions = generateQuestionSet();
        for (Question question : questions) {
            System.out.println(question.getQType() + question.getQuestion());
        }
    }

    // get the questions from the file reader
    public QuestionGenerator(QuestionsReader reader) {
        allQuestions = reader.getQuestions();
    }

}