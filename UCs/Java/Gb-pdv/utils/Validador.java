package utils;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

public class Validador extends PlainDocument {

	
	private static final long serialVersionUID = 1L;
	private int limite;
	private String tipo;

	public Validador(int limite) {
		super();
		this.limite = limite;
		this.tipo = "texto";
		
		
	}

	public Validador(int limite, String tipo) {
		super();
		this.limite = limite;
		this.tipo = tipo;
	}
	
	public void insertString(int ofs, String str, AttributeSet a) throws BadLocationException{
		//Verificar se o texto nulo, o metodo para ser executado
		if(str == null ) {
			return;
		}
		
		//Verifica o limite de caracteres
		if(getLength() + str.length() > limite) {
			return;
		}
		
		//Verificar o tipo texto
		if(tipo.equals("texto")) {
			super.insertString(ofs, str, a);
			
			//Verifica se é inteiro
		}else if (tipo.equals("inteiro")) {
			//Aceita somente numeros de 0 a 9 - não aceita negativos
			if(str.matches("[0-9+]")){
				super.insertString(ofs, str, a);
			}
		
			//Verifica se é decimal
		}else if (tipo.equals("decimal")) {
			//texto atual do campo
			String textoAtual = getText(0, getLength());
			
			
			//Texto que será inserido
			String novoTexto = textoAtual.substring(0, ofs ) + str + textoAtual.substring(ofs);
			
			//Aceita números - permite uma virgula ou ponto como separador decimal
			if(novoTexto.matches("[0-9]*([,.][0-9]*)?")) {
				super.insertString(ofs, str, a);
			}
		}
		
}
	
}




