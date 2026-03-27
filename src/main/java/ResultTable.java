

import java.util.HashMap;

public class ResultTable {
    private final HashMap<Integer, Integer> map = new HashMap<>();

    public synchronized void putDigit(int position, int digit) {
        map.put(position, digit);
    }

    public synchronized int getDigit(int position) {
        Integer v = map.get(position);
        if (v == null) throw new IllegalStateException("Missing digit at position " + position);
        return v;
    }
}