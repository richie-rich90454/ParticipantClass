import java.util.Scanner;
public class StepChallenge {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the daily goal for active minutes: ");
        int dailyGoal=input.nextInt();
        System.out.print("How many entries are in the league: ");
        int entryCount=input.nextInt();
        input.nextLine();
        Participant[] participants=new Participant[entryCount];
        System.out.println();
        for (int i=0; i<entryCount; i++){
            System.out.print("Entry "+(i+1)+" athlete name: ");
            String athleteName=input.nextLine();
            System.out.print("Entry "+(i+1)+" data file: ");
            String dataFileName=input.nextLine();
            participants[i]=new Participant(athleteName, dataFileName, dailyGoal);
        }
        for (Participant participant:participants){
            System.out.println(participant);
        }
        input.close();//since it is required by the rubric
    }
}