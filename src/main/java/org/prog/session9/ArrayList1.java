package org.prog.session9;


import org.prog.session9.Android;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class ArrayList1 {
    public static void main(String[] args) {
        List<String> colors = new ArrayList<String>();
        colors.add(("red"));
        colors.add(("green"));
        colors.add(("blue"));
        colors.add(("yellow"));
        colors.add(("white"));

        List<String> models = new ArrayList<>();
        models.add("andr1");
        models.add("andr2");
        models.add("andr3");
        models.add("andr4");
        models.add("andr5");



        List<Android> andr = new ArrayList<>();
        andr.add(new Android());
        andr.add(new Android());
        andr.add(new Android());
        andr.add(new Android());
        andr.add(new Android());
        andr.add(new Android());
        andr.add(new Android());
        andr.add(new Android());
        andr.add(new Android());
        andr.add(new Android());


            Random random = new Random();
            for (int i = 0; i < 10 ; i++) {
                andr.add(new Android());
                andr.get(i).model = models.get(random.nextInt(models.size()));
                andr.get(i).color = colors.get(random.nextInt(colors.size()));
                if ((andr.get(i).color == null) || (andr.get(i).model == null)) {
                    throw new MyPhoneExeption(colors, models);

                }System.out.println(andr.get(i));
            }}}


//        System.out.println(colors.size());
//        System.out.println(models.size());
//
//        andr.get(0).addColorAndModel(andr,colors, models);
//        andr.get(3).getColorAndModel(andr,colors, models);
//       System.out.println(andr.get(1));


