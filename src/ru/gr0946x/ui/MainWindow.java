package ru.gr0946x.ui;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    private static final int MIN_SZ = GroupLayout.PREFERRED_SIZE;
    private static final int MAX_SZ = GroupLayout.DEFAULT_SIZE;

    private JTextField tf;
    private JButton btn;
    private JLabel lbl;

    public MainWindow(){
        setTitle("Первое оконное Java-приложение");
        setMinimumSize(new Dimension(600, 400));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        var gl = new GroupLayout(this.getContentPane());
        setLayout(gl);

        tf = new JTextField();

        btn = new JButton();
        btn.setText("Нажми меня");
        btn.addActionListener((e)->{
            lbl.setText(tf.getText());
        });

        lbl = new JLabel();
        lbl.setText("Метка");

        gl.setVerticalGroup(gl.createSequentialGroup()
                .addGap(8)
                .addComponent(tf, MIN_SZ, MIN_SZ, MIN_SZ)
                .addGap(8)
                .addComponent(btn, MIN_SZ, MIN_SZ, MIN_SZ)
                .addGap(8)
                .addComponent(lbl, MIN_SZ, MIN_SZ, MIN_SZ)
                .addGap(8)
        );

        gl.setHorizontalGroup(gl.createSequentialGroup()
                .addGap(8)
                .addGroup(gl.createParallelGroup()
                        .addComponent(tf, MAX_SZ, MAX_SZ, MAX_SZ)
                        .addComponent(btn, MIN_SZ, MIN_SZ, MIN_SZ)
                        .addComponent(lbl, MAX_SZ, MAX_SZ, MAX_SZ))
                .addGap(8)
        );

//        tf.setLocation(10, 10);
//        tf.setSize(200, 25);
//        add(tf);
//        btn.setLocation(10, 45);
//        btn.setSize(100, 40);
//        add(btn);
//        lbl.setLocation(10, 90);
//        lbl.setSize(200, 25);
//        add(lbl);
    }
}
