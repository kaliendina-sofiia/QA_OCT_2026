package org.prog.session10;
import org.junit.jupiter.api.Assertions;
import org.prog.session9.Android;
import org.testng.annotations.Test;



public class AndroidTest{
    @Test
    public void testAndroid(){
        Android android = new Android();
        Assertions.assertNotNull(android);
        android.model = "model";
        Assertions.assertEquals(android.model, "model");
        android.color = "color";
        Assertions.assertEquals(android.color, "color");


        android.addContacts("John","11111" );
        android.addContacts("Jane","22222" );
        Assertions.assertEquals(android.getNameByNumber("11111"), "John");
        Assertions.assertEquals(android.getNumberByName("Jane"), "22222");
        Assertions.assertEquals(android.getNameByNumber("null"), null );




    }

}
