package jasseguro.drivers.uart;

import java.util.Scanner;

public class ConsoleUART implements IUART {
	private final Scanner scanner = new Scanner(System.in);

	public void write(String data) {
		System.out.println(data);
	}

	public String readLine() {
		return scanner.nextLine();
	}
}