package report_system.main;
import report_system.task.ReportTask;
import report_system.util.Threadpoolconfig;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
public class main {
    public static void main(String[] args) throws InterruptedException {
        int totalReports = 8;
        ExecutorService executor = Threadpoolconfig.getExecutor();
        CountDownLatch latch = new CountDownLatch(totalReports);
        System.out.println("Main thread waiting for reports...\n"); for (int i = 1; i <= totalReports; i++) {
            executor.submit(new ReportTask("Report-" + i, latch));
        }
        latch.await();
        System.out.println("\nAll reports generated. Dashboard is ready.");
        executor.shutdown();
    }
}