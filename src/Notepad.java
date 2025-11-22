import javax.swing.*;
import javax.swing.filechooser.*;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.File;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;


//it import classes but not import sunpackages
public class Notepad extends JFrame implements ActionListener {
    JTextArea area;
    JScrollPane scpane;
    String text="";

    Notepad() {
        // swing is the package in java
        // it has some packages like jswing it creates the frame
        // by default the frame is hidden so you have to setVisisble
        
        setTitle("Notepad");
        ImageIcon notepadIcon = new ImageIcon(getClass().getResource("notes.png"));
        setIconImage(notepadIcon.getImage());
        JMenuBar menubar = new JMenuBar();
        menubar.setOpaque(true);

        // Grey shade (editable)
        menubar.setBackground(new Color(230, 230, 230)); // light grey

        JMenu file = new JMenu("File");
        file.setFont(new Font("AERIAL", Font.PLAIN, 14));
        setJMenuBar(menubar);
        JMenuItem newdoc = new JMenuItem("New");
        newdoc.addActionListener(this);
        newdoc.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
        JMenuItem open = new JMenuItem("Open");
        open.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));
        open.addActionListener(this);
        JMenuItem save = new JMenuItem("Save");
        save.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        save.addActionListener(this);
        JMenuItem print = new JMenuItem("Print");
        print.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.CTRL_DOWN_MASK));
        print.addActionListener(this);
        JMenuItem exit = new JMenuItem("Exit");
        exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, InputEvent.CTRL_DOWN_MASK));
        exit.addActionListener(this);
        file.add(newdoc);
        file.add(open);
        file.add(save);
        file.add(print);
        file.add(exit);
        menubar.add(file);

        JMenu edit = new JMenu("Edit");
        menubar.add(file);
        edit.setFont(new Font("AERIAL", Font.PLAIN, 14));
        setJMenuBar(menubar);
        JMenuItem copy = new JMenuItem("Copy");
        copy.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.CTRL_DOWN_MASK));
         copy.addActionListener(this);
        JMenuItem paste = new JMenuItem("Paste");
        paste.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_V, InputEvent.CTRL_DOWN_MASK));
        paste.addActionListener(this);
        JMenuItem cut = new JMenuItem("Cut");
        cut.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, InputEvent.CTRL_DOWN_MASK));
        cut.addActionListener(this);
        JMenuItem selectAll = new JMenuItem("Select All");
        selectAll.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, InputEvent.CTRL_DOWN_MASK));
        selectAll.addActionListener(this);
        edit.add(copy);
        edit.add(paste);
        edit.add(cut);
        edit.add(selectAll);
        menubar.add(edit);

        JMenu helpmenu = new JMenu("Help");
        menubar.add(helpmenu);
        helpmenu.setFont(new Font("AERIAL", Font.PLAIN, 14));
        setJMenuBar(menubar);
        JMenuItem help = new JMenuItem("About");
        help.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_H, InputEvent.CTRL_DOWN_MASK));
        help.addActionListener(this);
        helpmenu.add(help);
        menubar.add(helpmenu);

        area = new JTextArea();

        Color bg = new Color(245, 248, 255); // your desired color

        area.setBackground(bg); // background color
        area.setOpaque(true); // ensure it paints its background
        area.setForeground(Color.BLACK);
        area.setCaretColor(Color.BLUE);
        area.setFont(new java.awt.Font("Consolas", java.awt.Font.PLAIN, 18));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        // Scroll pane
        JScrollPane pane = new JScrollPane(area);

        // IMPORTANT: this makes the background visible
        pane.getViewport().setBackground(bg);
        pane.setBorder(BorderFactory.createEmptyBorder());
        add(pane);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);// it should be the last line because it reflect changes after creating the
                         // frame

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getActionCommand().equals("New")){
                area.setText("");

        }else if(e.getActionCommand().equals("Open")){
            JFileChooser chooser=new JFileChooser();
            chooser.setAcceptAllFileFilterUsed(false);
            FileNameExtensionFilter restrict=new FileNameExtensionFilter("Only .txt files","txt" );
            chooser.addChoosableFileFilter(restrict);

           int action= chooser.showOpenDialog(this);
           if(action!=JFileChooser.APPROVE_OPTION){
            return;
           }
           File file=chooser.getSelectedFile();
           try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            StringBuilder sb = new StringBuilder();
            String line;
            while((line = reader.readLine()) != null){
                sb.append(line).append(System.lineSeparator());
            }
            area.setText(sb.toString());
           }catch(Exception ex){
            ex.printStackTrace();
           }
        }else if(e.getActionCommand().equals("Save")){
        JFileChooser saveas=new JFileChooser();
        saveas.setApproveButtonText("Save");
         int action= saveas.showOpenDialog(this);
           if(action!=JFileChooser.APPROVE_OPTION){
            return;
           }
           File filename=new File(saveas.getSelectedFile()+ ".txt");
           BufferedWriter outFile=null;
           try{
            outFile=new BufferedWriter(new FileWriter(filename));
            area.write(outFile);
           }catch(Exception ex){
            ex.printStackTrace();
           }
        }else if(e.getActionCommand().equals("Print")){
            try{
             area.print();
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }else if(e.getActionCommand().equals("Exit")){
            System.exit(0);
        }  else if (e.getActionCommand().equals("Copy")) {
            text = area.getSelectedText();
        }else if (e.getActionCommand().equals("Paste")) {
            area.insert(text, area.getCaretPosition());
        }else if (e.getActionCommand().equals("Cut")) {
            text = area.getSelectedText();
            area.replaceRange("", area.getSelectionStart(), area.getSelectionEnd());
        }else if (e.getActionCommand().equals("Select All")) {
            area.selectAll();
        }else if(e.getActionCommand().equals("About")){
          new About().setVisible(true);
        }
    }
    public class MyNotepad extends Notepad {
    // This class can be empty
}


    public static void main(String[] args) throws Exception {

        new Notepad();// anonymous object
        // whenever i create the object the object it calls the constructor
    }

}
