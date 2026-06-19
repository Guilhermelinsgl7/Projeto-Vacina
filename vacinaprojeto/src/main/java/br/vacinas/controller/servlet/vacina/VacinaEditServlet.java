package br.vacinas.controller.servlet.vacina;

import java.io.IOException;  
import java.io.PrintWriter;  

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.vacinas.entidade.Vacina;
import br.vacinas.servico.VacinaServico;  
@WebServlet("/VacinaEditServlet")
public class VacinaEditServlet extends HttpServlet {
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response)  throws ServletException, IOException {  
        response.setContentType("text/html");  
        PrintWriter out=response.getWriter();  
        out.println("<h1>Editar Vacinar</h1>");  
        String sid=request.getParameter("id");  
        int id=Integer.parseInt(sid);  
        System.out.println("EDITAR");
        VacinaServico vacinaServico=new VacinaServico();
        Vacina vacina=vacinaServico.listarVacinaPorCodigo(id);  
          
        out.print("<form action='EditServlet2' method='post'>");  
        out.print("<table>");  
        out.print("<tr><td></td><td><input type='hidden' name='id' value='"+vacina.getId()+"'/></td></tr>");  
        out.print("<tr><td>Name:</td><td><input type='text' name='name' value='"+vacina.getNome()+"'/></td></tr>");  
        out.print("<tr><td>Reagente:</td><td><input type='text' name='text' value='"+vacina.getReagente()+"'/></td></tr>");  
        out.print("<tr><td>Material:</td><td><input type='text' name='text' value='"+vacina.getMaterial()+"'/></td></tr>");
        out.print("<tr><td>Dose:</td><td><input type='text' name='text' value='"+vacina.getDose()+"'/></td></tr>");
    
        out.print("</select>");  
        out.print("</td></tr>");  
        out.print("<tr><td colspan='2'><input type='submit' value='Edit & Save '/></td></tr>");  
        out.print("</table>");  
        out.print("</form>");  
          
        out.close();  
    }  
}  
