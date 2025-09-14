import java.util.ArrayList;
import java.util.List;

class Item {
    private int value;

    public Item(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    /*public static void main(String[] args) {
        Item item1 = new Item(12);
        Item item2 = new Item(40);
        Container c = new Container(item1);
        Container c2 = new Container(item2);
        List<Container> list = new ArrayList<>();
        list.add(c);
        list.add(c2);
        Container top = new Container(list);
        ValueCalculator calu = new ValueCalculator();
        int total = calu.calculateTotalValue(top);
        System.out.println(total);
    }*/
}

class Container {
    private Item item;
    private List<Container> containers;

    public Container(Item item) {
        this.item = item;
        this.containers = null;
    }

    public Container(List<Container> containers) {
        this.item = null;
        this.containers = containers;
    }

    public boolean isItem() {
        return item != null;
    }

    public Item getItem() {
        return item;
    }

    public List<Container> getContainers() {
        return containers;
    }
}

class ValueCalculator {
    public int calculateTotalValue(Container container) {
        if (container.isItem()) {
            return container.getItem().getValue();
        }
        int sum = 0;
        for (Container nestedContainer : container.getContainers()) {
            sum += calculateTotalValue(nestedContainer);
        }
        return sum;
    }
}