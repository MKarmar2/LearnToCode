import java.util.ArrayList;
import java.util.UUID;


class Orders{
    private ArrayList<ArrayList<String>> ordersList = new ArrayList<>(); //the inner list will contain <String model, int quntaty, String mat, String acontId, orderID, orderStatus, orderPaymentStatus>

    String getStatus(String orderId){
        return null;
    };

    void setStatus(String orderId){};

    String getPaymentStatus(String orderId){
        return null;
    };

    void setPaymentStatus(String orderId){};
    //orderStatus, orderPaymentStatus

    public String creatOrder(String model, int quntaty, String mat, String acontId){
        ArrayList<String> order = new ArrayList<String>();
        order.add(model);
        order.add(Integer.toString(quntaty));
        order.add(mat);
        order.add(acontId);
        String orderId =UUID.randomUUID().toString();
        order.add(orderId);
        order.add("new");
        order.add("unPaid");
        ordersList.add(order);
        return orderId;
    };

    ArrayList<String> listOrderIds(){
        ArrayList<String> listOfOderIds = new ArrayList<String>();
        for (ArrayList<String> order : ordersList) {
            String orderId = order.get(4);
            listOfOderIds.add(orderId);
        }
        return listOfOderIds;
    };

    public static void main(String[]args){
        Orders OrderSystem = new Orders();
        OrderSystem.creatOrder("Dragon", 2, "PLA", "MKAR");
        OrderSystem.creatOrder("whale", 2, "PLA", "MKAR");
        OrderSystem.creatOrder("Bomb", 2, "PLA", "Morten");
        ArrayList <String> IDs = OrderSystem.listOrderIds();
        for(String ID : IDs){
            System.out.println(ID);
        }
    };
    
}
