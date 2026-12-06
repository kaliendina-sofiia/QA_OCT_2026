package org.prog.session9;

import org.prog.session7.object.IPhone;
import org.prog.session7.object.MyPhoneExeption;

import java.util.*;
import java.util.Random;
public class Android implements IPhone  {
    public String color;
    public String model;
    public List<String> nameList = new ArrayList<>();
    public List<String> numberList = new ArrayList<>();

    public void addContacts(String name, String number) {
        nameList.add(name);
        numberList.add(number);
    }
        public String getNameByNumber (String number) {
        for(int i = 0; i < numberList.size(); i++) {
           if (numberList.get(i).equals(number)) {
               return nameList.get(i);}
        }
        return null;
    }
        public String getNumberByName (String name) {
            for (int i = 0; i < nameList.size(); i++) {
                if (nameList.get(i).equals(name)) {
                    return numberList.get(i);

                }
            }
      return null;
        }
//    @Override
//     public List<String>
    @Override
    public String toString() {
        return "Android [color=" + color+ ", model=" + model + "]" ;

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


//    public List<Android> addColorAndModel( List<Android> andr, List<String> colors , List<String> models) {
//        Random rand = new Random();
//        for (int i = 0; i < andr.size(); i++) {
//            andr.get(i).model = models.get(rand.nextInt(models.size()));
//            andr.get(i).color = colors.get(rand.nextInt(colors.size()));
//            if ((andr.get(i).color == null) || (andr.get(i).model == null)) {
//                throw new MyPhoneExeption(colors, models);
//            }}
//            return andr;
//        }
//        public List<Android> getColorAndModel(List<Android> andr, List<String> colors, List<String> models) {
//        return addColorAndModel(andr, colors, models);
//        }



}


