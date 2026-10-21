public class RegularDelivery extends Delivery{

    RegularDelivery(int distance,int weight){
        super( distance, weight);
    }
   @Override
   public long calculatefee() {
        return 10+(2*distance)+weight;
   }
}
