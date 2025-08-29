package uz.salikhdev;

public class User {
    private String chatId;
    private UserState state;
    private String name;
    private String surName;
    private long coin;
    private long countGame;
    private long trueAnswer;
    private long falseAnswer;

    public long getCoin() {
        return coin;
    }

    public void setCoin(long coin) {
        this.coin = coin;
    }

    public long getCountGame() {
        return countGame;
    }

    public void setCountGame(long countGame) {
        this.countGame = countGame;
    }

    public long getTrueAnswer() {
        return trueAnswer;
    }

    public void setTrueAnswer(long trueAnswer) {
        this.trueAnswer = trueAnswer;
    }

    public long getFalseAnswer() {
        return falseAnswer;
    }

    public void setFalseAnswer(long falseAnswer) {
        this.falseAnswer = falseAnswer;
    }

    public User(String chatId) {
        this.chatId = chatId;
        this.state = UserState.START;
    }

    public String getChatId() {
        return chatId;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public UserState getState() {
        return state;
    }

    public void setState(UserState state) {
        this.state = state;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurName() {
        return surName;
    }

    public void setSurName(String surName) {
        this.surName = surName;
    }


}
