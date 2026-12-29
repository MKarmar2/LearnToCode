import java.util.ArrayList;

interface orders{
    String getStatus(String orderId);

    void setStatus(String orderId);

    String getPaymentStatus(String orderId);

    void setPaymentStatus(String orderId);

    String creatOrder();

    ArrayList<String> listOrderIds(); 
}