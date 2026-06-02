package Modelo;

import java.time.Duration;
import java.time.LocalTime;

public class RegistroAsistencia {
    private Funcionario funcionario;
    private LocalTime hora;
    private boolean ingreso;

    public RegistroAsistencia(Funcionario funcionario, LocalTime hora, boolean ingreso) {
        this.funcionario = funcionario;
        this.hora = hora;
        this.ingreso = ingreso;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public LocalTime getHora() {
        return hora;
    }

    public boolean isIngreso() {
        return ingreso;
    }

    public String generarLineaRegistros() {
        String linea = "Rut: " + funcionario.getRut()
                + "| Nombre: " + funcionario.getNombre()
                + "| Hora de " + (ingreso ? "ingreso" : "salida") + ":" + hora;
        if (ingreso) {

            LocalTime limiteIngreso =
                    LocalTime.of(8, 30);

            if (hora.isAfter(limiteIngreso)) {
                linea += " ATRASADO";
            }

        } else {

            LocalTime limiteSalida = LocalTime.of(17, 0);

            if (hora.isAfter(limiteSalida)) {

                Duration diferencia = Duration.between(limiteSalida, hora);

                long horas = diferencia.toHours();

                long minutos = diferencia.toMinutes() % 60;

                linea += " TIEMPO EXTRA " + horas + "hrs " + minutos + "min";
            }
        }
        return linea;
    }
}
