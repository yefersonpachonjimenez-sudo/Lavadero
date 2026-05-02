package org.example;

import org.example.Model.Cliente;
import org.example.Model.RegistroLavado;
import org.example.Model.Servicios;
import org.example.Model.Vehiculos;
import org.example.Util.ConexionBD;
import org.example.dao.*;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Connection connection = ConexionBD.obtenerConexion()) {

            ClienteDAO clienteDAO = new ClienteDAOImpl(connection);
            VehiculosDAO vehiculoDAO = new VehiculosDAOImpl(connection);
            ServiciosDAO servicioDAO = new ServiciosDAOImpl(connection);
            RegistroLavadoDAO registroDAO = new RegistroLavadoDAOImpl(connection);

            Scanner scanner = new Scanner(System.in);
            int opcion;

            do {
                System.out.println("\n===== MENU PRINCIPAL =====");
                System.out.println("1. Cliente");
                System.out.println("2. Vehículos");
                System.out.println("3. Servicios");
                System.out.println("4. Registro de lavado");
                System.out.println("5. Salir");
                System.out.print("Opción: ");

                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        int op;
                        do {
                            System.out.println("\n--- CLIENTES ---");
                            System.out.println("1. Registrar");
                            System.out.println("2. Leer");
                            System.out.println("3. Actualizar");
                            System.out.println("4. Eliminar");
                            System.out.println("5. Listar");
                            System.out.println("6. Salir");
                            System.out.print("Opción: ");

                            op = scanner.nextInt();
                            scanner.nextLine();

                            switch (op) {

                                case 1:
                                    Cliente c = new Cliente();
                                    System.out.print("Nombre: ");
                                    c.setNombre(scanner.nextLine());
                                    System.out.print("Apellido: ");
                                    c.setApellido(scanner.nextLine());
                                    System.out.print("Teléfono: ");
                                    c.setTelefono(scanner.nextLine());
                                    System.out.print("Email: ");
                                    c.setEmail(scanner.nextLine());
                                    System.out.print("Dirección: ");
                                    c.setDirecccion(scanner.nextLine());

                                    clienteDAO.crear(c);
                                    break;

                                case 2:
                                    System.out.print("ID: ");
                                    System.out.println(clienteDAO.leer(scanner.nextInt()));
                                    scanner.nextLine();
                                    break;

                                case 3:
                                    System.out.print("ID: ");
                                    int id = scanner.nextInt();
                                    scanner.nextLine();

                                    Cliente cli = clienteDAO.leer(id);
                                    if (cli != null) {
                                        System.out.print("Nuevo nombre: ");
                                        cli.setNombre(scanner.nextLine());
                                        clienteDAO.actualizar(cli);
                                    }
                                    break;

                                case 4:
                                    System.out.print("ID: ");
                                    clienteDAO.eliminar(scanner.nextInt());
                                    scanner.nextLine();
                                    break;

                                case 5:
                                    clienteDAO.listar().forEach(System.out::println);
                                    break;
                            }

                        } while (op != 6);
                        break;

                    case 2:
                        int op2;
                        do {
                            System.out.println("\n--- VEHÍCULOS ---");
                            System.out.println("1. Registrar");
                            System.out.println("2. Leer");
                            System.out.println("3. Actualizar");
                            System.out.println("4. Eliminar");
                            System.out.println("5. Listar");
                            System.out.println("6. Salir");
                            System.out.print("Opción: ");

                            op2 = scanner.nextInt();
                            scanner.nextLine();

                            switch (op2) {

                                case 1:
                                    System.out.print("ID Cliente: ");
                                    int idCliente = scanner.nextInt();
                                    scanner.nextLine();

                                    if (clienteDAO.leer(idCliente) != null) {
                                        Vehiculos v = new Vehiculos();
                                        v.setClienteID(idCliente);

                                        System.out.print("Marca: ");
                                        v.setMarca(scanner.nextLine());
                                        System.out.print("Modelo: ");
                                        v.setModelo(scanner.nextLine());
                                        System.out.print("Placa: ");
                                        v.setPlaca(scanner.nextLine());
                                        System.out.print("Color: ");
                                        v.setColor(scanner.nextLine());
                                        System.out.print("Tipo: ");
                                        v.setTipo(scanner.nextLine());

                                        vehiculoDAO.crear(v);
                                    } else {
                                        System.out.println("Cliente no existe");
                                    }
                                    break;

                                case 2:
                                    System.out.print("ID Vehículo: ");
                                    System.out.println(vehiculoDAO.leer(scanner.nextInt()));
                                    scanner.nextLine();
                                    break;

                                case 3:
                                    System.out.print("ID Vehículo: ");
                                    int idV = scanner.nextInt();
                                    scanner.nextLine();

                                    Vehiculos vAct = vehiculoDAO.leer(idV);
                                    if (vAct != null) {
                                        System.out.print("Marca: ");
                                        vAct.setMarca(scanner.nextLine());
                                        System.out.print("Modelo: ");
                                        vAct.setModelo(scanner.nextLine());
                                        System.out.print("Placa: ");
                                        vAct.setPlaca(scanner.nextLine());
                                        System.out.print("Color: ");
                                        vAct.setColor(scanner.nextLine());
                                        System.out.print("Tipo: ");
                                        vAct.setTipo(scanner.nextLine());

                                        vehiculoDAO.actualizar(vAct);
                                    }
                                    break;

                                case 4:
                                    System.out.print("ID Vehículo: ");
                                    vehiculoDAO.eliminar(scanner.nextInt());
                                    scanner.nextLine();
                                    break;

                                case 5:
                                    vehiculoDAO.listar().forEach(System.out::println);
                                    break;
                            }

                        } while (op2 != 6);
                        break;

                    case 3:
                        int op3;
                        do {
                            System.out.println("\n--- SERVICIOS ---");
                            System.out.println("1. Registrar");
                            System.out.println("2. Leer");
                            System.out.println("3. Actualizar");
                            System.out.println("4. Eliminar");
                            System.out.println("5. Listar");
                            System.out.println("6. Salir");
                            System.out.print("Opción: ");

                            op3 = scanner.nextInt();
                            scanner.nextLine();

                            switch (op3) {

                                case 1:
                                    Servicios s = new Servicios();
                                    System.out.print("Nombre: ");
                                    s.setNombre(scanner.nextLine());

                                    System.out.print("Precio: ");
                                    s.setPrecio(scanner.nextDouble());
                                    scanner.nextLine();

                                    servicioDAO.crear(s);
                                    break;

                                case 2:
                                    System.out.print("ID: ");
                                    System.out.println(servicioDAO.leer(scanner.nextInt()));
                                    scanner.nextLine();
                                    break;

                                case 3:
                                    System.out.print("ID: ");
                                    int idS = scanner.nextInt();
                                    scanner.nextLine();

                                    Servicios sAct = servicioDAO.leer(idS);
                                    if (sAct != null) {
                                        System.out.print("Nuevo nombre: ");
                                        sAct.setNombre(scanner.nextLine());
                                        System.out.print("Nuevo precio: ");
                                        sAct.setPrecio(scanner.nextDouble());
                                        scanner.nextLine();

                                        servicioDAO.actualizar(sAct);
                                    }
                                    break;

                                case 4:
                                    System.out.print("ID: ");
                                    servicioDAO.eliminar(scanner.nextInt());
                                    scanner.nextLine();
                                    break;

                                case 5:
                                    servicioDAO.listar().forEach(System.out::println);
                                    break;
                            }

                        } while (op3 != 6);
                        break;

                    // ================= REGISTRO LAVADO =================
                    case 4:
                        int op4;
                        do {
                            System.out.println("\n--- REGISTROS ---");
                            System.out.println("1. Registrar");
                            System.out.println("2. Listar");
                            System.out.println("3. Salir");
                            System.out.print("Opción: ");

                            op4 = scanner.nextInt();
                            scanner.nextLine();

                            switch (op4) {

                                case 1:
                                    System.out.print("ID Vehículo: ");
                                    int idVehiculo = scanner.nextInt();

                                    System.out.print("ID Servicio: ");
                                    int idServicio = scanner.nextInt();
                                    scanner.nextLine();

                                    if (vehiculoDAO.leer(idVehiculo) != null &&
                                            servicioDAO.leer(idServicio) != null) {

                                        RegistroLavado r = new RegistroLavado();
                                        r.setVehiculoID(idVehiculo);
                                        r.setServicioID(idServicio);

                                        System.out.print("Fecha (YYYY-MM-DD): ");
                                        r.setFechaLavado(Date.valueOf(scanner.nextLine()));

                                        System.out.print("Hora inicio (HH:MM:SS): ");
                                        r.setHoraInicio(Time.valueOf(scanner.nextLine()));

                                        System.out.print("Hora fin (HH:MM:SS): ");
                                        r.setHoraFin(Time.valueOf(scanner.nextLine()));

                                        System.out.print("Precio total: ");
                                        r.setPrecioTotal(scanner.nextDouble());
                                        scanner.nextLine();

                                        registroDAO.crear(r);
                                    } else {
                                        System.out.println("Datos inválidos");
                                    }
                                    break;

                                case 2:
                                    registroDAO.listar().forEach(System.out::println);
                                    break;
                            }

                        } while (op4 != 3);
                        break;
                }

            } while (opcion != 5);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}