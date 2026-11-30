package org.prog.session9;

import org.prog.session7.object.Android;

import javax.swing.text.Keymap;
import java.util.*;


public class MapsPhones {
    public static void main(String[] args) {


        Map<String, String> contacts = new HashMap<>();
        contacts.put("John", "+555-1234");
        contacts.put("Jane", "+554-2516");
        contacts.put("Julie", "+483-2784");
        contacts.put("Anna", "+147-8523");
        contacts.put("Sem", "+258-3691");
        contacts.put("Jenny", "+789-4321");
        contacts.put("Bob", "+654-3698");

        System.out.println(contacts.get("Bob"));

       String key = null;
        for(int i = 0; i < contacts.size(); i++) {
                 if(contacts.containsValue("+483-2784")) {
                      contacts.keySet();

                     System.out.println() ;
                 }

               System.out.println();

           }

    }}
