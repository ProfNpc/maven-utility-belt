package com.professornpc.ubelt;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.help.HelpFormatter;
import org.apache.commons.cli.Options;

import com.github.vertical_blank.sqlformatter.SqlFormatter;
import com.github.vertical_blank.sqlformatter.core.FormatConfig;

public class App {
	
	private Logador logador;
	
    public App(Logador logador) {
		super();
		this.logador = logador;
	}

	public static void main(String[] args) {
    	Path path = Paths.get("out.txt");
    	new App(new Logador(path)).execute(args);
    }

	private void execute(String[] args) {
		Options options = new Options();
        
        options.addOption("q", "fsql", false, "Formata o texto da area de transferência como se fosse um sql");
		
        System.out.println("args:" + Arrays.toString(args));
        
	    CommandLineParser parser = new DefaultParser();
	    try {
	        CommandLine cmd = parser.parse(options, args);
	        
	        if (cmd.hasOption("fsql")) {
	        	colarTextoCopiadoFormatoComoSQL();
	        }

	    } catch (Exception e) {
	    	e.printStackTrace();
	        System.err.println("Error parsing command line arguments: " + e.getMessage());
	        HelpFormatter formatter = HelpFormatter.builder().get();
	        try {
				formatter.printHelp("", "", options, "", true);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
	    }
	}
    
	private void colarTextoCopiadoFormatoComoSQL() {
		ClipboardUtility clipboardUtility = new ClipboardUtility();
		
        String clipboardText = clipboardUtility.getClipboardData();
        if (clipboardText != null) {
            System.out.println("Data from clipboard: " + clipboardText);
            
    		FormatadorSQL formatador = new FormatadorSQL(logador);
    		String sqlFormatado;
    		try {
    			sqlFormatado = formatador.formatar(clipboardText);
    			logador.log("\nsqlFormatado:\n" + sqlFormatado);
    			clipboardUtility.setClipboardContents(sqlFormatado);
    			
    			new TecladoUtil().enviarCtrlV();
    			
    		} catch (Exception e) {
    			e.printStackTrace();
    		}
            
        } else {
            System.out.println("Clipboard does not contain plain text or is empty.");
        }
	}

}
