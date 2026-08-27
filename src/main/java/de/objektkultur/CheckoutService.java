package de.objektkultur;


import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;

public class CheckoutService {
    private ProductCatalog catalog;

    public CheckoutService(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    public Receipt processOrder(Order order) {

        Properties discRate = new Properties();
        double endpreis = 0;
        double rabattbetrag = 0;
        double rabattrate = 0;
        double zwischenbetrag = 0;
        List<OrderLine> orderListe = order.lines();
        String discountWert;
        try{
            InputStream props = CheckoutService.class.getClassLoader().getResourceAsStream("discounts.properties");
            discRate.load(props);
            props.close();
            discountWert = discRate.getProperty(order.customer().status());
            rabattrate = (Double.parseDouble(discountWert)) * 0.01;
        }
        catch (IOException e){
            e.printStackTrace();
        }

        for(OrderLine line: orderListe){
            Product aktuellesProdukt = catalog.findById(line.productId());
            if(line.quantity() > aktuellesProdukt.stock()){
                System.out.printf("Bestellung nicht gültig, Artikel %s ist nicht so oft vorhanden", aktuellesProdukt.name());
                return null;
            }
            zwischenbetrag += (aktuellesProdukt.price()*line.quantity());
        }
        rabattbetrag = zwischenbetrag - (zwischenbetrag * rabattrate);
        endpreis = zwischenbetrag - rabattrate;

        if(endpreis < 50.00){
            endpreis += 4.90;
        }

        return new Receipt(order.id(), zwischenbetrag, rabattbetrag, endpreis);
    }
}