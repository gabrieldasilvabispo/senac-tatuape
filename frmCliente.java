package view;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.formdev.flatlaf.FlatLightLaf;

import controller.ClienteController;
import model.Cliente;
import utils.Validador;
import javax.swing.ImageIcon;
import java.awt.Toolkit;

public class frmCliente extends JDialog {

	private static final long serialVersionUID = 1L;

	ClienteController controllerCliente = new ClienteController();
	Cliente cliente = new Cliente();

	private JButton btnAdicionar;
	private JButton btnBuscarCliente;
	private JButton btnDeletarCliente;
	private JButton btnLimparCliente;
	private JButton btnEditarCliente;
	private JTextField textId;
	private JTextField textFone;
	private JTextField textCliente;
	private JTextField textEmail;

	public static void main(String[] args) {
		FlatLightLaf.setup();
		try {
			frmCliente dialog = new frmCliente();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public frmCliente() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(frmCliente.class.getResource("/img/clientes.png")));
		setModal(true);
		setResizable(false);
		setTitle("Clientes");
		setBounds(100, 100, 506, 349);
		getContentPane().setLayout(null);
		setLocationRelativeTo(null);

		JLabel lblId = new JLabel("Id");
		lblId.setFont(new Font("Arial", Font.PLAIN, 13));
		lblId.setBounds(10, 21, 50, 27);
		getContentPane().add(lblId);

		textId = new JTextField();
		textId.setEnabled(false);
		textId.setBounds(70, 24, 120, 20);
		getContentPane().add(textId);
		textId.setColumns(10);

		JLabel lblCliente = new JLabel("Cliente");
		lblCliente.setFont(new Font("Arial", Font.PLAIN, 13));
		lblCliente.setBounds(10, 55, 50, 27);
		getContentPane().add(lblCliente);

		textCliente = new JTextField();
		textCliente.setColumns(10);
		textCliente.setBounds(70, 59, 220, 27);
		textCliente.setDocument(new Validador(50));
		getContentPane().add(textCliente);

		JLabel lblEmail = new JLabel("Email");
		lblEmail.setFont(new Font("Arial", Font.PLAIN, 13));
		lblEmail.setBounds(10, 90, 50, 27);
		getContentPane().add(lblEmail);

		textEmail = new JTextField();
		textEmail.setColumns(10);
		textEmail.setBounds(70, 93, 220, 24);
		textEmail.setDocument(new Validador(50));
		getContentPane().add(textEmail);

		JLabel lblFone = new JLabel("Fone");
		lblFone.setFont(new Font("Arial", Font.PLAIN, 13));
		lblFone.setBounds(10, 128, 50, 27);
		getContentPane().add(lblFone);

		textFone = new JTextField();
		textFone.setColumns(10);
		textFone.setBounds(70, 131, 220, 24);
		textFone.setDocument(new Validador(20));
		getContentPane().add(textFone);

		btnAdicionar = new JButton("");
		btnAdicionar.setIcon(new ImageIcon(frmCliente.class.getResource("/img/clienteadicionar.png")));
		btnAdicionar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (textCliente.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Preencha o nome do cliente");
					textCliente.requestFocus();
				} else {
					cliente.setNome(textCliente.getText());
					cliente.setFone(textFone.getText());
					cliente.setEmail(textEmail.getText());

					boolean sucesso = controllerCliente.adicionar(cliente);
					if (sucesso) {
						JOptionPane.showMessageDialog(null, "Cliente adicionado com sucesso");
						limparClientes();
					} else {
						JOptionPane.showMessageDialog(null, "Não foi possível adicionar o cliente");
					}
				}
			}
		});
		btnAdicionar.setBounds(0, 235, 95, 75);
		getContentPane().add(btnAdicionar);

		btnBuscarCliente = new JButton("");
		btnBuscarCliente.setIcon(new ImageIcon(frmCliente.class.getResource("/img/buscar.png")));
		btnBuscarCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (textCliente.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Informe o nome do cliente");
					textCliente.requestFocus();
				} else {
					Cliente clienteEncontrado = controllerCliente.buscarCliente(textCliente.getText());

					if (clienteEncontrado != null) {
						cliente = clienteEncontrado;
						textId.setText(String.valueOf(clienteEncontrado.getIdCliente()));
						textCliente.setText(clienteEncontrado.getNome());
						textFone.setText(clienteEncontrado.getFone() != null ? clienteEncontrado.getFone() : "");
						textEmail.setText(clienteEncontrado.getEmail() != null ? clienteEncontrado.getEmail() : "");
						btnAdicionar.setEnabled(false);
					} else {
						JOptionPane.showMessageDialog(null, "Cliente não cadastrado");
						limparClientes();
					}
				}
			}
		});
		btnBuscarCliente.setBounds(109, 237, 89, 73);
		getContentPane().add(btnBuscarCliente);

		btnDeletarCliente = new JButton("");
		btnDeletarCliente.setIcon(new ImageIcon(frmCliente.class.getResource("/img/excluir2.png")));
		btnDeletarCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (textId.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Busque o cliente antes de excluir");
					textCliente.requestFocus();
				} else {
					int idCliente = Integer.parseInt(textId.getText());
					int conf = JOptionPane.showConfirmDialog(
							null,
							"Deseja realmente excluir este cliente?",
							"Atenção!",
							JOptionPane.YES_NO_OPTION
					);

					if (conf == JOptionPane.YES_OPTION) {
						controllerCliente.delete(idCliente);
						limparClientes();
						JOptionPane.showMessageDialog(null, "Cliente excluído com sucesso");
					}
				}
			}
		});
		btnDeletarCliente.setBounds(208, 237, 89, 73);
		getContentPane().add(btnDeletarCliente);

		btnEditarCliente = new JButton("");
		btnEditarCliente.setIcon(new ImageIcon(frmCliente.class.getResource("/img/updatecliente.png")));
		btnEditarCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (textId.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Busque o cliente antes de editar");
					textCliente.requestFocus();
				} else if (textCliente.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Preencha o nome do cliente");
					textCliente.requestFocus();
				} else {
					cliente.setIdCliente(Integer.parseInt(textId.getText()));
					cliente.setNome(textCliente.getText());
					cliente.setFone(textFone.getText());
					cliente.setEmail(textEmail.getText());

					controllerCliente.editarCliente(cliente);
					JOptionPane.showMessageDialog(null, "Dados do cliente alterados");
					limparClientes();
				}
			}
		});
		btnEditarCliente.setBounds(307, 235, 89, 75);
		getContentPane().add(btnEditarCliente);

		btnLimparCliente = new JButton("");
		btnLimparCliente.setIcon(new ImageIcon(frmCliente.class.getResource("/img/limpar2.png")));
		btnLimparCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limparClientes();
			}
		});
		btnLimparCliente.setBounds(401, 235, 89, 75);
		getContentPane().add(btnLimparCliente);
	}

	void limparClientes() {
		textId.setText(null);
		textCliente.setText(null);
		textEmail.setText(null);
		textFone.setText(null);
		textCliente.requestFocus();
		btnAdicionar.setEnabled(true);
	}
}