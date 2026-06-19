package br.vacinas.controller.servlet.aplicante;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;


import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.vacinas.entidade.Aplicante;
import br.vacinas.servico.AplicanteServico;

@WebServlet("/AplicanteEditarServlet")
public class AplicanteEditarServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
	@Override
	protected void  doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	
    	
    	try {
    		long id = Integer.parseInt(req.getParameter("id"));
            
            System.out.println("ID :" + id);
            AplicanteServico aplicanteServi=new AplicanteServico();
            Aplicante aplicante=new  Aplicante();
            aplicante=aplicanteServi.listarAplicantePorCodigo(id);
            System.out.println("Nome :" + aplicante.getNome());
            resp.setContentType("text/html");
            PrintWriter out=resp.getWriter();  
	        out.println("<h1>Editar aplicante</h1>");
            out.print("<form action='AplicanteSalvarEditarServlet' method='get'>");  
	        out.print("<table>");  
	        out.print("<tr><td></td><td><input type='hidden' name='id' value='"+aplicante.getId()+"'/></td></tr>");  
	        out.print("<tr><td>Name:</td><td><input type='text' name='nome' value='"+aplicante.getNome()+"'/></td></tr>");  
	        out.print("<tr><td>Sexo:</td><td><input type='text' name='sexo' value='"+aplicante.getSexo()+"'/></td></tr>");  
	        out.print("<tr><td>Idade:</td><td><input type='text' name='idade' value='"+aplicante.getIdade()+"'/></td></tr>");
			out.print("<tr><td>CPF:</td><td><input type='text' name='cpf' value='"+aplicante.getCpf()+"'/></td></tr>");
	        out.print("<tr><td>CRM:</td><td><input type='text' name='crm' value='"+aplicante.getCrm()+"'/></td></tr>");
	      
	        out.print("<tr><td colspan='2'><input type='submit' value='Edit & Save '/></td></tr>");  
	        out.print("</table>");  
	        out.print("</form>");  
	          
	        out.close();  

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }

}

