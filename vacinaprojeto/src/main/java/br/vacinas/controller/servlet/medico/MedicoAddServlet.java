package br.vacinas.controller.servlet.medico;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import br.vacinas.entidade.Medico;
import br.vacinas.entidade.Equipamento;
import br.vacinas.exceptions.MedicoException;
import br.vacinas.servico.MedicoServico;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/MedicoAddServlet") 
public class MedicoAddServlet extends HttpServlet {
	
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
    		MedicoServico medicoServico=new MedicoServico(); 
        	Medico novoMedico=new  Medico();
			List<Equipamento> equipamentoMedico=new LinkedList<Equipamento>(); 
			byte[] array = new byte[7]; // length is bounded by 7
		    
			Equipamento oscopio=new Equipamento("Estestoscopio","312412","eletronico",String.valueOf(new Random().nextInt())); 
			equipamentoMedico.add(oscopio); 
			
			medicoServico.cadastrarMedico(nome, sexo, idade , cpf, crm, equipamentoMedico);
			
		} catch (MedicoException e) { 
			e.printStackTrace();
		}
         
        resp.setContentType("text/html"); 
        PrintWriter printWriter = resp.getWriter();
        printWriter.print("<html>");
        printWriter.print("<body>");
        printWriter.print("<h1>Medico Salvo</h1>");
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