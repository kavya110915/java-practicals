public class TrueFalse extends Questions {
    String ans;
    int score;
    TrueFalse(String q, String a) {
        super(q);
        ans = a;
    }
    @Override 
    public void display() {
        super.display();
        System.out.println("True or False?");
    }
    @Override 
    public boolean checkAnswers(String a) {
        if(ans.equalsIgnoreCase(a)) {
            score++;
            return true;
        }
        else
            return false;
    }
    void displayTFScore() {
        System.out.println("Total score in True or False: "+score);
    }
}