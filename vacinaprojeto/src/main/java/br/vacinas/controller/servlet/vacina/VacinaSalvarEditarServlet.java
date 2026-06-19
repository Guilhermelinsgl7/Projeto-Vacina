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


@WebServlet("/VacinaSalvarEditarServlet")
public class VacinaSalvarEditarServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	@Override
	protected void  doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	
    	try {
    		
    		
    	    String nome = req.getParameter("nome");    		 
            String reagente = req.getParameter("reagente");
            String material = req.getParameter("material");
            String dose = req.getParameter("dose");
             
    	    long id = Integer.parseInt(req.getParameter("id"));
    		
            VacinaServico vacinasServico=new VacinaServico();
            Vacina vacina=vacinasServico.listarVacinaPorCodigo(id);
            vacina.setNome(nome);
            vacina.setReagente(reagente);
            vacina.setMaterial(material);
            vacina.setDose(dose);
            
          
            System.out.println("ID :" + id);
            System.out.println("nome" + nome);
            System.out.println("reagente :" + reagente);
            System.out.println("material :" + material);
            System.out.println("dose :" + dose);
            vacinasServico.alterarVacina(vacina);
           
            resp.setContentType("text/html");
            PrintWriter out=resp.getWriter();
         
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}
