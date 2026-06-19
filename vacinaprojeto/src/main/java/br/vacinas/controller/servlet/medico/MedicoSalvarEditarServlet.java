package br.vacinas.controller.servlet.medico;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.vacinas.entidade.Medico;
import br.vacinas.entidade.Equipamento;
import br.vacinas.exceptions.MedicoException;
import br.vacinas.servico.MedicoServico;


@WebServlet("/MedicoSalvarEditarServlet")
public class MedicoSalvarEditarServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	@Override
	protected void  doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	
    	try {
    		
    		
    		String nome = req.getParameter("nome");
			String sexo = req.getParameter("sexo");
			String idade = req.getParameter("idade");
			String cpf = req.getParameter("cpf");
			String crm = req.getParameter("crm");
             
    		long id = Integer.parseInt(req.getParameter("id"));
    		
            MedicoServico medicoServico=new MedicoServico();
            Medico medico=medicoServico.listarMedicoPorCodigo(id);
            medico.setNome(nome);
			medico.setSexo(sexo);
			medico.setIdade(idade);
            medico.setCpf(cpf);
            medico.setCrm(crm);
           
           
            System.out.println("ID :" + id);
   		 	System.out.println("nome" + nome);
            System.out.println("idade :" + idade);
			System.out.println("sexo :" + sexo);
            System.out.println("cpf :" + cpf);
            System.out.println("crm :" + crm);
            medicoServico.alterarMedico(medico);
           
            resp.setContentType("text/html");
            PrintWriter out=resp.getWriter();
         
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
}