// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

public class Main {
  public static void main(String[] args) {
      System.out.println("Liczby parzyste od 0 do 100:");
      for (int i = 0; i <= 100; i++) {
          if (i % 2 == 0) {
              System.out.print(i + " ");
          }
      }
  }
  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}