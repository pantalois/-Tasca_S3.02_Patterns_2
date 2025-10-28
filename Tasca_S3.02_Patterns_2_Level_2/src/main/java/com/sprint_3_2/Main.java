package com.sprint_3_2;

import com.sprint_3_2.model.Broker;
import com.sprint_3_2.model.BrokerageFirm;

public class Main {
    public static void main(String[] args) {

        Broker broker = new Broker();
        BrokerageFirm loisFirm = new BrokerageFirm("Lois Firm");
        BrokerageFirm miguelFirm = new BrokerageFirm("Miguel Firm");
        BrokerageFirm mariaFirm = new BrokerageFirm("María Firm");




        broker.subscribe(loisFirm);
        broker.subscribe(miguelFirm);
        broker.subscribe(mariaFirm);

        broker.setState("Stock of INTEL down by 5%");
        broker.unsubscribe(loisFirm);
        broker.setState("Stock of AMAZON down by 5%");
        broker.setState("Stock of GOOGLE down by 5%");
        broker.setState("Stock of NVIDIA down by 5%");

    }
}