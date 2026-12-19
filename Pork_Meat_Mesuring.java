import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Stack;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;

public class Pork_Meat_Mesuring {

            Pork_Meat_Mesuring(){
                System.out.println("Hello Sunaram Tudu");
            }


            static LocalDate month=LocalDate.now();
           final String Name="--NICE PORK MEAT CENTER--";
           static int prize=380;
           final int Now_Year=2026;
           String filename="prize_Of_history.txt";
        String Name_of_company(){
        System.out.println(Name);
        return Name; 
    }
    public int data(){
        System.out.println("DAYS-->"+month.getDayOfWeek()+"  " +"DATE"+"--->"+month.getDayOfMonth()+"/"+month.getMonth()+"/"+month.getYear());
        return 0;
    }
              //incresePrize
       public int incresePrize(){
        final int In_Prize=20;
        int Base_Year=month.getYear();
        // int Base_Year=2029;
        return prize+(Base_Year-Now_Year)*In_Prize;
       }
    //    int NowPrize=;
        public double Mesuring_Meat_In_Rupes(int rupes){
                        System.out.println("NOW PRIZE PER KG "+incresePrize());
            double resulte=(double)rupes/incresePrize()*1000.00;
            System.out.println(rupes+" OF MEAT ==>"+resulte);
            return resulte;
        }

        public int Mesuring_Meat_In_Gram(double gram){
            System.out.println("NOW PRIZE PER KG "+incresePrize());
            double res=(incresePrize()/1000.00*gram);
            int re=(int)res;
            System.out.println(gram+" GRAM OF MEAT ==>"+re);
            return re;
        }

        public void Store_History(){
           try{
            File f=new File(filename);
           FileWriter fw=new FileWriter(filename);
           BufferedWriter bw=new BufferedWriter(fw);
           bw.write("\n"+Name);
           bw.write("\n"+"DAY=>"+month.getDayOfWeek()+"DATE=>"+month.getDayOfMonth()+"/"+month.getMonth()+"/"+month.getYear());
           bw.write("\n"+"["+Now_Year+" "+incresePrize()+"]");
           bw.close();
           System.out.println("Save History .");
           }
           catch(Exception e){
            e.printStackTrace();
           }
        }

        //Showing History
        public String Showing_History(){
            System.out.println("This Year Of History .");
           try{
                File f2=new File(filename);
            Scanner data=new Scanner(f2);
            while(data.hasNextLine()){
            String read=data.nextLine();
            System.out.println(read);
        }
           }
           catch(Exception e){
            System.out.println("OCCURED ERRORS !");
            e.printStackTrace();
           }
            return null;
        }
      
    public void operater(){
         System.out.println("---KG OR RS--- ");
         System.out.println("If get the history orize meats");
         System.out.println("Enter H");
        System.out.println("CHOOSING THE MESURING TYPES ");
            Scanner sc=new Scanner(System.in);
            String ch=sc.nextLine();
        while(ch.toUpperCase() !="KG" || ch.toUpperCase() !="RS" || ch.toUpperCase() !="H"){
            switch (ch.toUpperCase()) {
                case "KG":
                     System.out.println("HOW MANY GARM OF MEAT ");
                         double gram=sc.nextDouble();
                    Mesuring_Meat_In_Gram(gram);
                    break;
                case "RS":
                        System.out.println("HOW MANY RUPES OF MEAT ");
                         int rupes=sc.nextInt();
                    Mesuring_Meat_In_Rupes(rupes);
                    break;
                case "H":
                    Showing_History();
                    break;
                default:
                    System.out.println("IVAILD CHOOSING OPERATION !");
                    break;
            }
            break;
        }
        operater();
    }
    
    public static void main(String args[]){
        Pork_Meat_Mesuring meat=new Pork_Meat_Mesuring();
        // System.out.println("Main Prize=>"+meat.incresePrize());
        meat.Store_History();
        meat.operater();
        
    }
}
