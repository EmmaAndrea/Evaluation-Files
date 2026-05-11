
class Thingie {
    int key;
    Thingie left, right;

    public Thingie(int item) {
        key = item;
        left = right = null;
    }
}

public class Shrub {
    Thingie start;

    public Shrub() {
        start = null;
    }

    public void put(int key) {
        start = putPut(start, key);
    }

    private Thingie putPut(Thingie start, int key) {
        if (start == null) {
            start = new Thingie(key);
            return start;
        }

        if (key < start.key)
            start.left = putPut(start.left, key);
        else if (key > start.key)
            start.right = putPut(start.right, key);

        return start;
    }

    public boolean look(int key) {
        return lookLook(start, key);
    }

    private boolean lookLook(Thingie start, int key) {
        if (start == null)
            return false;

        if (start.key == key)
            return true;

        if (key < start.key)
            return lookLook(start.left, key);
        else
            return lookLook(start.right, key);
    }
}