package ru.netology.task1;

import com.opencsv.CSVReader;
import com.opencsv.bean.ColumnPositionMappingStrategy;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class CsvToJsonConverter {
    public static void main(String[] args) throws IOException {
        String[] columnMapping = {"id", "firstName", "lastName", "country", "age"};
        String csvFile = "data.csv";
        String jsonFile = "data.json";

        List<Employee> list = parseCSV(columnMapping, csvFile);
        String json = JsonHelper.listToJson(list);
        JsonHelper.writeString(json, jsonFile);
    }

    static List<Employee> parseCSV(String[] columnMapping, String fileName) throws IOException {
        CSVReader csvReader = new CSVReader(new FileReader(fileName));
        ColumnPositionMappingStrategy<Employee> strategy = new ColumnPositionMappingStrategy<>();
        strategy.setType(Employee.class);
        strategy.setColumnMapping(columnMapping);

        CsvToBean<Employee> csvToBean = new CsvToBeanBuilder<Employee>(csvReader)
                .withMappingStrategy(strategy)
                .build();
        return csvToBean.parse();
    }
}