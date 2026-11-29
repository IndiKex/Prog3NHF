package main.io.csvparser;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class CSVParserTest {
	
	@TempDir
	static File sharedTempDir;
	static File file;
	static String[] fieldNames = {"id", "username"};
	static String[][] dataExpected = {
		{"0", "jozsef"},
		{"1", "kiss jozsef"},
		{"130", "14"}
	};
	
	@BeforeAll
	static void createFile() {
		
		try {
			file = new File(sharedTempDir, "data.txt");
			file.createNewFile();
			BufferedWriter bw = new BufferedWriter(new FileWriter(file));
			bw.write(
				fieldNames[0] + "," + fieldNames[1] + "\n" +
				dataExpected[0][0] + ",\"" + dataExpected[0][1] + "\"\n" +
				dataExpected[1][0] + ",\"" + dataExpected[1][1] + "\"\n" +
				dataExpected[2][0] + ",\"" + dataExpected[2][1] + "\"\n"
			);
			bw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	@Test
	void testFieldNames() {
		List<String> fieldNamesActual = CSVParser.getFieldNames(file);
		assertEquals(Arrays.asList(fieldNames), fieldNamesActual);
	}
	
	@Test
	void testFieldNamesFullParser() {
		CSVParser.parse(file, new Container() {
			public void addRow(List<String> data) {
				
			}
			
			public void addFields(List<String> fields) {
				assertEquals(Arrays.asList(fieldNames), fields);
			}
		});
	}
	
	@Test
	void testDataFullParser() {
		CSVParser.parse(file, new Container() {
			public void addRow(List<String> data) {
				int i = Integer.parseInt(data.get(0));
				List<String> expected = new ArrayList<>();
				expected.add(Integer.toString(i));
				expected.addAll(Arrays.asList(dataExpected[i]));
				assertEquals(expected, data);
			}
			
			public void addFields(List<String> fields) {
				
			}
		});
	}
	
	@Test
	void testDataLineParser() {
		List<String> readRecord = CSVParser.parseLine(file, 1);
		assertEquals(Arrays.asList(dataExpected[0]), readRecord);
	}
}
