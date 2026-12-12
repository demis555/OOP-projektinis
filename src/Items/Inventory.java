package Items;

import Character.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventory {

    private final List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException(
                    "Item cannot be null.");
        }

        items.add(item);
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    public boolean useItem(int index, Player player) {

        if (index < 0 || index >= items.size()) {
            return false;
        }

        Item item = items.get(index);

        if (!item.use(player)) {
            return false;
        }

        items.remove(index);

        return true;
    }
}