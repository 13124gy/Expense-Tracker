package ExpenseService;
import mode1.Record;
import util.FileUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExpenseService {
    private List<Record> records;

    public ExpenseService(){
        records = FileUtil.loadRecords();
    }
    public void addRecord(Record record){
        records.add(record);
        FileUtil.saveRecords(records);
    }
    public List<Record> getRecords(){
        return records;
    }
    public Map<String, Double>getMonthlySummary(int year,int month) {
        Map<String, Double> summary = new HashMap<>();
        double income = 0;
        double expense = 0;
        for (Record record : records) {
            if (record.getDate().getYear() == year && record.getDate().getMonthValue() == month) {
                if (record.getAmout() > 0) {
                    income += record.getAmout();
                } else {
                    expense += Math.abs(record.getAmout());
                }
            }
        }
        summary.put("income", income);
        summary.put("expense", expense);
        summary.put("balance", income - expense);
        return summary;
    }
}
