package model;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Calculadora extends JFrame {

    double num;
    String operacion;

    public JTextField tnum=new JTextField(8);
    public JButton suma=new JButton("+");
    public JButton resta=new JButton("-");
    public JButton div=new JButton("/");
    public JButton mult=new JButton("*");
    public JButton igual=new JButton("=");
    public JButton reset=new JButton("AC");
    public JButton borrar=new JButton("DEL");
    public JButton porcentaje=new JButton("%");
    public JButton uno=new JButton("1");
    public JButton dos=new JButton("2");
    public JButton tres=new JButton("3");
    public JButton cuatro=new JButton("4");
    public JButton cinco=new JButton("5");
    public JButton seis=new JButton("6");
    public JButton siete=new JButton("7");
    public JButton ocho=new JButton("8");
    public JButton nueve=new JButton("9");
    public JButton cero=new JButton("0");
    public JButton punto=new JButton(".");
    public JButton note2=new JButton("<< Los botones ( DEL , % , . ) no tienen funcion actualmente >>");
    public JButton note1 =new JButton("");

    public static void main(String[] args){
        Calculadora c=new Calculadora();
        c.setVisible(true);
    }
    public Calculadora(){
        super("Calculadora sensilla");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650,500);

        JPanel panel1=new JPanel();
        panel1.setLayout(new GridLayout(1,1,8,8));
        panel1.setPreferredSize(new Dimension(0,110));
        panel1.add(tnum);

        JPanel panel2=new JPanel();
        panel2.setLayout(new GridLayout(4,4,8,8));
        panel2.setPreferredSize(new Dimension(0,77));
        panel2.add(reset);
        panel2.add(borrar);
        panel2.add(porcentaje);
        panel2.add(div);
        panel2.add(siete);
        panel2.add(ocho);
        panel2.add(nueve);
        panel2.add(mult);
        panel2.add(cuatro);
        panel2.add(cinco);
        panel2.add(seis);
        panel2.add(resta);
        panel2.add(uno);
        panel2.add(dos);
        panel2.add(tres);
        panel2.add(suma);

        JPanel panel3=new JPanel();
        panel3.setLayout(new GridLayout(1,3,8,8));
        panel3.setPreferredSize(new Dimension(0,77));
        panel3.add(cero);
        panel3.add(punto);
        panel3.add(igual);

        JPanel panel4=new JPanel();
        panel4.setLayout(new GridLayout(2,1));
        panel4.setPreferredSize(new Dimension(0,40));
        panel4.add(note1);
        panel4.add(note2);

        JPanel panel5=new JPanel();
        panel5.setLayout(new GridLayout(2,1,8,8));
        panel5.add(panel3, BorderLayout.CENTER);
        panel5.add(panel4, BorderLayout.EAST);

        Container cont=getContentPane();
        cont.setLayout(new BorderLayout(8,8));
        cont.add(panel1, BorderLayout.NORTH);
        cont.add(panel2, BorderLayout.CENTER);
        cont.add(panel5, BorderLayout.SOUTH);

        cero.addActionListener(new act_cero());
        uno.addActionListener(new act_uno());
        dos.addActionListener(new act_dos());
        tres.addActionListener(new act_tres());
        cuatro.addActionListener(new act_cuatro());
        cinco.addActionListener(new act_cinco());
        seis.addActionListener(new act_seis());
        siete.addActionListener(new act_siete());
        ocho.addActionListener(new act_ocho());
        nueve.addActionListener(new act_nueve());

        reset.addActionListener(new act_reset());
        //borrar.addActionListener(new act_borrar());
        div.addActionListener(new act_div());
        mult.addActionListener(new act_mult());
        resta.addActionListener(new act_resta());
        suma.addActionListener(new act_suma());
        //porcentaje.addActionListener(new act_porcentaje());
        //punto.addActionListener(new act_punto());
        igual.addActionListener(new act_igual());

        tnum.setEditable(false);
        borrar.setEnabled(false);
        porcentaje.setEnabled(false);
        punto.setEnabled(false);
        note2.setEnabled(false);
        note1.setEnabled(false);
    }

    public class act_cero implements ActionListener{
        public void actionPerformed(ActionEvent e){
            tnum.setText(tnum.getText()+"0");
        }
    }
    public class act_uno implements ActionListener{
        public void actionPerformed(ActionEvent e){
            tnum.setText(tnum.getText()+"1");
        }
    }public class act_dos implements ActionListener{
        public void actionPerformed(ActionEvent e){
            tnum.setText(tnum.getText()+"2");
        }
    }
    public class act_tres implements ActionListener{
        public void actionPerformed(ActionEvent e){
            tnum.setText(tnum.getText()+"3");
        }
    }
    public class act_cuatro implements ActionListener{
        public void actionPerformed(ActionEvent e){
            tnum.setText(tnum.getText()+"4");
        }
    }
    public class act_cinco implements ActionListener{
        public void actionPerformed(ActionEvent e){
            tnum.setText(tnum.getText()+"5");
        }
    }
    public class act_seis implements ActionListener{
        public void actionPerformed(ActionEvent e){
            tnum.setText(tnum.getText()+"6");
        }
    }
    public class act_siete implements ActionListener{
        public void actionPerformed(ActionEvent e){
            tnum.setText(tnum.getText()+"7");
        }
    }
    public class act_ocho implements ActionListener{
        public void actionPerformed(ActionEvent e){
            tnum.setText(tnum.getText()+"8");
        }
    }
    public class act_nueve implements ActionListener{
        public void actionPerformed(ActionEvent e){
            tnum.setText(tnum.getText()+"9");
        }
    }

    public class act_reset implements ActionListener{
        public void actionPerformed(ActionEvent e){
            tnum.setText("");
            num=0;
            operacion="";
            note1.setText("");
        }
    }

    public class act_suma implements ActionListener{
        public void actionPerformed(ActionEvent e){
            num=Double.parseDouble(tnum.getText());
            operacion="+";
            tnum.setText("");
        }
    }
    public class act_resta implements ActionListener{
        public void actionPerformed(ActionEvent e){
            num=Double.parseDouble(tnum.getText());
            operacion="-";
            tnum.setText("");
        }
    }
    public class act_div implements ActionListener{
        public void actionPerformed(ActionEvent e){
            num=Double.parseDouble(tnum.getText());
            operacion="/";
            tnum.setText("");
        }
    }
    public class act_mult implements ActionListener{
        public void actionPerformed(ActionEvent e){
            num=Double.parseDouble(tnum.getText());
            operacion="*";
            tnum.setText("");
        }
    }

    public class act_igual implements ActionListener{
        public void actionPerformed(ActionEvent e){
            double num2=Double.parseDouble(tnum.getText());
            if (operacion.equals("+")) {
                tnum.setText(String.valueOf(num+num2));
                note1.setText(String.valueOf("El resultado de sumar "+num+" y "+num2+" es "+(num+num2)));

                if (num+num2==6174 || num+num2==495){
                    note1.setText(String.valueOf("Ese numero... me suena a un tal Kaprekar ¿lo conoces?"));
                }else if (num+num2==1729){
                    note1.setText(String.valueOf("¿Alguien llamo a un taxi?"));
                }else if (num+num2==42){
                    note1.setText(String.valueOf("Un tal Douglas diria que ese numero tiene respuestas"));
                }

            }else if (operacion.equals("-")){
                tnum.setText(String.valueOf(num-num2));
                note1.setText(String.valueOf("El resultado de restar "+num+" y "+num2+" es "+(num-num2)));

                if (num-num2==6174 || num-num2==495) {
                    note1.setText(String.valueOf("Ese numero... me suena a un tal Kaprekar ¿lo conoces?"));
                }else if (num-num2==1729){
                    note1.setText(String.valueOf("¿Alguien llamo a un taxi?"));
                }else if (num-num2==42){
                    note1.setText(String.valueOf("Un tal Douglas diria que ese numero tiene respuestas"));
                }

            }else if (operacion.equals("/")){
                if (num2==0 || num==0){
                    tnum.setText("No se puede dividir entre 0");
                    num=0;
                    note1.setText(String.valueOf("El numero 0 no es muy amigo de las divisiones... ¿sabias?"));
                }else {
                    tnum.setText(String.valueOf(num / num2));
                    note1.setText(String.valueOf("El resultado de dividir "+num+" y "+num2+" es "+(num/num2)));

                    if (num/num2==6174 || num/num2==495){
                        note1.setText(String.valueOf("Ese numero... me suena a un tal Kaprekar ¿lo conoces?"));
                    }else if (num/num2==1729){
                        note1.setText(String.valueOf("¿Alguien llamo a un taxi?"));
                    }else if (num/num2==42){
                        note1.setText(String.valueOf("Un tal Douglas diria que ese numero tiene respuestas"));
                    }

                }
            }else if (operacion.equals("*")){
                tnum.setText(String.valueOf(num*num2));
                note1.setText(String.valueOf("El resultado multiplicar "+num+" y "+num2+" es "+(num*num2)));

                if (num*num2==6174 || num*num2==495){
                    note1.setText(String.valueOf("Ese numero... me suena a un tal Kaprekar ¿lo conoces?"));
                }else if (num*num2==1729){
                    note1.setText(String.valueOf("¿Alguien llamo a un taxi?"));
                }else if (num*num2==42){
                    note1.setText(String.valueOf("Un tal Douglas diria que ese numero tiene respuestas"));
                }

            }
        }
    }
}
