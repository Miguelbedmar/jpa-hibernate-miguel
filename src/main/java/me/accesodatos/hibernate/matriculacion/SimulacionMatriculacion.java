/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesodatos.hibernate.matriculacion;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;
import me.accesodatos.hibernate.modelo.Alumno;
import me.accesodatos.hibernate.modelo.Modulo;

/**
 *
 * @author fperez
 */
public class SimulacionMatriculacion {
    
    private static final int MAX_MATRICULACIONE =5;
        
    public static void simulacionMatriculacion(String nombre_pu) {
        MatriculacionServicio ms = new MatriculacionServicio(nombre_pu);
        
        List <Alumno> alumnos = obtenerAlumnosDisponibles(MAX_MATRICULACIONE, nombre_pu);
        List <Modulo> modulos = obtenerModulosDisponibles(MAX_MATRICULACIONE, nombre_pu);
        
        System.out.println("=".repeat(20)+" INICIANDO SIMULACION DE MATRICULACION"+"=".repeat(20));
     
            
            if(alumnos.isEmpty() || modulos.isEmpty()){
                System.err.println("Aviso : No se han encontrado  alumnos o  modulos en la BD ");
                return;
                
            }
            int insertaTotal = Math.min(MAX_MATRICULACIONE, alumnos.size());
            System.out.println("=".repeat(5)+" INICIANDO SIMULACION DE MATRICULACION"+"=".repeat(5));
            
            for ( int i=0;i<insertaTotal;i++){
                Alumno alumno = alumnos.get(i);
                Modulo modulo = modulos.get(i % modulos.size());
                
                ms.matriculacion(modulo, alumno);
                System.out.printf("[%d/%d] Matriculado : %s %s en el modulo %s (%s)%n",
                        i+1,insertaTotal,
                        alumno.getNombre(),alumno.getApellidos(),
                        modulo.getCodModulo(),modulo.getNombreModulo()
                        );
            
            }
            
            
        
        System.out.println("-".repeat(5)+"Fin de la simulacion. Total de registros : " +insertaTotal+"-".repeat(5));
    }
    
    
   public static List<Alumno> obtenerAlumnosDisponibles(int limite,String nombre_pu) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(nombre_pu);
             EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT a FROM Alumno a", Alumno.class)
                     .setMaxResults(limite)
                     .getResultList();
        }
    }
    public static List<Modulo> obtenerModulosDisponibles(int limite,String nombre_pu) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(nombre_pu);
             EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT m FROM Modulo m", Modulo.class)
                     .setMaxResults(limite)
                     .getResultList();
        }
    }
}
