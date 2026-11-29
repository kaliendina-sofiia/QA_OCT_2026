package org.prog.session7.object;

import java.util.List;

public class MyPhoneExeption extends RuntimeException {
    public MyPhoneExeption(List <String> model, List<String> colors ) {
        super("MyPhoneExeption");

//        if( ( colors==null) || (model == null)){
//            throw new MyPhoneExeption( model, colors );



    }
}
