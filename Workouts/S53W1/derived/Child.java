package derived;

import base.Parent;

public class Child extends Parent {
    public Child(int value) {
        super(value);
    }

    public int getValue() {
        return value;
    }
}
