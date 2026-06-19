package br.vacinas.controller.servlet.equipamento;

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

import br.vacinas.entidade.Medico;
import br.vacinas.entidade.Equipamento;
import br.vacinas.exceptions.MedicoException;
import br.vacinas.servico.EquipamentoServico;
import br.vacinas.servico.MedicoServico;

@WebServlet("/EquipamentoSalvarServlet")
public class EquipamentoSalvarServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
	
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	
    	
   	 
    	String nomeEquip = req.getParameter("nomeEquip");       
        String codEquip = req.getParameter("codEquip");
		String tipoEquip = req.getParameter("tipoEquip");
        String cpf = req.getParameter("cpf");
    	
       
    	 
        resp.setContentType("text/html");
        PrintWriter printWriter = resp.getWriter();
        printWriter.print("<html>");
        printWriter.print("<body>");
    	try {
    		 
    		long id= Integer.parseInt(req.getParameter("id"));
    		
    		MedicoServico medicoServico=new MedicoServico();           
            Medico medico=new Medico();
            if(id>0){
            	medico=medicoServico.listarMedicoPorCodigo(id);}
            else if(cpf.length()>0){
            	medico=medicoServico.listarMedicoPorCpf(cpf);}
            
            System.out.println("medico.getNome:"+medico.getNome());
            
            EquipamentoServico equipamentoServico=new EquipamentoServico();
            Equipamento novoEquipamento =new Equipamento();
            novoEquipamento.setMedico(medico);
            novoEquipamento.setNomeEquip(nomeEquip);
			novoEquipamento.setCodEquip(codEquip);
            novoEquipamento.setTipoEquip(tipoEquip);
            equipamentoServico.salvar(novoEquipamento);
            printWriter.print("<h1>EQUIPAMENTO Salvo</h1>");
            printWriter.print("<p> nomeEquip :: " + nomeEquip + "</p>");
            
		} catch (Exception e) {
			 printWriter.print("<h1>EQUIPAMENTO NAO Salvo</h1>");
		        printWriter.print("<p> nomeEquip :: " + nomeEquip + "</p>");
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}finally {
			printWriter.print("</body>");
	        printWriter.print("</html>");
	        printWriter.close();
		}

       
       
       

        
    }
}
