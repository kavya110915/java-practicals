class Questions {
    String question;
    static int score=0;
    Questions(String q) {
        question = q;
    }
    void display() {
        System.out.println("Question: " + question);
    }
    boolean checkAnswers(String a) {
        return false;
    }
    static void displayScore() {
        System.out.println("Score: "+score);
    }
}