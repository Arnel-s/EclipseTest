package gui;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import arreglo.ArregloEstudiante;
import clase.Estudiante;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class V1 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnNewButton;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNombre;
	private JLabel lblNewLabel_3;
	private JButton btnNewButton_1;
	private JButton btnNewButton_2;
	private JButton btnNewButton_3;
	private JButton btnNewButton_4;
	private JButton btnNewButton_5;
	private JTextField txtN1;
	private JTextField txtNom;
	private JTextField txtN2;
	private JTextField txtCod;
	private JTextArea txtS;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					V1 frame = new V1();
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
	public V1() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnNewButton = new JButton("New button");
		btnNewButton.setBounds(61, 105, 85, 0);
		contentPane.add(btnNewButton);
		
		lblNewLabel = new JLabel("Codigo");
		lblNewLabel.setBounds(23, 25, 45, 13);
		contentPane.add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Nota 1");
		lblNewLabel_1.setBounds(23, 61, 45, 13);
		contentPane.add(lblNewLabel_1);
		
		lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(231, 25, 45, 13);
		contentPane.add(lblNombre);
		
		lblNewLabel_3 = new JLabel("Nota 1");
		lblNewLabel_3.setBounds(231, 61, 45, 13);
		contentPane.add(lblNewLabel_3);
		
		btnNewButton_1 = new JButton("Listar");
		btnNewButton_1.setBounds(10, 111, 85, 21);
		contentPane.add(btnNewButton_1);
		
		btnNewButton_2 = new JButton("Adicionar");
		btnNewButton_2.addActionListener(this);
		btnNewButton_2.setBounds(92, 111, 85, 21);
		contentPane.add(btnNewButton_2);
		
		btnNewButton_3 = new JButton("New button");
		btnNewButton_3.setBounds(180, 111, 85, 21);
		contentPane.add(btnNewButton_3);
		
		btnNewButton_4 = new JButton("New button");
		btnNewButton_4.setBounds(265, 111, 85, 21);
		contentPane.add(btnNewButton_4);
		
		btnNewButton_5 = new JButton("Eliminar");
		btnNewButton_5.setBounds(341, 111, 85, 21);
		contentPane.add(btnNewButton_5);
		
		txtN1 = new JTextField();
		txtN1.setBounds(61, 58, 96, 19);
		contentPane.add(txtN1);
		txtN1.setColumns(10);
		
		txtNom = new JTextField();
		txtNom.setColumns(10);
		txtNom.setBounds(286, 22, 96, 19);
		contentPane.add(txtNom);
		
		txtN2 = new JTextField();
		txtN2.setColumns(10);
		txtN2.setBounds(286, 58, 96, 19);
		contentPane.add(txtN2);
		
		txtCod = new JTextField();
		txtCod.setColumns(10);
		txtCod.setBounds(61, 22, 96, 19);
		contentPane.add(txtCod);
		
		txtS = new JTextArea();
		txtS.setBounds(20, 142, 406, 111);
		contentPane.add(txtS);

	}
	public void actionPerformed(final ActionEvent e) {
		if (e.getSource() == btnNewButton_2) {
			do_btnNewButton_2_actionPerformed(e);
		}
	}
	ArregloEstudiante ae = new  ArregloEstudiante();
	
	protected void do_btnNewButton_2_actionPerformed(final ActionEvent e) {
		Estudiante es = ae.Buscar(LeerCodigo());
		if(es != null) {

			txtS.append("Código\tNombre\tNota 1\tNota 2\tPromedio");
			txtS.append("\n"+ es.getCod() + "\t" + es.getNom()+ "\t" + es.getN1()+ "\t" + es.getN2()+ "\t" + es.Promedio());
		}
		else JOptionPane.showMessageDialog(this, "Este codigo no existe");
	}
	
	int LeerCodigo() {
		return Integer.parseInt(txtCod.getText());
	}
	String LeerNombre() {
		return txtNom.getText();
	}
	double LeerN1() {
		return Double.parseDouble(txtN1.getText());
	}
	double LeerN2() {
		return Double.parseDouble(txtN2.getText());
	}
	
	void Listado() {
		txtS.append("Codigo\tNombre\tNota 1\tNota 2\tPromedio");
		for (int i  = 0 ; i< ae.Tamaño(); i++) {
			txtS.append("\n"+ae.Obtener(i).getCod()+"\t"+ ae.Obtener(i).getNom()+"\t"+ 
		ae.Obtener(i).getN1()+"\t"+ ae.Obtener(i).getN2()+"\t"+ ae.Obtener(i).Promedio());
		}
	}
}

