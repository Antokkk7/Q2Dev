package io.cucumber.skeleton;

import java.util.*;

public class OmbreBlanche {

    List<Livre> basket = new ArrayList<>();
    Map<Integer, Integer> mapBasket = new HashMap<Integer, Integer>();

    public void addToBasket(Livre livre) {
        if (mapBasket.containsKey(livre.getTome())) {
            mapBasket.put(livre.getTome(), mapBasket.get(livre.getTome()) + 1);
        } else {
            mapBasket.putIfAbsent(livre.getTome(), 1);
        }
    }

    public double basketPrice() {
        double total = 0.0;
        int nbKey = mapBasket.size();
        int nbLivre = 0;
        Iterator<Map.Entry<Integer, Integer>> iterator = mapBasket.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<Integer, Integer> entre = iterator.next();
            nbLivre += entre.getValue();
        }
        total = nbLivre * 8.0;


        switch (nbKey) {
            case 2:
                total = total*0.95;
                break;
            case 3:
                total = total*0.9;
                break;
            case 4:
                total = total*0.8;
                break;
        }

        return total;


    }


}
