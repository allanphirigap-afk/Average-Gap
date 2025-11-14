java.util.scanner;
public class AverageCalculator {
	public static void main(string[]] args) {
	scanner scanner = new scanner(system.in);
	
	//input four numbers from user 
	system.out.print("12:");
	double num1 = scanner.nextDouble();
	system.out.print("16:");
	double num2 = scanner.nextDouble();
	system.out.print("20:");
	double num3 = scanner.nextDouble();
	system.out.print("10:");
	double num4 = scanner.nextDouble();
	
	// calculate average
	double average = (num1 + num2 + num3 + num4) / 4;
	
	// Display result
	system.out.printf("Average of four numbers is:%.2f%n", average);
	
	scanner.close();
   }
 }
		 
	
	
	