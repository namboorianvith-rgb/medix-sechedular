package org.scheduler;

import org.models.Patient;
import java.util.*;

public class PriorityQueueManager {
    private final Queue<Patient> critical = new LinkedList<>();
    private final Queue<Patient> serious  = new LinkedList<>();
    private final Queue<Patient> stable   = new LinkedList<>();

    public void addPatient(Patient p) {
        switch (p.getSeverity()) {
            case "Critical" -> critical.add(p);
            case "Serious"  -> serious.add(p);
            case "Stable"   -> stable.add(p);
        }
    }

    public Map<String, List<Patient>> getAllQueues() {
        Map<String, List<Patient>> map = new LinkedHashMap<>();
        map.put("Critical", new ArrayList<>(critical));
        map.put("Serious", new ArrayList<>(serious));
        map.put("Stable",  new ArrayList<>(stable));
        return map;
    }

    // Aging simulation: promotes patients every few cycles
    public void applyAging() {
        promoteIfEligible(serious, critical);
        promoteIfEligible(stable, serious);
    }

    private void promoteIfEligible(Queue<Patient> from, Queue<Patient> to) {
        Iterator<Patient> it = from.iterator();
        List<Patient> promote = new ArrayList<>();
        while (it.hasNext()) {
            Patient p = it.next();
            p.increaseWait();
            if (p.getWaitTime() >= 3) promote.add(p);
        }
        from.removeAll(promote);
        to.addAll(promote);
    }
}
