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
        this.dates=new String[1];
        this.fairly=new int[1];
        this.very=new int[1];
        try{
            File file=new File(fileName);
            Scanner fileInput=new Scanner(file);
            int iterator=0;
            while (fileInput.hasNext()){
                dates[iterator]=fileInput.next();
                fairly[iterator]=fileInput.nextInt();
                very[iterator]=fileInput.nextInt();
                iterator++;
                String[] newDates=new String[dates.length+1];
                int[] newFairly=new int[fairly.length+1];
                int[] newVery=new int[very.length+1];
                for (int i=0;i<iterator;i++){
                    newDates[i]=dates[i];
                    newFairly[i]=fairly[i];
                    newVery[i]=very[i];
                }
                dates=newDates;
                fairly=newFairly;
                very=newVery;
            }
        }
        catch (FileNotFoundException exception){
            System.out.println("File not found");
        }
    }
    public String toString(){
        String returnString="Days logged: ";
        returnString+=dates.length;
        returnString+="\nDays that hit the 30-minute goal: "+very.length;
    }
}
