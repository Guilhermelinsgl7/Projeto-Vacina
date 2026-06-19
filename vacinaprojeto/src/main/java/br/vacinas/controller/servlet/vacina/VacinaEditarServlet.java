package br.vacinas.controller.servlet.vacina;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.vacinas.entidade.Vacina;
import br.vacinas.exceptions.VacinaException;
import br.vacinas.servico.VacinaServico;


@WebServlet("/VacinaEditarServlet")
public class VacinaEditarServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void  doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	
    	
    	try {
    		long id = Integer.parseInt(req.getParameter("id"));
            
            System.out.println("ID :" + id);
            VacinaServico vacinaServi=new VacinaServico();
            Vacina vacina=new  Vacina();
            vacina=vacinaServi.listarVacinaPorCodigo(id);
            System.out.println("Nome :" + vacina.getNome());
            resp.setContentType("text/html");
            PrintWriter out=resp.getWriter();  
	        out.println("<h1>Editar Vacina</h1>");
            	out.print("<form action='VacinaSalvarEditarServlet' method='get'>");  
	        out.print("<table>");  
	        out.print("<tr><td></td><td><input type='hidden' name='id' value='"+vacina.getId()+"'/></td></tr>");  
	        out.print("<tr><td>Name:</td><td><input type='text' name='nome' value='"+vacina.getNome()+"'/></td></tr>");  
	        out.print("<tr><td>Reagente:</td><td><input type='text' name='reagente' value='"+vacina.getReagente()+"'/></td></tr>");  
	        out.print("<tr><td>Material:</td><td><input type='text' name='material' value='"+vacina.getMaterial()+"'/></td></tr>");
	        out.print("<tr><td>Dose:</td><td><input type='text' name='dose' value='"+vacina.getDose()+"'/></td></tr>");
	      
	        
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