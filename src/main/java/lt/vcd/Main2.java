package lt.vcd;

import java.sql.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main2 {
    static private Scanner in;
    static private Connection conn;


    private static void rodytiProdukta() throws SQLException {
        ResultSet rs= conn.prepareStatement("SELECT * FROM products").executeQuery();

        while (rs.next()) {
            System.out.print(rs.getInt("product_id") + "\t");
            System.out.print(rs.getString("name") + "\t");
            System.out.print(rs.getString("price") + "\t");
            System.out.println(rs.getString("count"));
        }
    }

    private static void pridetiProdukta() throws SQLException {
        System.out.print("Iveskite pavadinima: ");
        String name=in.next();
        System.out.print("Iveskite kaina: ");
        String price=in.next();
        System.out.print("Iveskite kieki: ");
        String count=in.next();
        PreparedStatement ps=conn.prepareStatement("INSERT INTO products (name, price, count) VALUES (?, ?, ?) ");
        ps.setString(1, name);
        ps.setString(2, price);
        ps.setString(3, count);
        ps.executeUpdate();
    }


    private static void atnaujintiProdukta() throws SQLException {
        System.out.print("Iveskite produkto id: ");
        int product_id = in.nextInt();

        in.nextLine();

        System.out.print("Iveskite nauja pavadinima: ");
        String name = in.nextLine();

        System.out.print("Iveskite nauja kaina: ");
        double price = in.nextDouble();

        System.out.print("Iveskite nauja kieki: ");
        int count = in.nextInt();

        PreparedStatement ps = conn.prepareStatement("UPDATE products SET name = ?, price = ?, count = ? WHERE product_id = ?");

        ps.setString(1, name);
        ps.setDouble(2, price);
        ps.setInt(3, count);
        ps.setInt(4, product_id);

        int rowsUpdated = ps.executeUpdate();

        if (rowsUpdated > 0) {
            System.out.println("Produktas sekmingai atnaujintas");
        } else {
            System.out.println("Produktas su tokiu ID nerastas.");
        }

        ps.close();
    }



    private static void istrintiProdukta() throws SQLException {
        System.out.print("Iveskite produkto id: ");
        int product_id = in.nextInt();

        PreparedStatement ps = conn.prepareStatement("DELETE FROM products WHERE product_id = ?");

        ps.setInt(1, product_id);

        int rowsDeleted = ps.executeUpdate();

        if (rowsDeleted > 0) {
            System.out.println("Produktas sekmingai istrintas");
        } else {
            System.out.println("Produktas su tokiu ID nerastas.");
        }

        ps.close();
    }



    static void main() {

        String connURL="jdbc:mysql://localhost:3306/product_db?serverTimezone=UTC";
        in=new Scanner(System.in);
        try {
            conn=DriverManager.getConnection(connURL, "javaDB", "LabasRytas+");
            System.out.println("Sėkmingai prisijungėme prie DB");

            while (true) {
                System.out.println("\n-------------------");
                System.out.println("1. Isvesti produktus");
                System.out.println("2. Prideti produkta");
                System.out.println("3. Atnaujinti produkta");
                System.out.println("4. Istrinti produkta");
                System.out.println("5. Iseiti is programos");
                System.out.print("Pasirinkite ka norite daryti (1-5): ");
                int pasirinkimas = in.nextInt();
                switch (pasirinkimas) {
                    case 1:
                        rodytiProdukta();
                        break;
                    case 2:
                        pridetiProdukta();
                        break;
                    case 3:
                        atnaujintiProdukta();
                        break;
                    case 4:
                        istrintiProdukta();
                        break;
                    case 5:
                        return;
                }
            }


        } catch (SQLException e) {
            System.out.println(e);
        }

    }
}