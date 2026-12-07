import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
public class Participant {
    private String[] dates;
    private int[] fairly;
    private int[] very;
    private int dailyGoal;
    private String name;
    private String fileName;
    public Participant(String name, String fileName){
        this.name=name;
        this.fileName=fileName;
    }
}
