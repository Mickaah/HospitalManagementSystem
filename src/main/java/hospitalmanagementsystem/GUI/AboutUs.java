/*
 * Description: A system for managing patient records, doctor appointments, and treatment history in hospitals.
Key Features:
Add, update, delete, and search for patients and doctors.
Schedule and manage appointments.
Generate reports on patient visits and treatments.
Class Structure:
Patient: Properties include id, name, age, medicalHistory, and appointments.
Doctor: Properties include id, name, specialty, and patients.
Appointment: Properties include appointmentId, patientId, doctorId, and date.
Data Structures/Algorithms:
Use a binary search tree for organizing patients by ID.
Implement priority queues for managing appointment scheduling based on urgency.
Use hashing for quick patient verification.

reference list:
DoA = Date of Appointment
 */

package hospitalmanagementsystem.GUI;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
/**
 *
 * @author Mikeyks
 */
public class AboutUs extends JFrame implements ActionListener{
    private JLabel Title, hoslogo, nm1, nm2, nm3, nm4, nm5; //logo name added
   private JButton btnBack;
   private JPanel backgroundPanel;
   private ImageIcon image;
    
    public AboutUs () {
        setTitle("De Senta Ambroccio Hospital App");
        setSize(600, 600);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        backgroundPanel = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        Color startColor = new Color(153, 197, 144); 
        Color endColor = new Color(218, 238, 214);  

        // Top-to-bottom gradient; use getWidth(), 0f for left-to-right
        GradientPaint gradient = new GradientPaint(
            0f, 0f, startColor,
            0f, getHeight(), endColor
        );

        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, getWidth(), getHeight());
        g2d.dispose();
        }
    };  
        
        backgroundPanel.setLayout(null);
        backgroundPanel.setBackground(new Color(153, 197, 144));
        setContentPane(backgroundPanel);
        
        //image adjustments 
        image = new ImageIcon("src/main/java/hospitalmanagementsystem/GUI/Logo.png");
        Image scaledImage = image.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        hoslogo = new JLabel(new ImageIcon(scaledImage));
        hoslogo.setBounds(240, 10, 120, 120); 
        backgroundPanel.add(hoslogo);
        setVisible(true);
        this.setLocationRelativeTo(null);

        
        //image icon for taskbar design
        setIconImage(scaledImage);
        
        
        Title = new JLabel("About Us");
        Title.setBounds(255, 105, 400, 100);
        Title.setFont(new Font("Western", Font.BOLD, 20));
        add(Title);
        
        nm1 = new JLabel("Micaela Angela M. Magpili - Lead Developer");
        nm1.setBounds(50, 150, 500, 100);
        nm1.setFont(new Font("Western", Font.BOLD, 20));
        add(nm1);
        
        nm2 = new JLabel("Paul Martin Guce - Developer");
        nm2.setBounds(50, 200, 500, 100);
        nm2.setFont(new Font("Western", Font.BOLD, 20));
        add(nm2);
        
        nm3 = new JLabel("Kyle Angelo Almazan - Developer");
        nm3.setBounds(50, 250, 500, 100);
        nm3.setFont(new Font("Western", Font.BOLD, 20));
        add(nm3);
        
        nm4 = new JLabel("GJ Tambis - Developer");
        nm4.setBounds(50, 300, 500, 100);
        nm4.setFont(new Font("Western", Font.BOLD, 20));
        add(nm4);
        
        nm5 = new JLabel("Louise Philip Tumampo - Lead Developer");
        nm5.setBounds(50, 350, 500, 100);
        nm5.setFont(new Font("Western", Font.BOLD, 20));
        add(nm5);
        
        btnBack = new JButton("Back");
        btnBack.setBounds (400, 500, 150, 30);
        btnBack.setFont(new Font("Western", Font.BOLD, 20));
        add(btnBack);
        
        btnBack.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBack) {
            hospitalmanagementsystem.GUI.HospitalSysApp menu = new hospitalmanagementsystem.GUI.HospitalSysApp();
            menu.setVisible(true);
            this.setVisible(false);
        }
    }
}