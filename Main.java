package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import com.formdev.flatlaf.FlatLightLaf;

import controller.ClienteController;
import controller.ProdutoController;
import database.Database;
import model.Cliente;

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblData;
	
	
	Database db = new Database();
	
	ProdutoController controllerProduto = new ProdutoController();
	
	ClienteController controllerCliente = new ClienteController();
	Cliente cliente = new Cliente();
	
	private JButton btnSobre;
	private JLabel lblDashQuantidade;
	private JLabel lblDashRepor;
	private JLabel lblDashZerado;
	private JButton btnSair;
	private JButton btnClientes;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		// Uso da biblioteca faltaf (swing moderno)
		FlatLightLaf.setup();
		
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main frame = new Main();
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
	public Main() {
		setTitle("Gb-pdv");
		setResizable(false);
		setIconImage(Toolkit.getDefaultToolkit().getImage(Main.class.getResource("/img/Gbpdv.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 801, 597);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblDataBase = new JLabel("");
		lblDataBase.setIcon(new ImageIcon(Main.class.getResource("/img/banco.png")));
		lblDataBase.setBounds(10, 508, 25, 39);
		contentPane.add(lblDataBase);
		
		JLabel lblMysql = new JLabel("");
		lblMysql.setBounds(29, 508, 162, 39);
		contentPane.add(lblMysql);
		
		JLabel lblStatus = new JLabel("•");
		lblStatus.setHorizontalAlignment(SwingConstants.CENTER);
		lblStatus.setForeground(Color.RED);
		lblStatus.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblStatus.setBounds(124, 508, 31, 39);
		contentPane.add(lblStatus);
		
		JLabel lblCalendario = new JLabel("");
		lblCalendario.setIcon(new ImageIcon(Main.class.getResource("/img/calendari.png")));
		lblCalendario.setBounds(631, -20, 39, 66);
		contentPane.add(lblCalendario);
		
		lblData = new JLabel("");
        lblData.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblData.setBounds(665, 0, 120, 18);
        contentPane.add(lblData);
        
        JPanel panelLateral = new JPanel();
        panelLateral.setBackground(new Color(102, 51, 153));
        panelLateral.setBounds(0, 0, 191, 518);
        contentPane.add(panelLateral);
        panelLateral.setLayout(null);
        
        JLabel lblLogo = new JLabel("");
        lblLogo.setBackground(new Color(51, 51, 153));
        lblLogo.setIcon(new ImageIcon(Main.class.getResource("/img/Gbpdv.png")));
        lblLogo.setBounds(0, 0, 64, 65);
        panelLateral.add(lblLogo);
        
        JLabel lblNewLabel = new JLabel("GB-PDV");
        lblNewLabel.setBackground(new Color(255, 255, 204));
        lblNewLabel.setFont(new Font("Arial", Font.BOLD, 25));
        lblNewLabel.setBounds(74, 11, 111, 54);
        panelLateral.add(lblNewLabel);
        
        JButton btnFornecedores = new JButton("Fornecedores");
        btnFornecedores.setIconTextGap(12);
        btnFornecedores.addActionListener(new ActionListener() {
        	
        	public void actionPerformed(ActionEvent e) {
        		frmFonecedor fornecedor = new frmFonecedor();
        		fornecedor.setVisible(true);
        	}
        });
        btnFornecedores.setToolTipText("Fornecedor");
        btnFornecedores.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnFornecedores.setBorderPainted(false);
        btnFornecedores.setForeground(new Color(0, 0, 0));
        btnFornecedores.setBackground(new Color(153, 0, 255));
        btnFornecedores.setFont(new Font("Arial", Font.PLAIN, 16));
        btnFornecedores.setIcon(new ImageIcon(Main.class.getResource("/img/fornecedor.png")));
        btnFornecedores.setBounds(0, 88, 196, 41);
        panelLateral.add(btnFornecedores);
        
        JLabel lblSistema = new JLabel("Sistema de PDV");
        lblSistema.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblSistema.setBounds(74, 48, 122, 41);
        panelLateral.add(lblSistema);
        
        //Evento botão sobre
        btnSobre = new JButton("Sobre");
        btnSobre.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSobre.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		//Abrir a tela sobre
        		Sobre sobre = new Sobre();
        		sobre.setVisible(true);
        		
        	}
        });
        btnSobre.setBackground(new Color(153, 102, 204));
        btnSobre.setBorderPainted(false);
        btnSobre.setFont(new Font("Arial", Font.BOLD, 14));
        btnSobre.setIcon(new ImageIcon(Main.class.getResource("/img/icone.png")));
        btnSobre.setBounds(0, 477, 196, 41);
        panelLateral.add(btnSobre);
        
        JLabel lblNewLabel_1 = new JLabel("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        lblNewLabel_1.setBounds(-14, 451, 210, 41);
        panelLateral.add(lblNewLabel_1);
        lblNewLabel_1.setForeground(new Color(102, 102, 255));
        
        //Botão produtos
        JButton btnProdutos = new JButton("Produtos");
        //Evento do botão produto
        btnProdutos.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frmProduto produto = new frmProduto();
        		produto.setVisible(true);
        	}
        });
        btnProdutos.setIconTextGap(12);
        btnProdutos.setToolTipText("Produtos");
        btnProdutos.setIcon(new ImageIcon(Main.class.getResource("/img/produtos-removebg-preview.png")));
        btnProdutos.setForeground(Color.BLACK);
        btnProdutos.setFont(new Font("Arial", Font.PLAIN, 16));
        btnProdutos.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnProdutos.setBorderPainted(false);
        btnProdutos.setBackground(new Color(153, 0, 255));
        btnProdutos.setBounds(-14, 152, 210, 41);
        panelLateral.add(btnProdutos);
        
      
        btnSair = new JButton("Sair");
        //Evento do Botão sair
        btnSair.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		int resposta = JOptionPane.showConfirmDialog(null, "Deseja realmente sair do sistema", 
        				"Confirmar saída", JOptionPane.YES_NO_OPTION);
        		
        		
        		System.out.print(resposta);
        		if(resposta == 0) {
        			System.exit(0);
        		}
        		
        		
        	}
        });
        //fim do evento - botão sair
        btnSair.setToolTipText("");
        btnSair.setIconTextGap(12);
        btnSair.setIcon(new ImageIcon(Main.class.getResource("/img/sair.png")));
        btnSair.setForeground(Color.BLACK);
        btnSair.setFont(new Font("Arial", Font.PLAIN, 16));
        btnSair.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSair.setBorderPainted(false);
        btnSair.setBackground(new Color(153, 0, 255));
        btnSair.setBounds(0, 425, 191, 41);
        panelLateral.add(btnSair);
        
        btnClientes = new JButton("Clientes");
        btnClientes.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frmCliente clientes = new frmCliente();
        		clientes.setVisible(true);
        	}
        });
        btnClientes.setToolTipText("Clientes");
        btnClientes.setIconTextGap(12);
        btnClientes.setIcon(new ImageIcon(Main.class.getResource("/img/Clientes2.png")));
        btnClientes.setForeground(Color.BLACK);
        btnClientes.setFont(new Font("Arial", Font.PLAIN, 16));
        btnClientes.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnClientes.setBorderPainted(false);
        btnClientes.setBackground(new Color(153, 0, 255));
        btnClientes.setBounds(-14, 220, 210, 41);
        panelLateral.add(btnClientes);
        
        JPanel panelCard1 = new JPanel();
        panelCard1.setBounds(194, 34, 162, 101);
        contentPane.add(panelCard1);
        panelCard1.setLayout(null);
        
        JLabel lblIQtde = new JLabel("");
        lblIQtde.setIcon(new ImageIcon(Main.class.getResource("/img/prod32.png")));
        lblIQtde.setBounds(10, 11, 46, 32);
        panelCard1.add(lblIQtde);
        
        JLabel lblCard1Produtos = new JLabel("Produtos");
        lblCard1Produtos.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblCard1Produtos.setBounds(48, 0, 57, 32);
        panelCard1.add(lblCard1Produtos);
        
        lblDashQuantidade = new JLabel("0");
        lblDashQuantidade.setFont(new Font("Tahoma", Font.PLAIN, 24));
        lblDashQuantidade.setBounds(58, 24, 37, 32);
        panelCard1.add(lblDashQuantidade);
        
        JLabel lblTotalDeProdutos = new JLabel("Total de Produtos");
        lblTotalDeProdutos.setFont(new Font("Arial", Font.PLAIN, 11));
        lblTotalDeProdutos.setBounds(23, 67, 89, 26);
        panelCard1.add(lblTotalDeProdutos);
        
        JLabel lblCadastrado = new JLabel("Cadastrado");
        lblCadastrado.setFont(new Font("Arial", Font.PLAIN, 11));
        lblCadastrado.setBounds(33, 81, 89, 20);
        panelCard1.add(lblCadastrado);
        
        JPanel panelCard1_1 = new JPanel();
        panelCard1_1.setLayout(null);
        panelCard1_1.setBounds(369, 34, 162, 101);
        contentPane.add(panelCard1_1);
        
        JLabel lblIQtde_1 = new JLabel("");
        lblIQtde_1.setIcon(new ImageIcon(Main.class.getResource("/img/Excl.png")));
        lblIQtde_1.setBounds(10, 11, 46, 32);
        panelCard1_1.add(lblIQtde_1);
        
        JLabel lblEstoqueBaixo = new JLabel("Estoque Baixo");
        lblEstoqueBaixo.setForeground(Color.BLUE);
        lblEstoqueBaixo.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblEstoqueBaixo.setBounds(48, 0, 104, 32);
        panelCard1_1.add(lblEstoqueBaixo);
        
        lblDashRepor = new JLabel("0");
        lblDashRepor.setForeground(Color.BLUE);
        lblDashRepor.setFont(new Font("Tahoma", Font.PLAIN, 24));
        lblDashRepor.setBounds(58, 24, 26, 32);
        panelCard1_1.add(lblDashRepor);
        
        JLabel lblProdutosComEstoque = new JLabel("Produtos com estoque");
        lblProdutosComEstoque.setFont(new Font("Arial", Font.PLAIN, 11));
        lblProdutosComEstoque.setBounds(20, 64, 142, 26);
        panelCard1_1.add(lblProdutosComEstoque);
        
        JLabel lblAbaixoDoMinimo = new JLabel(" abaixo do minimo Cadastrado");
        lblAbaixoDoMinimo.setFont(new Font("Arial", Font.PLAIN, 11));
        lblAbaixoDoMinimo.setBounds(10, 81, 152, 20);
        panelCard1_1.add(lblAbaixoDoMinimo);
        
        JPanel panelCard1_2 = new JPanel();
        panelCard1_2.setLayout(null);
        panelCard1_2.setBounds(552, 34, 162, 101);
        contentPane.add(panelCard1_2);
        
        JLabel lblIQtde_2 = new JLabel("");
        lblIQtde_2.setIcon(new ImageIcon(Main.class.getResource("/img/sem.png")));
        lblIQtde_2.setBounds(10, 11, 46, 32);
        panelCard1_2.add(lblIQtde_2);
        
        JLabel lblSemEstoque = new JLabel("Sem Estoque");
        lblSemEstoque.setForeground(Color.RED);
        lblSemEstoque.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblSemEstoque.setBounds(48, 0, 89, 32);
        panelCard1_2.add(lblSemEstoque);
        
        lblDashZerado = new JLabel("0");
        lblDashZerado.setForeground(Color.RED);
        lblDashZerado.setFont(new Font("Tahoma", Font.PLAIN, 24));
        lblDashZerado.setBounds(58, 24, 57, 32);
        panelCard1_2.add(lblDashZerado);
        
        JLabel lblProdutosSem = new JLabel("Produtos em");
        lblProdutosSem.setFont(new Font("Arial", Font.PLAIN, 11));
        lblProdutosSem.setBounds(23, 67, 89, 26);
        panelCard1_2.add(lblProdutosSem);
        
        JLabel lblEstoque = new JLabel("Estoque");
        lblEstoque.setFont(new Font("Arial", Font.PLAIN, 11));
        lblEstoque.setBounds(33, 81, 89, 20);
        panelCard1_2.add(lblEstoque);
        
        JLabel lblVelocimetro = new JLabel("");
        lblVelocimetro.setIcon(new ImageIcon(Main.class.getResource("/img/veloc.png")));
        lblVelocimetro.setBounds(194, -11, 39, 46);
        contentPane.add(lblVelocimetro);
        
        JLabel lblDashboard = new JLabel("Dashboard");
        lblDashboard.setFont(new Font("Arial Black", Font.PLAIN, 15));
        lblDashboard.setForeground(Color.BLACK);
        lblDashboard.setBounds(243, 3, 93, 18);
        contentPane.add(lblDashboard);
		
		if (db.testarConexao() == true) {
			System.out.println("Banco conectado");
			lblMysql.setText("MySQL Conectado");
			lblStatus.setForeground(Color.GREEN);
		}else {
			System.out.println("Erro na conexão");
			lblMysql.setText("MySQL Desconectado");
			lblStatus.setForeground(Color.RED);
		}
		atualizarData();
		
		atualizarDashboard();
	}
	private void atualizarData() {
		DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String data = LocalDate.now().format(formatoData);
		/*Alterar o texto de lblData*/
		lblData.setText(data);
	}
	
	//Metodo para atualizar o Dashboard
	private void atualizarDashboard() {
		//Card quantidade de produtos
		int totalProduto = controllerProduto.contarProdutos();
		lblDashQuantidade.setText(String.valueOf(totalProduto));
		
		//Card produtos estoque baixo
		int estoqueBaixo = controllerProduto.contarEstoqueBaixo();
		lblDashRepor.setText(String.valueOf(estoqueBaixo));
				
				
				
		//Card produtos estoque zerado
		int estoqueZerado = controllerProduto.contarEstoqueZerado();
		lblDashZerado.setText(String.valueOf(estoqueZerado));		
		
	}
}
