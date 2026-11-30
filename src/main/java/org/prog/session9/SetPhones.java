package org.prog.session9;

import java.util.*;

public class SetPhones {
    public static void main(String[] args) {
        List<String> phones = new ArrayList<>();
        phones.add("11111");
        phones.add("22222");
        phones.add("33333");
        phones.add("44444");
        phones.add("55555");
        phones.add("66666");
        phones.add("77777");
        phones.add("88888");
        phones.add("99999");

        List<String> persons = new ArrayList<>();
        persons.add("John");
        persons.add("Jane");
        persons.add("Julie");
        persons.add("Roberto");
        persons.add("Rafael");
        persons.add("Antonio");
        persons.add("Anna");
        persons.add("Anjela");
        persons.add("Kate");

   Map<String,String> searchByName = new HashMap<>();
   for(int i=0;i<phones.size();i++){
       searchByName.put(persons.get(i),phones.get(i));

   }
   System.out.println(searchByName.get("John"));

   Map<String,String> searchByNumber = new HashMap<>();
   for(int i=0;i<phones.size();i++){
       searchByNumber.put(phones.get(i),persons.get(i));
   }
        System.out.println(searchByNumber.get("77777"));
    }

}
