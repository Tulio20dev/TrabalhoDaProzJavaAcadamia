package org.gabriel;

import org.gabriel.modelos.AdiministradorModelo;
import org.gabriel.repositorio.AdiministradorCRUDRepositorio;
import org.gabriel.repositorio.ConexaoRepositorio;
import org.gabriel.servicos.CadastraAdiministradorServico;
import org.gabriel.telas.InicialTela;

import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws InterruptedException, NoSuchAlgorithmException {

        AdiministradorCRUDRepositorio adiministradorCRUDRepositorio = new AdiministradorCRUDRepositorio();
        CadastraAdiministradorServico cadastraAdiministradorServico = new CadastraAdiministradorServico(adiministradorCRUDRepositorio);
         

        Scanner s = new Scanner(System.in);
        InicialTela.exibir(s);


    }
}