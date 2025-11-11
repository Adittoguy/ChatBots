import java.io.*;
import java.net.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class ChatGui implements ActionListener
{
    JFrame fobj;
    JLabel MesLabel, RetLAbel;
    JTextField tobj;
    JButton Sendobj;

    PrintStream pobj;
    BufferedReader bobj1, bobj2;

    public ChatGui(String title, int width, int height, PrintStream po, BufferedReader bo1, BufferedReader bo2)
    {
        pobj = po;
        bobj1 = bo1;
        bobj2 = bo2;

        fobj = new JFrame(title);

        MesLabel = new JLabel("Msg for Server: ");
        MesLabel.setBounds(50, 50, 100, 30);

        tobj = new JTextField();
        tobj.setBounds(150, 50, 150, 30);

        Sendobj = new JButton("SEND");
        Sendobj.setBounds(125, 150, 100, 40);

        RetLAbel = new JLabel("");
        RetLAbel.setBounds(100, 200, 150, 50);

        fobj.add(MesLabel);
        fobj.add(tobj);
        fobj.add(Sendobj);
        fobj.add(RetLAbel);

        Sendobj.addActionListener(this);
        tobj.addActionListener(aeobj -> Sendobj.doClick());

        fobj.setLayout(null);
        fobj.setSize(width,height);

        fobj.setVisible(true);
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        new Thread(new Runnable(){
            public void run()
            {
                try
                {    
                    String ReceivedMsg;
                    while((ReceivedMsg = bobj1.readLine())!=null)
                    {
                        RetLAbel.setText("Server Says: "+ReceivedMsg);
                    }
                }
                catch(IOException ioobj)
                {}
            }
        }).start();
    }

    public void actionPerformed(ActionEvent aeobj)
    {
        String msg = tobj.getText();
        pobj.println(msg);
        tobj.setText("");
    }
}

class ChatClientGui
{
    public static void main(String A[]) throws Exception
    {



        Socket sobj = new Socket("localhost", 5100);
        System.out.println("Client connected to server successfully");

        PrintStream pobj = new PrintStream(sobj.getOutputStream());
        BufferedReader bobj1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));
        BufferedReader bobj2 = new BufferedReader(new InputStreamReader(System.in));

        ChatGui cgobj = new ChatGui("Client", 400, 300, pobj, bobj1, bobj2);

        // String str1 = null, str2 = null;
        // System.out.println("Enter msg for server: ");
    
    
        // while(!(str1 = bobj2.readLine()).equals("End"))
        // {
        //     pobj.println(str1);
        //     str2 = bobj1.readLine();
        //     System.out.println("Server says: "+str2);
        //     System.out.println("Enter msg for server: ");
        // }
    }
}