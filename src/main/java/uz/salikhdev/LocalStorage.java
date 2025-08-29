package uz.salikhdev;

import java.util.ArrayList;
import java.util.List;

public class LocalStorage {

    private static final ArrayList<Question> allQuestions = new ArrayList<>();

    public static ArrayList<Question> loadAndGetData() {
        allQuestions.clear();

        Question question1 = new Question(1, "Alisher Navoiy tugilgan yili ?", "1441", List.of("1441", "2003", "1998", "1450"));
        Question question2 = new Question(2, "Facebook egasi kim ?", "Mark", List.of("Mark", "Ilon", "Sunnat", "Bill"));
        Question question3 = new Question(3, "O'zbekiston mustaqilligi ?", "1991", List.of("2005", "1992", "1991", "1990"));

        allQuestions.add(question1);
        allQuestions.add(question2);
        allQuestions.add(question3);

        return allQuestions;
    }

}
