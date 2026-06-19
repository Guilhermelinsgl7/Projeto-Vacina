package br.vacinas.controller.servlet.equipamento;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.vacinas.entidade.Medico;
import br.vacinas.entidade.Equipamento;

import br.vacinas.exceptions.MedicoException;
import br.vacinas.servico.EquipamentoServico;
import br.vacinas.servico.MedicoServico;


@WebServlet("/EquipamentoAddServlet")
public class EquipamentoAddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
    		long id = Integer.parseInt(req.getParameter("id"));
    		 
    		MedicoServico medicoServico =new MedicoServico();           
            Medico medico =new  Medico();
            medico=medicoServico.listarMedicoPorCodigo(id);
            EquipamentoServico equipamentoServico=new EquipamentoServico();
            
            System.out.println("ID :: " + id);
            resp.setContentType("text/html");
            PrintWriter out=resp.getWriter();  
           
	        out.println("<h1>NOVO EQUIPAMENTO</h1>");
            out.print("<form action='EquipamentoSalvarServlet' method='get'>");  
	        out.print("<table>");  
	        out.print("<tr><td></td><td><input type='hidden' name='id' value='"+id+"'/></td></tr>");  
	        out.print("<tr><td>Nome do Equipamento:</td><td><input type='text' name='nomeEquip' value=''/></td></tr>");  	       
	        out.print("<tr><td>Codigo do Equipamento:</td><td><input type='text' name='codEquip' value=''/></td></tr>");
			out.print("<tr><td>Tipo do equipamento:</td><td><input type='text' name='tipoEquip' value=''/></td></tr>"); 			
	        
	        out.print("<tr><td colspan='2'><input type='submit' value='Save '/></td></tr>");  
	        out.print("</table>");  
	        out.print("</form>");  

	        out.print("<table border='1' width='100%'");  
		    out.print("<tr><th>Id</th><th>NOME</th><th>CODIGO</th><th>TIPO</th><th>IDENTIFICADOR</th><th>Delete</th></tr>");  
		      
		     for(Equipamento e:equipamentoServico.consultarPorIdMedico(id)){  
		      out.print("<tr><td>"+e.getId()+"</td><td>"+e.getNomeEquip()+"</td><td>"+e.getCodEquip()+"</td><td>"+e.getTipoEquip()+"</td> <td>"+e.getIdentificador()+"</td></td><td><a href='DeleteServlet?id="+e.getId()+"'>delete</a></td></tr>");  
		     }  
		     out.print("</table>");  
		       
		     out.close(); 
	          
	        out.close();  
			 
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
    }
    
}