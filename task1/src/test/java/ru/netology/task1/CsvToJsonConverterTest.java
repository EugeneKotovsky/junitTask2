package ru.netology.task1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class CsvToJsonConverterTest {

    @Test
    @DisplayName("Проверка парсинга CSV в JSON и преобразование в список объектов Employee")
    void givenParseCSV_whenValidFile_thenReturnsEmployeeList() throws IOException {

        //given
        File csvFile = File.createTempFile("test", ".csv");
        try (FileWriter writer = new FileWriter(csvFile)) {
            writer.write("1,John,Doe,USA,30\n");
            writer.write("2,Jane,Smith,UK,25\n");
        }
        String[] columnMapping = {"id", "firstName", "lastName", "country", "age"};

        //when
        List<Employee> result = CsvToJsonConverter.parseCSV(columnMapping, csvFile.getAbsolutePath());

        //then
        assertEquals(2, result.size());
        Employee first = result.get(0);
        assertEquals(1, first.getId());
        assertEquals("John", first.getFirstName());
        assertEquals("Doe", first.getLastName());
        assertEquals("USA", first.getCountry());
        assertEquals(30, first.getAge());

        csvFile.deleteOnExit();
    }

    //Тест 2
    @Test
    @DisplayName("Проверка на несуществующий файл")
    void parseCSV_missingFile_returnsNull() throws IOException {
        //given
        String missingFile = "/no/such/file.csv";
        String[] columnMapping = {"id", "firstName", "lastName", "country", "age"};

        //then
        assertThatThrownBy(() -> CsvToJsonConverter.parseCSV(columnMapping, missingFile))
                .isInstanceOf(IOException.class)
                .hasMessageContaining("The system cannot find the path specified");
    }

    //Тест 3
    @Test
    @DisplayName("Проверка сериализации объектов в JSON")
    void listToJson_validList_returnsJsonArray() {
        //given
        List<Employee> employees = new ArrayList<>();
        Employee e1 = new Employee();
        e1.setId(1);
        e1.setFirstName("John");
        e1.setLastName("Doe");
        e1.setCountry("USA");
        e1.setAge(30);
        employees.add(e1);

        Employee e2 = new Employee();
        e2.setId(2);
        e2.setFirstName("Jane");
        e2.setLastName("Smith");
        e2.setCountry("UK");
        e2.setAge(25);
        employees.add(e2);

        //when
        String json = JsonHelper.listToJson(employees);

        // then
        assertNotNull(json);
        assertTrue(json.contains("\"id\": 1"));
        assertTrue(json.contains("\"firstName\": \"John\""));
        assertTrue(json.contains("\"age\": 30"));
    }
}