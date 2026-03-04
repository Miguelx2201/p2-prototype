package model;


import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> clausulas = new ArrayList<>();
        clausulas.add("No robar");
        clausulas.add("No ser negro");

        FormularioContrato contratoLaboral = new FormularioContrato("Laboral", "Universidad del Quindio", clausulas);
        FormularioContrato contratoPrestacion = new FormularioContrato("Prestacion", "EDEQ", clausulas);

        RegistroPrototipos registro = new RegistroPrototipos();
        registro.registrar("Laboral", contratoLaboral);
        registro.registrar("Prestacion", contratoPrestacion);

        FormularioContrato copiaLaboral = (FormularioContrato)registro.obtener("Laboral");
        FormularioContrato copiaPrestacion = (FormularioContrato)registro.obtener("Prestacion");


        System.out.println("Ref contrato laboral: "+contratoLaboral);
        System.out.println("Ref contrato prestacion: "+contratoPrestacion);
        System.out.println("Ref copia laboral: "+copiaLaboral);
        System.out.println("Ref copia prestacion: "+copiaPrestacion);
        System.out.println(contratoLaboral == copiaLaboral);
        System.out.println(contratoPrestacion.equals(copiaPrestacion));

        copiaLaboral.setEmpresa("La mama de la mama de la mama de la mama");
        copiaLaboral.getClausulas().add("No ser cacorro");
        System.out.println(contratoLaboral);
        System.out.println(copiaLaboral);
    }
}
