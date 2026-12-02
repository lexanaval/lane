package p000;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q64 {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f28427a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static final String m8660a(p91 p91Var) {
        p91Var.getClass();
        ConcurrentHashMap concurrentHashMap = f28427a;
        String str = (String) concurrentHashMap.get(p91Var);
        if (str != null) {
            return str;
        }
        String name = a25.m59m(p91Var).getName();
        concurrentHashMap.put(p91Var, name);
        return name;
    }
}
