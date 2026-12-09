import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class StepChallenge {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("====================================================\n\t\t\tSTEP CHALLENGE LEAGUE\n====================================================\n");
        System.out.print("Enter the daily goal for active minutes: ");
        int dailyGoal=input.nextInt();
        System.out.print("How many entries are in the league: ");
        int entryCount=input.nextInt();
        System.out.println();
        input.nextLine();
        Participant[] participants=new Participant[entryCount];
        String[] names=new String[entryCount];
        String[] files =new String[entryCount];
        for (int i=0; i<entryCount; i++){
            System.out.print("Entry "+(i+1)+" athlete name: ");
            names[i]=input.nextLine();
            System.out.print("Entry "+(i+1)+" data file: ");
            files[i]=input.nextLine();
            boolean isFileValid=false;
            while (!isFileValid){
                try{
                    File file=new File("./src/"+ files[i]);
                    Scanner fileReader=new Scanner(file);
                    isFileValid=true;
                }
                catch (FileNotFoundException exception){
                    System.out.print("File not found, please enter a valid file name: ");
                    files[i]=input.nextLine();
                }
            }
        }
        System.out.println();
        for (int i=0;i<entryCount;i++){
            participants[i]=new Participant(names[i], files[i], dailyGoal);
        }
        for (Participant participant:participants){
            System.out.println(participant);
        }
        System.out.println();
        System.out.println(Participant.leagueReport(participants));
        input.close();//since it is required by the rubric
    }
}