package br.vacinas.controller.servlet.vacina;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.vacinas.entidade.Vacina;
import br.vacinas.exceptions.VacinaException;
import br.vacinas.servico.VacinaServico;


@WebServlet("/VacinaListServlet")
public class VacinaListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       


	
	   @Override
	    protected void doGet(HttpServletRequest request, HttpServletResponse response)   
	          throws ServletException, IOException {  
		     response.setContentType("text/html");  
		     PrintWriter out=response.getWriter(); 
		     try {
			     VacinaServico vacinaServico=new VacinaServico();
			     ArrayList<Vacina> vacinas=new ArrayList<Vacina>();
			     vacinas=vacinaServico.listarVacinas(); 
			     out.println("<h1>Lista de Vacinas</h1>"); 
			       
			     
			       
			     out.print("<table border='1' width='100%'");  
			     out.print("<tr><th>Id</th><th>NOME</th><th>REAGENTE</th><th>MATERIAL</th><th>DOSE</th><th>Edit VACINA</th><th>Delete VACINA</th></tr>");  
			     System.out.println("nome :: " + vacinas.size());
			     for(Vacina e:vacinas){ 
			      out.print("<tr><td>"+e.getId()+"</td><td>"+e.getNome()+"</td><td>"+e.getReagente()+"</td><td>"+e.getMaterial()+"</td><td>"+e.getDose()+"<td><a href='VacinaEditarServlet?id="+e.getId()+
			    		  "'>edit</a></td><td><a href='DeleteServlet?id="+e.getId()+"'>delete</a></td></tr>");  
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