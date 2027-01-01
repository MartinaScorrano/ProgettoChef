package it.univaq.model;

import java.io.FileWriter;
import java.io.IOException;
import it.univaq.model.Exportable;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe ShoppingList utilizzata per modellare la lista della spesa
 * contenente gli ItemToBuy
 */
public class ShoppingList implements Exportable {
    private List<ItemToBuy> shoppingList;
    private WeeklyPlan choosenPlan;

    /**
     * Metodo costruttore della classe ShoppingList
     * 
     * @param choosenPlan il piano settimanale scelto da cui generare una lista
     *                    della spesa
     */
    public ShoppingList(WeeklyPlan choosenPlan) {
        this.choosenPlan = choosenPlan;
        this.shoppingList = new ArrayList<>();
    }

    public ShoppingList() {
        this.choosenPlan = null;
        this.shoppingList = new ArrayList<>();
    }

    /**
     * Metodo getter per la lista della spesa
     * 
     * @return la lista della spesa
     */
    public List<ItemToBuy> getShoppingList() {
        return shoppingList;
    }

    /**
     * Metodo per aggiungere un Item alla lista della spesa
     * 
     * @param itemToBuy l'item da aggiungere
     */

    public void addItemToBuy(ItemToBuy itemToBuy) {
        shoppingList.add(itemToBuy);
    }

    /**
     * Metodo getter per il piano settimanale
     * 
     * @return il piano settimanale scelto
     */
    public WeeklyPlan getWeeklyPlan() {
        return choosenPlan;
    }

    /**
     * Metodo setter per il piano scelto
     * 
     * @param piano il piano settimanale scelto da cui generare una lista della
     *              spesa
     */
    public void setWeeklyPlan(WeeklyPlan plan) {
        this.choosenPlan = plan;
    }

    @Override
    public String toString() {
        if (choosenPlan == null) {
            return "Lista: " + shoppingList;
        }
        return "Per il piano settimanale iniziato il giorno " + choosenPlan.getStartDate() +
                "hai bisogno dei seguenti ingredienti: " + shoppingList;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof ShoppingList))
            return false;
        ShoppingList shop = (ShoppingList) obj;
        return this.shoppingList.equals(shop.getShoppingList());
    }

    @Override
    public void export(String filePath) throws IOException {
        try (FileWriter writer = new FileWriter(filePath)) {
            for (ItemToBuy item : shoppingList) {
                writer.write(item.isPurchased() + " - " + item.getIngredient().getName() + " "
                        + item.getQuantityToPurchase() + " " + item.getIngredient().getMeasure() + "\n");
            }

        }
    }

}
