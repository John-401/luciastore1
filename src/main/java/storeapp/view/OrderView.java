package storeapp.view;

import storeapp.domain.Order;
import storeapp.domain.validations.ValidationRules;
import storeapp.services.OrderPaidMethodSelector;
import storeapp.services.OrderStateSelector;
import storeapp.services.input.OrderService;
import storeapp.utils.FormRuleValidator;
import storeapp.utils.FormValidator;
import storeapp.utils.date.DateValidator;

import java.time.LocalDate;
import java.util.List;

public class OrderView {

    private final OrderService orderUseCase;



    public OrderView(OrderService orderUseCase){
        this.orderUseCase = orderUseCase;
    }

    public void createOrder(){

        LocalDate orderDate = DateValidator.readDate("Ingrese la fecha de la orden (dd/MM/yyyy): ");
        int customerId = FormValidator.validateInt("Ingrese el id del cliente");
        int productId= FormValidator.validateInt("Ingrese el id del producto");
        int quantity = FormRuleValidator.readInt("Ingrese la cantidad de productos", ValidationRules.POSITIVE_NUMBER , "Debe ingresar un cantidad positiva");
        String paidMethod = OrderPaidMethodSelector.PaidMethodSelector();
        String orderState = OrderStateSelector.selectOrderState();
        orderUseCase.createOrder(orderDate, customerId, productId, quantity, paidMethod, orderState);

    }


    public void getOrderById() {

        System.out.println("Buscar orden por id");
        int id_order = FormValidator.validateInt("Ingrese el Id a Buscar");
        Order order = orderUseCase.getOrderById(id_order).orElseThrow();

        System.out.println("Orden encontrada: " + order.getOrderId() + "\n" +
                "Fecha de  la Ordern" +order.getOrderDate()+ "\n" +
                "Nombre" + order.getCustomer().getName() + "\n" +
                "Apellido" + order.getCustomer().getLastName() + "\n" +
                "Producto" + order.getProduct().getDescription() + "\n" +
                "Cantidad" + order.getQuantity() + "\n" +
                "Precio Total" + order.getTotalPrice() + "\n" +
                "Metodo de Pago" + order.getPaidMethod() + "\n" +
                "Estado de la Orden" + order.getOrderStatus());
    }


    public void getAllOrders(){

        List<Order> orders = orderUseCase.getAllOrders();

        for(Order order: orders){
            System.out.println("Orden encontrada: " + order.getOrderId() + "\n" +
                    "Fecha de  la Ordern" +order.getOrderDate()+ "\n" +
                    "Nombre" + order.getCustomer().getName() + "\n" +
                    "Apellido" + order.getCustomer().getLastName() + "\n" +
                    "Producto" + order.getProduct().getDescription() + "\n" +
                    "Cantidad" + order.getQuantity() + "\n" +
                    "Precio Total" + order.getTotalPrice() + "\n" +
                    "Metodo de Pago" + order.getPaidMethod() + "\n" +
                    "Estado de la Orden" + order.getOrderStatus());
        }
    }


    public void deleteOrderById(){
        int id_order = FormValidator.validateInt("Ingrese el Id de la orden a eliminar");
        orderUseCase.deleteOrder(id_order);
        System.out.println("Orden eliminada correctamente");
    }

}
