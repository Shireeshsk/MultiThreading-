package ProducerConsumer;

import java.util.LinkedList;
import java.util.Queue;

public class TUFJudge {

}

class Submission{
    private static int idCounter = 1;
    private final int submissionId;
    private final String userName;

    public Submission(int submissionId, String userName) {
        this.submissionId = submissionId;
        this.userName = userName;
        idCounter++;
    }

    public int getSubmissionId() {
        return submissionId;
    }

    public String getUserName() {
        return userName;
    }
}

class SubmissionQueue{
    private final Queue<Submission> queue = new LinkedList<>();
    private final int MAX_CAPACITY = 5;
    public synchronized void submit(Submission submission) throws InterruptedException{
        while(queue.size()==MAX_CAPACITY){
            System.out.println("Queue full "+submission.getUserName()+" is waiting to submit...");
            wait();
        }
        queue.offer(submission);
        System.out.println(submission.getUserName()+" submitted code : "+submission.getSubmissionId());
        notifyAll();
    }

    public synchronized Submission consume(String judgeName) throws InterruptedException{
        while(queue.isEmpty()){
            System.out.println(judgeName+" waiting for submission...");
            wait();
        }
        Submission sub = queue.poll();
        System.out.println(judgeName+" started evaluating submission "+sub.getSubmissionId()+ " from "+sub.getUserName());
        notifyAll();
        return sub;
    }

}
