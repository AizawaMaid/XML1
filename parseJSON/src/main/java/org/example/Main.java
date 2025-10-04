package org.example;

import org.example.modelo.Direccion;
import org.example.modelo.Empleado;
import org.example.modelo.Telefono;
import org.example.parser.ParserJSON;

import java.sql.SQLOutput;
import  java.util.Scanner;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        ParserJSON parser = new ParserJSON();
        /*//parser.contenido();

        //System.out.println(parser.obtenerEmpleados());
        Empleado em =  new Empleado();
        em.setNombre("Juan");
        em.setApellido("Ramirez");
        em.setEdad(25);
        Direccion dir =  new Direccion("Rafael sierra", "Iztapalapa", "CDMX", 4564);
        em.setDir(dir);
        Telefono tel1 =  new Telefono("Celular", "5510960686");
        Telefono tel2 = new Telefono("Local", "5522911847");
        List<Telefono> telefonos = Arrays.asList(tel1, tel2);
        em.setTelefonos(telefonos);
        //parser.agregarEmpleado(em);
        parser.agregarEmp(em);
        parser.contenido();
        System.out.println("----------------------------eliminar-----------------");
        parser.borrarEmpleado();
        parser.contenido();
        //System.out.println(parser.obtenerEmpleados());*/

        System.out.println("-------------Aplicación de consola----------------");
        Empleado ap_em =  new Empleado();
        System.out.println("Ingresa el nombre que deseas para tu empleado: ");
        String nombre=scanner.nextLine();
        ap_em.setNombre(nombre);
        System.out.println("Ingresa el apellido que deseas para tu empleado: ");
        String apellido=scanner.nextLine();
        ap_em.setApellido(apellido);
        System.out.println("Ingresa la edad del empleado: ");
        int edad=scanner.nextInt();
        ap_em.setEdad(edad);
        scanner.nextLine();
        System.out.println("Ingresa la direccion.....");
        System.out.println("Ingresa la calle:");
        String calle=scanner.nextLine();
        System.out.println("Ingresa la ciudad: ");
        String ciudad=scanner.nextLine();
        System.out.println("Ingresa el estado: ");
        String estado=scanner.nextLine();
        System.out.println("Ingresa el codigo postal: ");
        int codigo_postal=scanner.nextInt();
        Direccion direc=new Direccion(calle,ciudad,estado,codigo_postal);
        ap_em.setDir(direc);
        scanner.nextLine();
        System.out.println("Ingresa el telefono del empleado.... ");
        System.out.println("Tipo de num celular/local:");
        String tipo=scanner.nextLine();
        System.out.println("Ingresa el numero:");
        String numero=scanner.nextLine();
        Telefono te1= new Telefono(tipo,numero);
        List<Telefono> telns = Arrays.asList(te1);
        ap_em.setTelefonos(telns);
        parser.agregarEmp(ap_em);
        System.out.println("Tu empleado a sido agregado................");
        parser.contenido();
        System.out.println("¿Deseas eliminar a tu empleado?, teclea si/no:");
        String eliminar=scanner.nextLine();
        if(eliminar.equals("si")){
            parser.borrarEmpleado();
        }
        System.out.println("Actualmente existen estos empleados");
        parser.contenido();

        System.out.println("¿Deseas guardar un respaldo?, teclea si/no:");
        String res=scanner.nextLine();
        if(res.equals("si")){
            parser.guardarEnRespaldo();
        }


        scanner.close();

    }
}