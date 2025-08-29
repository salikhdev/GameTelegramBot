package uz.salikhdev;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameController {

    private ArrayList<Question> allData;
    private int trueAnswer = 0;
    private int falseAnswer = 0;
    private int coin = 0;
    private int currentQuestionIndex = 0;

    public void setTrueAnswer(int trueAnswer) {
        this.trueAnswer = trueAnswer;
    }

    public void setFalseAnswer(int falseAnswer) {
        this.falseAnswer = falseAnswer;
    }

    public int getLevel() {
        return currentQuestionIndex + 1;
    }

    public int getCoin() {
        return coin;
    }

    public int getTrueAnswer() {
        return trueAnswer;
    }

    public int getFalseAnswer() {
        return falseAnswer;
    }

    public GameController(ArrayList<Question> questions) {
        this.allData = questions;
    }

    private Question getCurrentQuestion() {
        return allData.get(currentQuestionIndex);
    }

    private String getAnswer() {
        return getCurrentQuestion().getAnswer();
    }

    public String getQuestion() {
        return getCurrentQuestion().getQuestion();
    }

    public List<String> getVariants() {
        return getCurrentQuestion().getVariants();
    }

    public void chekAnswer(String userAnswer) {
        if (userAnswer.equals(getAnswer())) {
            trueAnswer++;
            coin += 5;
        } else {
            falseAnswer++;
        }

        currentQuestionIndex++;
    }

    public void setCurrentQuestionIndex(int currentQuestionIndex) {
        this.currentQuestionIndex = currentQuestionIndex;
    }

    public boolean isFinish() {
        return currentQuestionIndex == allData.size();
    }

    public void shuffleData() {
        Collections.shuffle(allData);
    }

    public List<String> getFiftyFiftyVariants() {
        coin -= 10;
        ArrayList<String> array = new ArrayList<>(getVariants());

        for (int i = 0; i < array.size(); i++) {
            if (!array.get(i).equals(getAnswer())) {
                array.remove(i);
                break;
            }
        }

        return array;
    }

    public void clearAll() {
        trueAnswer = 0;
        falseAnswer = 0;
        coin = 0;
        currentQuestionIndex = 0;
        shuffleData();
    }

}
