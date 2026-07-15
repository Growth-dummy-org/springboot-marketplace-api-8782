package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 3). */
public final class MarketplaceStats {

    private MarketplaceStats() {
    }

    public static int count(List<Marketplace> items) {
        return items == null ? 0 : items.size();
    }
}
