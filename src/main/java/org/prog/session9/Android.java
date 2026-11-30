package org.prog.session9;

import org.prog.session7.object.IPhone;

import java.util.*;

public class Android implements IPhone  {
    public String color;
    public String model;
    @Override
    public String toString() {
        return "Android [color=" + color + ", model=" + model + "]";
    }


    @Override
    public void call() {
        System.out.println("Android call");
    }

    @Override
    public void unlock() {
        System.out.println("Android unlock");

    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Android) {
            Android andr = (Android) o;
            andr.color.equals(this.color);
            andr.model.equals(this.model);
           return andr.color.equals(this.color) && andr.model.equals(this.model);
        }
          return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, model);
    }


    Set<String> phoneNumber = new HashSet<>();


}


