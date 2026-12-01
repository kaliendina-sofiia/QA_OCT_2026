package org.prog.session9;

import org.prog.session7.object.IPhone;
import org.prog.session7.object.MyPhoneExeption;

import java.util.*;
import java.util.Random;
public class Android implements IPhone  {
    public String color;
    public String model;
    public List <String> colors;
    public List <String> models;
    public Map<String, String> searchByNumber = new HashMap<>();
    public Map<String,String> searchByName = new HashMap<>();
    public List<Android> andr = new ArrayList<>();

    public void addContacts(List<String> persons, List<String> phones) {
        for(int i=0;i<persons.size();i++){
            searchByNumber.put(persons.get(i),phones.get(i));
            searchByName.put(phones.get(i),persons.get(i));}
        }
        public String getNameByNumber (String number)
                 {return searchByNumber.get(number);}
        public String getNumberByName (String name)
                   {return searchByName.get(name);}



    public List<Android> addColorAndModel( List<Android> andr, List<String> colors , List<String> models) {
        Random rand = new Random();
        for (int i = 0; i < andr.size(); i++) {
            andr.get(i).model = models.get(rand.nextInt(models.size()));
            andr.get(i).color = colors.get(rand.nextInt(colors.size()));
            if ((andr.get(i).color == null) || (andr.get(i).model == null)) {
                throw new MyPhoneExeption(colors, models);
            }}
            return andr;
        }
        public List<Android> getColorAndModel(List<Android> andr, List<String> colors, List<String> models) {
        return addColorAndModel(andr, colors, models);
        }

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





}


