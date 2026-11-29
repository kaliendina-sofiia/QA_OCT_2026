package org.prog.session7.object;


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

            List<String> model = new ArrayList<>();
            model.add("andr1");
            model.add("andr2");
            model.add("andr3");
            model.add("andr4");
            model.add("andr5");

            model.set(4, null);

            List<Android> andr = new ArrayList<>();


            Random random = new Random();
            for (int i = 0; i < 10 ; i++) {
                andr.add(new Android());
                andr.get(i).model = model.get(random.nextInt(model.size()));
                andr.get(i).color = colors.get(random.nextInt(colors.size()));
            if ((andr.get(i).color == null) || (andr.get(i).model == null)) {
                throw new MyPhoneExeption(colors, model);
            }

              System.out.println(andr.get(i));
    }

        }

}