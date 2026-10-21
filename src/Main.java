import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        ArrayList<Delivery> deliveries=new ArrayList<>();
        System.out.println("how many deliveries");
        int count=input.nextInt();
        for (int i=1; i<=count;i++){
            System.out.println("Delivery" +i+ "-type(R/E):");
            String type=input.next();
            System.out.println("Delivery" +i+ "-distance(km):");
            int distance=input.nextInt();
            System.out.println("Delivery" +i+ "-weight(kg):");
            int weight=input.nextInt();
            if(type.equals("R")){
                deliveries.add(new RegularDelivery(distance,weight));

            }else if (type.equals("E")){
                deliveries.add(new ExpressDelivery(distance,weight));

            }

        }
        System.out.println("/n---- Delivery fee summary--");
        long total=0;
        for (int i=0;i< deliveries.size();i++){
            long fee=deliveries.get(i).calculatefee();
            System.out.println("Delivery"+(i+1)+":"+fee+"units");
            total=total+fee;
        }
        System.out.println("total Delivery fees"+total+"units");
        input.close();
    }


}
