package com.example._to100_week_one_hm.Bakery;


import com.example._to100_week_one_hm.CakeType.Frosting;
import com.example._to100_week_one_hm.CakeType.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {

    Frosting frosting;

    Syrup syrup;

  public CakeBaker(Frosting frosting, Syrup syrup){
      this.frosting=frosting;
      this.syrup=syrup;
  }

   public void bakeCake(){
        frosting.getFrostingType();
        syrup.getSyrupType();
    }


}
