package com.tienda;

import com.tienda.dao.BicicletaDAO;

public class Main {
    public static void main(String[] args) {

        BicicletaDAO dao = new BicicletaDAO();

        dao.insertar("B003", "Specialized", "Turbo X", "Urbana", 4500000, 3);

        System.exit(0);
    }
}