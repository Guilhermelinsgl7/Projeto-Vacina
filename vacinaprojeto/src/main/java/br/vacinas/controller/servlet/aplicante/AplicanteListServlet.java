package br.vacinas.controller.servlet.aplicante;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.vacinas.entidade.Aplicante;
import br.vacinas.servico.AplicanteServico;

@WebServlet("/AplicanteListServlet")
public class AplicanteListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	@Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)   
          throws ServletException, IOException {  
	     response.setContentType("text/html");  
	     PrintWriter out=response.getWriter(); 
	     try {
		     AplicanteServico aplicanteServico=new AplicanteServico();
		     ArrayList<Aplicante> aplicantes=new ArrayList<Aplicante>();
		     aplicantes=aplicanteServico.listarAplicantes();
		     out.println("<a href='http://localhost:8080/vacinas/aplicante/cadastro_aplicante.jsp'>Add Novo aplicante</a>");  
		     out.println("<h1>Lista de aplicantes</h1>");  
		       
		     
		       
		     out.print("<table border='1' width='100%'");  
		     out.print("<tr><th>Id</th><th>NOME</th><th>SEXO</th><th>IDADE</th><th>CPF</th><th>CRM</th><th>Edit APLICANTE</th><th>Delete APLICANTE</th></tr>");  
		     System.out.println("nome :: " + aplicantes.size());
		     for(Aplicante e:aplicantes){  
		      out.print("<tr><td>"+e.getId()+"</td><td>"+e.getNome()+"</td><td>"+e.getSexo()+"</td><td>"+e.getIdade()+"</td><td>"+e.getCpf()+"</td><td>"+e.getCrm()+"<td><a href='AplicanteEditarServlet?id="+e.getId()+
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
