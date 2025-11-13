package jasseguro.drivers.uart;

public interface IUART {
	void write(String data);

	String readLine();
}