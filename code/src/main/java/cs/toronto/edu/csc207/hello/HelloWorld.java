package cs.toronto.edu.csc207.hello;

/** Introductory Hello World program demonstrating the basics of Java. */
public class HelloWorld {

  /**
   * Entry point — prints a greeting to standard output.
   *
   * @param args command-line arguments (unused).
   */
  public static void main(String[] args) throws InterruptedException{
    System.out.println("Hello, World!");
    System.out.println("A");
    try {
      System.out.println("B");
      int x = 10 / 0;
      System.out.println("C");
    } catch (ArithmeticException e) {
      System.out.println("D");
    }
    System.out.println("E");
    String q = "jap";
    System.out.println(q.length());
  }
}
