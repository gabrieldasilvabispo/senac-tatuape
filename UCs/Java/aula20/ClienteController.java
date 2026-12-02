package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;

import database.Database;
import model.Cliente;

public class ClienteController {
	Database database = new Database();

	// ===========
	// Adicionar Cliente - CRUD Create
	// ===========
	public boolean adicionar(Cliente cliente) {
		try {
			String sql = """
					insert into clientes(nome, fone, email)
					values(?, ?, ?)
					""";

			Connection con = database.conectar();
			PreparedStatement stmt = con.prepareStatement(sql);

			stmt.setString(1, cliente.getNome().trim());

			if (cliente.getFone() == null || cliente.getFone().isBlank()) {
				stmt.setNull(2, Types.VARCHAR);
			} else {
				stmt.setString(2, cliente.getFone().trim());
			}

			if (cliente.getEmail() == null || cliente.getEmail().isBlank()) {
				stmt.setNull(3, Types.VARCHAR);
			} else {
				stmt.setString(3, cliente.getEmail().trim());
			}

			stmt.executeUpdate();

			stmt.close();
			con.close();

			return true;
		} catch (Exception e) {
			System.out.println("Erro ao adicionar o cliente: " + e);
			return false;
		}
	}

	// ===========
	// Buscar Cliente por Nome - CRUD Read
	// ===========
	public Cliente buscarCliente(String nome) {
		try {
			String sql = """
					select idCliente, nome, fone, email
					from clientes
					where nome like ?
					""";

			Cliente cliente = null;

			Connection con = database.conectar();
			PreparedStatement stmt = con.prepareStatement(sql);

			stmt.setString(1, "%" + nome.trim() + "%");

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				cliente = new Cliente();
				cliente.setIdCliente(rs.getInt("idCliente"));
				cliente.setNome(rs.getString("nome"));
				cliente.setFone(rs.getString("fone"));
				cliente.setEmail(rs.getString("email"));
			}

			rs.close();
			stmt.close();
			con.close();

			return cliente;
		} catch (Exception e) {
			System.out.println("Erro ao buscar o cliente: " + e);
			return null;
		}
	}

	// ===========
	// Editar Cliente - CRUD Update
	// ===========
	public void editarCliente(Cliente cliente) {
		try {
			String sql = """
					update clientes
					set nome = ?, fone = ?, email = ?
					where idCliente = ?
					""";

			Connection con = database.conectar();
			PreparedStatement stmt = con.prepareStatement(sql);

			stmt.setString(1, cliente.getNome().trim());

			if (cliente.getFone() == null || cliente.getFone().isBlank()) {
				stmt.setNull(2, Types.VARCHAR);
			} else {
				stmt.setString(2, cliente.getFone().trim());
			}

			if (cliente.getEmail() == null || cliente.getEmail().isBlank()) {
				stmt.setNull(3, Types.VARCHAR);
			} else {
				stmt.setString(3, cliente.getEmail().trim());
			}

			stmt.setInt(4, cliente.getIdCliente());

			stmt.executeUpdate();

			stmt.close();
			con.close();
		} catch (Exception e) {
			System.out.println("Erro ao editar o cliente: " + e);
		}
	}

	// ===========
	// Excluir Cliente - CRUD Delete
	// ===========
	public void delete(int idCliente) {
		try {
			String sql = """
					delete from clientes
					where idCliente = ?
					""";

			Connection con = database.conectar();
			PreparedStatement stmt = con.prepareStatement(sql);

			stmt.setInt(1, idCliente);

			stmt.executeUpdate();

			stmt.close();
			con.close();
		} catch (Exception e) {
			System.out.println("Erro ao excluir cliente: " + e);
		}
	}
}