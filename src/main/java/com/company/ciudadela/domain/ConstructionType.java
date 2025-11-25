package com.company.ciudadela.domain;

import java.util.Map;
import java.util.EnumMap;

public enum ConstructionType {
    CASA(3, map(100, 50, 90, 20, 100)),
    LAGO(2, map(50, 60, 80, 10, 20)),
    CANCHA_FUTBOL(1, map(20, 20, 20, 20, 20)),
    EDIFICIO(6, map(200, 100, 180, 40, 200)),
    GIMNASIO(2, map(50, 25, 45, 10, 50));

    private final int durationDays;
    private final Map<MaterialType, Integer> requirements;

    ConstructionType(int durationDays, Map<MaterialType, Integer> requirements) {
        this.durationDays = durationDays;
        this.requirements = requirements;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public Map<MaterialType, Integer> getRequirements() {
        return requirements;
    }

    private static Map<MaterialType, Integer> map(int ce, int gr, int ar, int ma, int ad) {
        Map<MaterialType, Integer> m = new EnumMap<>(MaterialType.class);
        m.put(MaterialType.CE, ce);
        m.put(MaterialType.GR, gr);
        m.put(MaterialType.AR, ar);
        m.put(MaterialType.MA, ma);
        m.put(MaterialType.AD, ad);
        return m;
    }
}
