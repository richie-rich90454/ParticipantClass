import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
//HashMap only for challenge parts (detecting duplicate dates and not logging further instances, which is only preserving the first entry of the date)
import java.util.HashMap;
public class Participant {
    private String[] dates;
    private int[] fairly;
    private int[] very;
    private int dailyGoal;
    private String name;
    private int totalActiveMinutes;
    public Participant(String name, String fileName, int dailyGoal){
        this.name=name;
        this.dates=new String[1];
        this.fairly=new int[1];
        this.dailyGoal=dailyGoal;
        this.very=new int[1];
        this.totalActiveMinutes=0;
        HashMap<String, Integer> datesMap=new HashMap<String, Integer>();
        //only done to silence compile errors (wrong filename should be already filtered out by this point)
        try{
            File file=new File("./src/"+fileName);
            Scanner fileInput=new Scanner(file);
            int iterator=0;
            while (fileInput.hasNext()){
                String date=fileInput.next();
                fileInput.nextInt();//for skipping lightlyActive so that it does not inflate the values
                int currentFairly=fileInput.nextInt();
                int currentVery=fileInput.nextInt();
                datesMap.put(date, datesMap.getOrDefault(date, 0)+1);
                if (!(datesMap.getOrDefault(date, 0)>1)){
                    dates[iterator]=date;
                    fairly[iterator]=currentFairly;
                    this.totalActiveMinutes+=fairly[iterator];
                    very[iterator]=currentVery;
                    this.totalActiveMinutes+=very[iterator];
                    if (fileInput.hasNext()){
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
            }
        }
        catch (FileNotFoundException exception){
            throw new RuntimeException(exception);
        }
    }
    public int getGoalMeetDays(){
        int totalNumber=0;
        for (int i=0;i<fairly.length;i++){
            if (fairly[i]+very[i]>=dailyGoal){
                totalNumber++;
            }
        }
        return totalNumber;
    }
    public int getBestDayIndex(){
        int index=0;
        for (int i=0;i<fairly.length;i++){
            if (fairly[i]+very[i]>=fairly[index]+very[index]){
                index=i;
            }
        }
        return index;
    }
    public int getLongestStreak(){
        int longestStreak=1;
        int currentStreak=1;
        if (fairly[0]+very[0]<dailyGoal){
            longestStreak=0;
            currentStreak=0;
        }
        for (int i=1;i<fairly.length;i++){
            if (fairly[i]+very[i]>=dailyGoal){
                currentStreak++;
            }
            else{
                currentStreak=0;
            }
            longestStreak=Math.max(longestStreak,currentStreak);
        }
        return longestStreak;
    }
    public String toString(){
        String returnString="====================================================\n\t\t"+name+" - DATA FILE REPORT\n----------------------------------------------------";
        returnString+="\n\tDays logged: ";
        returnString+=dates.length;
        returnString+="\n\tDays that hit the 30-minute goal: "+getGoalMeetDays();
        returnString+="\n\tTotal active minutes: "+totalActiveMinutes;
        returnString+="\n\tAverage active minutes per day: "+(double)((int)(((double)totalActiveMinutes/dates.length)*1000))/1000;
        int bestDayIndex=getBestDayIndex();
        returnString+="\n\tBest day: "+dates[bestDayIndex]+" with "+(fairly[bestDayIndex]+very[bestDayIndex])+" active minutes";
        returnString+="\n\tLongest goal streak: "+getLongestStreak()+" days in a row\n";
        return returnString;
    }
    public static String leagueReport(Participant[] participants){
        String returnString="====================================================\n\t\t\t\t\tLEAGUE REPORT\n----------------------------------------------------\n\tGoal days ";
        returnString+="(goal="+participants[0].dailyGoal+" minutes): ";
        int[] goalDays=new int[participants.length];
        int championIndex=0;
        for (int i=0;i<participants.length;i++){
            goalDays[i]=participants[i].getGoalMeetDays();
            returnString+=participants[i].name+" "+ goalDays[i]+" ";
            if (goalDays[i]> goalDays[championIndex]){
                championIndex=i;
            }
        }
        returnString+="\n\tChampion: "+participants[championIndex].name+" with "+participants[championIndex].getGoalMeetDays()+" goal days";
        int[] daily=new int[participants[0].dates.length];
        int totalMinutes=0;
        int busiestDayIndex=0;
        int quietestDayIndex=0;
        for (int i=0;i<participants[0].dates.length;i++){
            for (int j=0;j<participants.length;j++){
                daily[i]+=participants[j].fairly[i];
                daily[i]+=participants[j].very[i];
            }
            totalMinutes+= daily[i];
            if (daily[i]> daily[busiestDayIndex]){
                busiestDayIndex=i;
            }
            if (daily[i]< daily[quietestDayIndex]){
                quietestDayIndex=i;
            }
        }
        returnString+="\n\tBusiest league day: "+participants[0].dates[busiestDayIndex]+" with "+ daily[busiestDayIndex]+" active minutes";
        returnString+="\n\tQuietest league day: "+participants[0].dates[quietestDayIndex]+" with "+ daily[quietestDayIndex]+" active minutes";
        returnString+="\n\tLeague total: "+totalMinutes+" active minutes over "+participants[0].dates.length+" days";
        return returnString;
    }
}
