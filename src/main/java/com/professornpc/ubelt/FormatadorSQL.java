package com.professornpc.ubelt;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Options;

import com.github.vertical_blank.sqlformatter.SqlFormatter;
import com.github.vertical_blank.sqlformatter.core.FormatConfig;

public class FormatadorSQL {
	
	private Logador logador;
	
	public FormatadorSQL(Logador logador) {
		super();
		this.logador = logador;
	}

	public String formatar(String sql) throws Exception {
		
	  FormatConfig formatConfig = FormatConfig.builder()
	    .indent("\t") // Defaults to two spaces
	    .uppercase(true) // Defaults to false (not safe to use when SQL dialect has case-sensitive identifiers)
	    .linesBetweenQueries(2) // Defaults to 1
	    .maxColumnLength(100) // Defaults to 50
	    .params(Arrays.asList("a", "b", "c")) // Map or List. See Placeholders replacement.
	    .build();
		
		String formattedSql = SqlFormatter.format(sql, formatConfig);
		
		int fromIndex = formattedSql.indexOf("FROM");
		int whereIndex = formattedSql.lastIndexOf("WHERE");
		
		String antesDoFrom = formattedSql.substring(0, fromIndex);
		
		logador.log("\nantesDoFrom:\n" + antesDoFrom + "\n");
		
		String depoisDoWhere = formattedSql.substring(whereIndex);
		
		logador.log("\ndepoisDoWhere:\n" + depoisDoWhere + "\n");
		
		String textoEntreFromEWhere = formattedSql.substring(fromIndex, whereIndex);
		
		textoEntreFromEWhere = textoEntreFromEWhere.replaceAll("ON", "\n\t\tON");
		textoEntreFromEWhere = textoEntreFromEWhere.replaceAll("\n\tAND", "\n\t\tAND");
		
		logador.log("\ntextoEntreFromEWhere:\n" + textoEntreFromEWhere + "\n");
		
		formattedSql = antesDoFrom + textoEntreFromEWhere + depoisDoWhere;
		
		return formattedSql;
	}
}
