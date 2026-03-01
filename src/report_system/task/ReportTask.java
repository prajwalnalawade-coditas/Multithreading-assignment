package report_system.task;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
public class ReportTask implements Runnable {
    private String reportId;
    private CountDownLatch latch;
    private Random random = new Random();

    public ReportTask(String reportId, CountDownLatch latch) {
        this.reportId = reportId;
        this.latch = latch;
    }

    public void run() {
        try {
            System.out.println(reportId + " started on thread: "
                    + Thread.currentThread().getName());
            int delay = 2000 + random.nextInt(2000);
            Thread.sleep(delay);

            System.out.println(reportId + " completed on thread: "
                    + Thread.currentThread().getName());
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            latch.countDown();
        }
    }
}
