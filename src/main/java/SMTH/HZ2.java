package SMTH;

import org.springframework.stereotype.Component;

@Component
public class HZ2 {

    private final HZ hz;

    public HZ2(HZ hz) {
        this.hz = hz;
    }

    public void gethz() {
        hz.prin();
    }
}