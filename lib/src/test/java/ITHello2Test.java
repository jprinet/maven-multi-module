import com.gradle.sample.Lib;
import org.junit.jupiter.api.Test;

public class ITHello2Test {

  private final Lib underTest = new Lib();

  @Test
  void foo() {
    underTest.hello();
  }
}
