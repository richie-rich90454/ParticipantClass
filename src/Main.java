import java.util.ArrayList;
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the daily goal for active minutes: ");
        int dailyGoal=input.nextInt();
        System.out.print("How many entries are in the league: ");
        int entryCount=input.nextInt();
        ArrayList<Participant> participants=new ArrayList<Participant>();
        System.out.println();
        for (int i=0; i<entryCount; i++){
            System.out.print("Entry")
            participants.add(new Participant());
        }
    }
}