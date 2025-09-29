import com.gradle.sample.Lib;
import org.junit.jupiter.api.Test;

public class Hello2Test {

  private final Lib underTest = new Lib();

  @Test
  void foo() {
    underTest.hello();
    //        System.setOut(new PrintStream(
    //                new BufferedOutputStream(new FileOutputStream(FileDescriptor.out), 128)));
  }

  @Test
  void bar() throws InterruptedException {
    // Thread.sleep(10000);
  }
}
