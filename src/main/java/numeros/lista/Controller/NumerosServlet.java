package numeros.lista.Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import numeros.lista.Model.BeanEnviarService;
import numeros.lista.Model.BeanRespuestaService;
import numeros.lista.Service.NumeroServicio;

import java.io.IOException;

@WebServlet (name="numerosServlet", value = "/numerosServlet")
public class NumerosServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        double num1 = Double.parseDouble(req.getParameter("num1"));
        double num2 = Double.parseDouble(req.getParameter("num2"));
        double num3 = Double.parseDouble(req.getParameter("num3"));
        double num4 = Double.parseDouble(req.getParameter("num4"));
        double num5 = Double.parseDouble(req.getParameter("num5"));

        BeanEnviarService numeroEnviar = new BeanEnviarService();
        numeroEnviar.setNum1(num1);
        numeroEnviar.setNum2(num2);
        numeroEnviar.setNum3(num3);
        numeroEnviar.setNum4(num4);
        numeroEnviar.setNum5(num5);

        NumeroServicio servicio = new NumeroServicio();

        BeanRespuestaService respuesta = servicio.calculaResultado(numeroEnviar);
        System.out.println(respuesta.getSuma());


        req.setAttribute("respuesta", respuesta);
        req.getRequestDispatcher("/resultado.jsp").forward(req,resp);

    }
}
