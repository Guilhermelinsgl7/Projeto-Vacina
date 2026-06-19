package br.vacinas.controller.servlet.vacina;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import br.vacinas.entidade.Vacina;
import br.vacinas.exceptions.VacinaException;
import br.vacinas.servico.VacinaServico;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/VacinaAddServlet")
public class VacinaAddServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	
    	String nome = req.getParameter("nome");
		String reagente = req.getParameter("reagente");
		String material = req.getParameter("material");
		String dose = req.getParameter("dose");
       	        System.out.println("nome :: " + nome);
    	 
    	
    	try {
    		VacinaServico VacinaServi=new VacinaServico();
        	Vacina novaVacina=new  Vacina();
		VacinaServi.cadastrarVacina(nome, reagente, material, dose);
			
		} catch (VacinaException e) {
			e.printStackTrace();
		}
    	
        resp.setContentType("text/html");
        PrintWriter printWriter = resp.getWriter();
        printWriter.print("<html>");
        printWriter.print("<body>");
        printWriter.print("<h1>Vacina Salva</h1>");
        printWriter.print("div style=\"text-align:center\r\n"
        		+ "\r\n"
        		+ "Conversar em #geral<p> nome :: " + nome + "</p>");
        printWriter.print("<p> reagente :: " + reagente + "</p>");
        printWriter.print("<p> material :: " + material + "</p>");
        printWriter.print("<p> dose :: " + dose + "</p>");
        printWriter.print("</body>");
        printWriter.print("</html>");
        printWriter.close();
     
    }  
}