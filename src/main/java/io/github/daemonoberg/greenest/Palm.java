package io.github.daemonoberg.greenest;

// Palm extends Plant to reuse common attributes and methods,
// reducing code duplication through inheritance.
public class Palm extends Plant {
    public Palm(String name, double height) {
        super(name, height);
    }

    public Palm(int id, String name, double height) {
        super(id, name, height);
    }
}
