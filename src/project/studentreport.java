package project;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextPane;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class studentreport extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtid;
	private JTextField txtroll;
	private JTextField txtname;
	private JTextField txtclass;
	private JTextField txtphysics;
	private JTextField txtmaths;
	private JTextField txtchemistry;
	private JTextPane text;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					studentreport frame = new studentreport();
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
	public studentreport() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 545, 395);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Report");
		lblNewLabel.setBounds(51, 21, 84, 28);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("ID");
		lblNewLabel_1.setBounds(27, 71, 63, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Roll no");
		lblNewLabel_2.setBounds(27, 107, 98, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Name");
		lblNewLabel_3.setBounds(27, 144, 48, 14);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Class");
		lblNewLabel_4.setBounds(27, 182, 48, 14);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Marks");
		lblNewLabel_5.setBounds(51, 226, 84, 28);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Physics");
		lblNewLabel_6.setBounds(27, 270, 73, 14);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Maths");
		lblNewLabel_7.setBounds(27, 295, 73, 14);
		contentPane.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("Chemistry");
		lblNewLabel_8.setBounds(27, 320, 73, 14);
		contentPane.add(lblNewLabel_8);
		
		txtid = new JTextField();
		txtid.setBounds(126, 68, 121, 20);
		contentPane.add(txtid);
		txtid.setColumns(10);
		
		txtroll = new JTextField();
		txtroll.setBounds(126, 104, 121, 20);
		contentPane.add(txtroll);
		txtroll.setColumns(10);
		
		txtname = new JTextField();
		txtname.setBounds(126, 141, 121, 20);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		txtclass = new JTextField();
		txtclass.setBounds(126, 179, 121, 20);
		contentPane.add(txtclass);
		txtclass.setColumns(10);
		
		txtphysics = new JTextField();
		txtphysics.setBounds(126, 267, 121, 20);
		contentPane.add(txtphysics);
		txtphysics.setColumns(10);
		
		txtmaths = new JTextField();
		txtmaths.setBounds(126, 292, 121, 20);
		contentPane.add(txtmaths);
		txtmaths.setColumns(10);
		
		txtchemistry = new JTextField();
		txtchemistry.setBounds(126, 317, 121, 20);
		contentPane.add(txtchemistry);
		txtchemistry.setColumns(10);
		
		JButton btnNewButton = new JButton("BACK");
		btnNewButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				welcome ob =  new welcome();
				ob.setVisible(true);
				dispose();
			}
		});
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton.setBounds(214, 27, 88, 22);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Submit");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try
				{
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schoolpro","root","admin@1234");
					PreparedStatement ps = con.prepareStatement("insert into reportcard value(?,?,?,?,?,?,?,?)");
					String p = txtphysics.getText();
					double s1 = Double.parseDouble(p);
					String c = txtchemistry.getText();
					Double s2 = Double.parseDouble(c);
					String m = txtmaths.getText();
					Double s3 = Double.parseDouble(m);
					double total = ((s1+s2+s3)*100)/300;
					
					String grade;
					if(total>=80)
					{
						grade="A";
					}
					else if(total>=70 & total<70)
					{
						grade="B";
					}
					else if(total>=50 & total<60)
					{
						grade="C";
					}
					
					else if(total>=40 & total<50)
					{
						grade="D";
					}
					else
					{
						grade="FAIL";
					}
					String n = txtname.getText();
					String r = txtroll.getText();
					String cla = txtclass.getText();
					String ph = txtphysics.getText();
					String ch = txtchemistry.getText();
					String mt = txtmaths.getText();
					
					ps.setString(1,  txtid.getText());
					ps.setString(2, n);
					ps.setString(3, cla);
					ps.setString(4, ph);
					ps.setString(5, ch);
					ps.setString(6, mt);
					ps.setString(7, r);
					ps.setString(8, grade);
					ps.executeUpdate();
					JOptionPane.showMessageDialog(btnNewButton_1, "Data has been Saved");
					
					text.setText("Report Card\n\n Student Name : "+n +"\n\nClass : "+cla+"\n\n...........................\n\nMarks :\n\nPhysics : "+ph+"\n\nChemistry : "+ch+"\n\nMaths : "+mt+"\n\nGrade : "+grade);
					con.close();
					}
				catch(Exception e1)
				{
					JOptionPane.showMessageDialog(btnNewButton_1, e1);
				}
				
			}
		});
		btnNewButton_1.setBounds(210, 341, 88, 17);
		contentPane.add(btnNewButton_1);
		
		text = new JTextPane();
		text.setBounds(308, 53, 223, 305);
		contentPane.add(text);

	}
}
