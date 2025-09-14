import java.util.List;
import java.util.ArrayList;

class Component {
    private String id;
    private boolean enabled = true;
    private List<Component> children = new ArrayList<>();

    public Component(String id) {
        this.id = id;
    }

    public void add(Component component) {
        children.add(component);
    }

    public List<Component> getChildren() {
        return children;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        System.out.println("Component " + id + " set to " + (enabled ? "enabled" : "disabled"));
    }

    /*public static void main(String[] args) {
        Component c = new Component("123");
        Component c2 = new Component("13");
        Component c3 = new Component("1");
        c.add(c3);
        c3.add(c2);
        ComponentManager manager = new ComponentManager();
        manager.disableAll(c);
    }*/
}

class ComponentManager {
    public void disableAll(Component root) {
        root.setEnabled(false);
        for (Component child : root.getChildren()) {
            disableAll(child);
        }
    }
}