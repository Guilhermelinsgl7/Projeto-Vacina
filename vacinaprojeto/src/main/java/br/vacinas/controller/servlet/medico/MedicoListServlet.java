package br.vacinas.controller.servlet.medico;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.vacinas.entidade.Medico;
import br.vacinas.exceptions.MedicoException;
import br.vacinas.servico.MedicoServico;


@WebServlet("/MedicoListServlet")
public class MedicoListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       


	
	   @Override
	    protected void doGet(HttpServletRequest request, HttpServletResponse response)  throws ServletException, IOException {  
		     response.setContentType("text/html");  
		     PrintWriter out=response.getWriter(); 
		     try {
			     MedicoServico medicoServico=new MedicoServico();
			     ArrayList<Medico> medicos=new ArrayList<Medico>();
			     medicos=medicoServico.listarMedicos(); 
			     out.println("<a href='http://localhost:8080/vacinas/medico/medico_cadastrar.jsp'>Add Novo Medico</a>");  
			     out.println("<h1>Lista de MEDICO</h1>");  
			       
			     
			       
			     out.print("<table border='1' width='100%'");  
			     out.print("<tr><th>Id</th><th>NOME</th><th>SEXO</th><th>IDADE</th><th>CPF</th><th>CPF</th><th>Edit Medico</th><th>Delete Medico</th><th>EQUIPAMENTO</th></tr>");  
			     System.out.println("nome :: " + medicos.size());
			     for(Medico e:medicos){  
			      out.print("<tr><td>"+e.getId()+"</td><td>"+e.getNome()+"</td><td>"+e.getSexo()+"</td><td>"+e.getIdade()+"</td><td>"+e.getCpf()+"</td><td>"+e.getCrm()+"<td><a href='MedicoEditarServlet?id="+e.getId()+
			    		  "'>edit</a></td><td><a href='DeleteServlet?id="+e.getId()+"'>delete</a></td><td><a href='EquipamentoAddServlet?id="+e.getId()+"'>ADD</a></td></tr>");  
			     }  
			     out.print("</table>");  
			       
			     out.close(); 
		     } catch (Exception e) {
					System.out.println("Error - Conversao indisponivel:"+e.getMessage());
			}
			finally {
			      System.out.println("OPERACAO FINALIZADA");
		    }
	 } 


}