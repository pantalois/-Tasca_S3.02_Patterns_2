package com.sprint_3_2;

import com.sprint_3_2.model.Broker;
import com.sprint_3_2.model.BrokerageFirm;

public class Main {
    public static void main(String[] args) {

        Broker broker = new Broker();
        new BrokerageFirm("J.P.Morgan", broker);
        BrokerageFirm loisFirm = new BrokerageFirm("Lois Firm", broker);


        broker.setState("Stock of INTEL down by 5%");
        broker.unsubscribe(loisFirm);
        broker.setState("Stock of AMAZON down by 5%");
        broker.setState("Stock of GOOGLE down by 5%");
        broker.setState("Stock of NVIDIA down by 5%");

    }
}