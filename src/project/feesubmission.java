package project;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class feesubmission extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtmonthly;
	private JTextField txtlibrary;
	private JTextField txtsport;
	private JTextField txtannual;
	private JTextField txtmonthn;
	private JTextField txtstudent;
	private JTextField txtid;
	private JTextPane textPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					feesubmission frame = new feesubmission();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public feesubmission() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 546, 397);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("FEE COUNTER");
		lblNewLabel.setBounds(39, 11, 151, 22);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("ID");
		lblNewLabel_1.setBounds(39, 80, 85, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Student Name");
		lblNewLabel_2.setBounds(39, 110, 112, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Month Name");
		lblNewLabel_3.setBounds(39, 146, 119, 14);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Annual Fee");
		lblNewLabel_4.setBounds(39, 180, 112, 14);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Sport Fee");
		lblNewLabel_5.setBounds(39, 215, 112, 14);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Library Fee");
		lblNewLabel_6.setBounds(39, 250, 124, 14);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Monthly Fee");
		lblNewLabel_7.setBounds(39, 288, 124, 14);
		contentPane.add(lblNewLabel_7);
		
		txtmonthly = new JTextField();
		txtmonthly.setBounds(173, 285, 112, 20);
		contentPane.add(txtmonthly);
		txtmonthly.setColumns(10);
		
		txtlibrary = new JTextField();
		txtlibrary.setBounds(173, 247, 112, 20);
		contentPane.add(txtlibrary);
		txtlibrary.setColumns(10);
		
		txtsport = new JTextField();
		txtsport.setBounds(173, 212, 112, 20);
		contentPane.add(txtsport);
		txtsport.setColumns(10);
		
		txtannual = new JTextField();
		txtannual.setBounds(173, 177, 112, 20);
		contentPane.add(txtannual);
		txtannual.setColumns(10);
		
		txtmonthn = new JTextField();
		txtmonthn.setBounds(173, 143, 112, 20);
		contentPane.add(txtmonthn);
		txtmonthn.setColumns(10);
		
		txtstudent = new JTextField();
		txtstudent.setBounds(173, 110, 112, 20);
		contentPane.add(txtstudent);
		txtstudent.setColumns(10);
		
		txtid = new JTextField();
		txtid.setBounds(173, 77, 112, 20);
		contentPane.add(txtid);
		txtid.setColumns(10);
		
		
		
		JButton btnNewButton = new JButton("PAY");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String ann = txtannual.getText();
				String mon = txtmonthly.getText();
				String lib = txtannual.getText();
				String spo = txtannual.getText();
				String mn = txtannual.getText();
				
				double a = Double.parseDouble(ann);
				double m = Double.parseDouble(mon);
				double l = Double.parseDouble(lib);
				double s = Double.parseDouble(spo);
				
				double totalFee = 18000;
				
				double total = s+a+l+m;
				double rem = totalFee-total;
				
				String status;
				if(rem <=0)
				{
					status = "Paid";
					rem=0;
				}
				else
				{
					status ="Unpaid";
				}
				
				textPane.setText("\t School Management System \n ************************************ "
						  +"\n Total Fee to be paid :18000\n ************************************ \n Paid Fee\n\n\n "
						  +"Sport Fee" + spo + "\n Annual Fee : " + ann + " \n Monthly FEE : " + "\n Librayr FEE : "+lib
						  +"\nTotal FEE paid :" + total + "\n Remaining :" +rem);
				try
				{
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schoolpro","root","admin@1234");
					PreparedStatement ps = con.prepareStatement("insert into feesubmit values(?,?,?,?,?,?,?,?)");
					ps.setString(1, txtid.getText());
					ps.setString(2, txtstudent.getText());
					ps.setString(3, mn);
					ps.setDouble(4,a);
					ps.setDouble(5,m);
					ps.setDouble(6,s);
					ps.setDouble(7,l);
					ps.setString(8, status);
					ps.executeUpdate();
					JOptionPane.showMessageDialog(null, "Data has been Successfully...");
				}
				catch(Exception e1)
				{
					JOptionPane.showMessageDialog(btnNewButton,e1);
				}
			}
		});
		btnNewButton.setBounds(197, 327, 88, 22);
		contentPane.add(btnNewButton);
		
		textPane = new JTextPane();
		textPane.setBounds(307, 74, 225, 275);
		contentPane.add(textPane);
		
		JButton btnNewButton_1 = new JButton("BACK");
		btnNewButton_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				welcome obj = new welcome();
				obj.setVisible(true);
				dispose();
			}
		});
		btnNewButton_1.setBounds(368, 41, 88, 22);
		contentPane.add(btnNewButton_1);

	}
}
