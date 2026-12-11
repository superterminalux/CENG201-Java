package Exercise_2;

import Exercise_2.game.inventory.Item;
import Exercise_2.game.inventory.Inventory;

public class GameShop {
    public static void main(String[] args) {

        Inventory shop = new Inventory();

        // Creates 3 Item objects and adds them to the inventory
        Item game1 = new Item("Galaxy Racer",  "Racing",  12, "GR-4421");
        Item game2 = new Item("Shadow Realm",  "RPG",      5, "SR-8873");
        Item game3 = new Item("Pixel Legends", "Strategy", 3, "PL-0091");

        shop.addItem(game1);
        shop.addItem(game2);
        shop.addItem(game3);

        // Prints current inventory
        shop.displayAll();

        System.out.println();

        game1.sell(4);
        game2.sell(6);

        System.out.println();
        shop.displayAll();

        System.out.println();

        // Calls auditSerialCodes() to display serial codes via Inventory
        shop.auditSerialCodes();

        // System.out.println(game1.getSerialCode());
        // This fails to compile because getSerialCode() is package-private in Exercise_2.game.inventory,
        // and GameShop is outside that package.
    }
}