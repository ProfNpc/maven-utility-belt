package com.professornpc.ubelt;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Logador {

	private Path path;
	
	public Logador(Path path) {
		super();
		this.path = path;
	}

	public void log(String texto) throws IOException {
	    byte[] strToBytes = texto.getBytes();
	    Files.write(path, strToBytes, StandardOpenOption.APPEND, StandardOpenOption.CREATE);
	}
}
