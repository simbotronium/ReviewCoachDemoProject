package de.objektkultur;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class RefundService {
    private OrderStore orderStore;

    public RefundService(OrderStore orderStore) {
        this.orderStore = orderStore;
    }

    public RefundConfirmation processRefund(String orderId, String reason) {

        Properties gebuehrRate = new Properties();
        double erstattungsbetrag = 0;
        double gebuehr = 0;
        double gebuehrrate = 0;
        String statusWert;

        try{
            InputStream props = RefundService.class.getClassLoader().getResourceAsStream("refunds.properties");
            gebuehrRate.load(props);
            props.close();
        }
        catch (IOException e){
            e.printStackTrace();
        }

        PlacedOrder bestellteBestellung = orderStore.findByOrderId(orderId);
        erstattungsbetrag = bestellteBestellung.receipt().total();
        statusWert = bestellteBestellung.customer().status();

        if(!reason.equals("DEFECT")){
            gebuehrrate = (Double.parseDouble(gebuehrRate.getProperty(statusWert))) * 0.01;
            gebuehr = erstattungsbetrag * gebuehrrate;

            if(erstattungsbetrag >= 100.00 && gebuehr > 10.00){
                gebuehr = 10.00;
            }
        }

        double nettoerstattung = erstattungsbetrag - gebuehr;

        return new RefundConfirmation(orderId, erstattungsbetrag, gebuehr, nettoerstattung);
    }
}