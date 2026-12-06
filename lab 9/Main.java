class ExamTimer extends Thread {
    public void run() {
        for (int i = 10; i >= 1; i--) {
            System.out.println("Remaining Exam Time: " + i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
            }
        }
    }
}

class Answer extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
            }

            System.out.println("Answer Saved");
        }
    }
}

public class Main {
    public static void main(String args[]) {

        ExamTimer E = new ExamTimer();
        Answer A = new Answer();

        E.start();
        A.start();
    }
}