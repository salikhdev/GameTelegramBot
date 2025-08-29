package uz.salikhdev;

import java.util.List;

public class Question {
    private long id;
    private String question;
    private String answer;
    private List<String> variants;

    public Question(long id, String question, String answer, List<String> variants) {
        this.id = id;
        this.question = question;
        this.answer = answer;
        this.variants = variants;
    }

    public long getId() {
        return id;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    public List<String> getVariants() {
        return variants;
    }
}
