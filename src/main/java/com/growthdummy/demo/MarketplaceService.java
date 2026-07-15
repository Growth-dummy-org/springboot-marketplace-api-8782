package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MarketplaceService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Marketplace> items = new ArrayList<>();
    private long seq = 0;

    public List<Marketplace> findAll() {
        return items;
    }

    public Marketplace create(String name) {
        Marketplace item = new Marketplace(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Marketplace item) {
        System.out.println("created marketplace " + item.getId());
    }
}
