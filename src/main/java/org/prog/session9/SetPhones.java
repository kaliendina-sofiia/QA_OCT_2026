package org.prog.session9;

import java.util.*;

public class SetPhones {
    public static void main(String[] args) {
        Android andr1 = new Android();
        andr1.addContacts("John","11111");
        andr1.addContacts("Lusy","22222");
        andr1.addContacts("Jane","33333");

        Android andr2 = new Android();
        andr2.addContacts("John","44444");
        andr2.addContacts("Anna","55555");

        Android andr3 = new Android();
        andr3.addContacts("Jane","77777");
        andr3.addContacts("Kate","88888");
        andr3.addContacts("Pedro","99999");


        andr3.getNumberByName("Jane");
        System.out.println(andr3.getNumberByName("Jane"));
        andr2.getNameByNumber("55555");
        System.out.println(andr2.getNameByNumber("55555"));
        andr1.getNameByNumber("11111");
        System.out.println(andr1.getNameByNumber("11111"));



    }

}

