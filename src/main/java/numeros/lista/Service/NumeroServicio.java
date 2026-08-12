package numeros.lista.Service;

import numeros.lista.Model.BeanEnviarService;
import numeros.lista.Model.BeanRespuestaService;

public class NumeroServicio {
    public BeanRespuestaService calculaResultado(BeanEnviarService servicio) {
        double suma = servicio.getNum1() + servicio.getNum2() + servicio.getNum3() + servicio.getNum4() + servicio.getNum5();
        double promedio = suma / 5;
        double factor = servicio.getNum1() * servicio.getNum2() * servicio.getNum3() * servicio.getNum4() * servicio.getNum5();

        BeanRespuestaService respuesta = new BeanRespuestaService();
        respuesta.setSuma(suma);
        respuesta.setProm(promedio);
        respuesta.setFactor(factor);
        System.out.println(respuesta.getSuma());

        return respuesta;
    }
}
