package br.vacinas.controller.servlet.aplicante;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.vacinas.entidade.Aplicante;
import br.vacinas.servico.AplicanteServico;

@WebServlet("/AplicanteSalvarEditarServlet")
public class AplicanteSalvarEditarServlet extends HttpServlet {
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
    		
            AplicanteServico aplicanteServi=new AplicanteServico();
            Aplicante aplicante=aplicanteServi.listarAplicantePorCodigo(id);
            aplicante.setNome(nome);
			aplicante.setSexo(sexo);
            aplicante.setIdade(idade);
            aplicante.setCpf(cpf);
            aplicante.setCrm(crm);
           
            System.out.println("ID :" + id);
   	        System.out.println("nome" + nome);
			System.out.println("sexo" + sexo);
            System.out.println("idade :" + idade);
            System.out.println("cpf :" + cpf);
            System.out.println("crm :" + crm);
            aplicanteServi.alterarAplicante(aplicante);
           
            resp.setContentType("text/html");
            PrintWriter out=resp.getWriter();
         
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }

}
