import java.util.Scanner;

class Main {
  public static final String RESET = "\033[0m",
      BOLD = "\033[1m",
      CYAN = "\033[36m",
      GREEN = "\033[32m",
      YELLOW = "\033[33m",
      RED = "\033[31m";

  public static void main(String[] args) {
    try (Scanner scan = new Scanner(System.in)) {
      System.out.println(CYAN + BOLD + "=== TEMPERATURE CONVERTER ===" + RESET);
      System.out.println("Type 'exit' at any prompt to quit.");

      while (true) {
        double temp = 0;
        String unit = "";

        // TEMPERATURE INPUT LOOP
        while (true) {
          System.out.print(YELLOW + "\nEnter temperature: " + RESET);
          if (scan.hasNextDouble()) {
            temp = scan.nextDouble();
            break;
          } else {
            String input = scan.next();
            if (input.equalsIgnoreCase("exit")) return;
            System.out.println(RED + "Error: '" + input + "' is not a number." + RESET);
          }
        }

        //  UNIT INPUT LOOP
        while (true) {
          System.out.print(YELLOW + "Enter unit (C/F): " + RESET);
          unit = scan.next().toUpperCase();

          if (unit.equals("EXIT")) return;
          if (unit.equals("C") || unit.equals("F")) {
            break;
          } else {
            System.out.println(RED + "Error: Please enter 'C' or 'F'." + RESET);
          }
        }

        // CALCULATION & RESULT
        double newTemp = unit.equals("C") ? ((temp * 9 / 5) + 32) : ((temp - 32) * 5 / 9);
        String targetUnit = unit.equals("C") ? "F" : "C";

        System.out.println(CYAN + "-----------------------------" + RESET);
        System.out.printf(
            BOLD + " Result: " + GREEN + "%.1f %s " + RESET + "-> " + GREEN + "%.1f %s%n" + RESET,
            temp,
            unit,
            newTemp,
            targetUnit);
        System.out.println(CYAN + "-----------------------------" + RESET);
      }
    }
  }
}
