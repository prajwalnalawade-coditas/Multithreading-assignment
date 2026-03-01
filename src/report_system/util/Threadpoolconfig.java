package report_system.util;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class Threadpoolconfig {
    private static final int THREAD_COUNT = 2;
    public static ExecutorService getExecutor() {
        return Executors.newFixedThreadPool(THREAD_COUNT);
    }
}