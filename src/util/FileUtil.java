package util;
import mode1.Record;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {
    private static  final String FILE_PATH ="../data/records.txt";
    public static List<Record> loadRecords(){
        List<Record> records = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()){
            return records;
        }
        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            while((line = reader.readLine()) !=null){
                String[] parts =line.split("\\|");
                if (parts.length ==4){
                    LocalDate date =LocalDate.parse(parts[0].trim());
                    String category = parts[1].trim();
                    double amount = Double.parseDouble(parts[2].trim());
                    String note = parts[3].trim();
                    records.add(new Record(date,category,amount,note));
                }
            }
        }catch (IOException e){
            e.printStackTrace();
        }
        return records;
    }

}
