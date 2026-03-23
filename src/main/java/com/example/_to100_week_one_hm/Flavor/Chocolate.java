package com.example._to100_week_one_hm.Flavor;

import com.example._to100_week_one_hm.CakeType.Frosting;
import com.example._to100_week_one_hm.CakeType.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@ConditionalOnProperty(name="Cake.type",havingValue = "chocolate")
public class Chocolate implements Frosting, Syrup {
    @Override
    public void getFrostingType() {
        System.out.println("Chocolate Frosting added");
    }

    @Override
    public void getSyrupType() {
        System.out.println("Chocolate Syrup added");
    }
}
