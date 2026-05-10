package com.btkbank.xmlgenerator;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

public class Main {

    public static void main(String[] args) {
        try {
            String xmlPath = "clients.xml";

            // 1️⃣ Fetch clients from the database
            List<Client> clientsList = readClientsFromDB();

            if (clientsList.isEmpty()) {
                System.out.println("⚠️ Aucun client trouvé dans la base de données !");
                return;
            }

            // 2️⃣ Wrap clients into Clients object
            Clients clients = new Clients(clientsList);

            // 3️⃣ Generate XML
            JAXBContext context = JAXBContext.newInstance(Clients.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            marshaller.marshal(clients, new File(xmlPath));

            System.out.println("✅ Clients XML créé avec succès depuis la base de données !");

            // 4️⃣ Send email with XML attachment
            EmailSender.sendEmailWithAttachment(xmlPath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Method to fetch clients from MySQL database
    public static List<Client> readClientsFromDB() {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT id, name, email FROM client";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                clients.add(new Client(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return clients;
    }
}
