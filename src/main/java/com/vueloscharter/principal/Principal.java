package com.vueloscharter.principal;

import com.vueloscharter.dao.ClienteDAO;

public class Principal {

    public static void main(String[] args) {

        ClienteDAO clienteDAO = new ClienteDAO();

        clienteDAO.eliminarCliente(2);

    }

}
