package br.vacinas.controller.servlet.aplicante;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.vacinas.entidade.Aplicante;
import br.vacinas.exceptions.AplicanteException;
import br.vacinas.servico.AplicanteServico;

@WebServlet("/AplicanteAddServlet")
public class AplicanteAddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	    String nome = req.getParameter("nome");
		String sexo = req.getParameter("sexo");
		String idade = req.getParameter("idade");
		String cpf = req.getParameter("cpf");
		String crm = req.getParameter("crm");
       	        System.out.println("nome :: " + nome);
    	 
    	
    	try {
    		AplicanteServico aplicanteServico=new AplicanteServico();
        	Aplicante novoAplicante=new  Aplicante();
		aplicanteServico.cadastrarAplicante(nome, sexo, idade, cpf, crm);
			
		} catch (AplicanteException e) {
			e.printStackTrace();
		}

        resp.setContentType("text/html");
        PrintWriter printWriter = resp.getWriter();
        printWriter.print("<html>");
        printWriter.print("<body>");
        printWriter.print("<h1>Aplicante Salva</h1>");
        printWriter.print("<p> nome :: " + nome + "</p>");
		printWriter.print("<p> sexo :: " + sexo + "</p>");
        printWriter.print("<p> idade :: " + idade + "</p>");
        printWriter.print("<p> cpf :: " + cpf + "</p>");
        printWriter.print("<p> crm :: " + crm + "</p>");
        printWriter.print("</body>");
        printWriter.print("</html>");
        printWriter.close();
    } 
	
}
