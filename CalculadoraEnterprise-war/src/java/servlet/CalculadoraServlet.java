package servlet;

import ejb.CalculadoraBean;
import java.io.IOException;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name="CalculadoraServlet", urlPatterns={"/calcular"})
public class CalculadoraServlet extends HttpServlet {

    @EJB
    CalculadoraBean calculadora;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        double num1 = Double.parseDouble(request.getParameter("num1"));
        double num2 = 0;

        String num2txt = request.getParameter("num2");
        if(num2txt != null && !num2txt.isEmpty()){
            num2 = Double.parseDouble(num2txt);
        }

        String operacion = request.getParameter("operacion");

        double resultado = 0;

        if("sumar".equals(operacion)){
            resultado = calculadora.sumar(num1,num2);
        }
        if("restar".equals(operacion)){
            resultado = calculadora.restar(num1,num2);
        }
        if("multiplicar".equals(operacion)){
            resultado = calculadora.multiplicar(num1,num2);
        }
        if("dividir".equals(operacion)){
            resultado = calculadora.dividir(num1,num2);
        }
        if("modulo".equals(operacion)){
            resultado = calculadora.modulo(num1,num2);
        }
        if("cuadrado".equals(operacion)){
            resultado = calculadora.cuadrado(num1);
        }

        request.setAttribute("resultado", resultado);

        request.getRequestDispatcher("/resultado.jsp").forward(request, response);
    }
}
