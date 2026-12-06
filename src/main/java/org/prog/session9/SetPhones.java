package org.prog.session9;

import java.util.*;

public class SetPhones {
    public static void main(String[] args) {
        Android andr1 = new Android();
        andr1.addContacts("Anna","11111");
        andr1.addContacts("John","22222");
        andr1.addContacts("Julie","33333");

        Android andr2 = new Android();
        andr2.addContacts("John","44444");
        andr2.addContacts("Julie","55555");
        andr2.addContacts("Rafael","74896");

        Android andr3 = new Android();
        andr3.addContacts("Rafael","88888");
        andr3.addContacts("Julie","99999");
        andr3.addContacts("John","45632");


        andr2.getNameByNumber("44444");
       System.out.println(andr2.getNameByNumber("44444"));
        andr2.getNumberByName("John");
        System.out.println(andr2.getNumberByName("John"));
    }

}

