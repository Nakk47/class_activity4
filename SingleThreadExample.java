import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        executor.execute(new SimpleTask());
        executor.execute(new SimpleTask());

        executor.shutdown();
    }
}
