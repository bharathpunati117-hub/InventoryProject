package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class ClientDemo implements CommandLineRunner {

    @Autowired
    private InventoryRepository repo;

    @Override
    public void run(String... args) throws Exception {
        // Insert record
        Inventory inv = new Inventory();
        inv.setName("Laptop");
        inv.setDescription("Dell Inspiron 15");
        inv.setDate(new Date());
        inv.setStatus("Available");
        repo.save(inv);
        System.out.println("Inserted ID: " + inv.getId());

        // Delete record by ID (example: 1)
//        repo.deleteById(1);
//        System.out.println("Deleted record with ID 1");
    }
}
