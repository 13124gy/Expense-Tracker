package mode1;
import java.time.LocalDate;

public class Record{
    private LocalDate date;
    private String category;
    private double amout;
    private String note;

    public Record(LocalDate date,String category,double amout,String note){
        this.date =date;
        this.category =category;
        this.amout =amout;
        this.note =note;
    }
    public LocalDate getDate(){
        return date;
    }
    public String getCategory(){
        return category;
    }
    public double getAmout(){
        return amout;
    }
    public String getNote(){
        return note;
    }

    @Override
    public String toString(){
        return date +"|" +category+"|"+amout+"|"+note;
    }
}

