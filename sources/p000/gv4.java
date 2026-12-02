package p000;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gv4 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f11848a;

    public gv4(bl5 bl5Var) {
        Map map = bl5Var.f2916a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), xb1.m12042V0((Collection) entry.getValue()));
        }
        this.f11848a = linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public final void m4301a(String str) {
        String lowerCase = "Cache-Control".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        this.f11848a.put(lowerCase, zl5.m13010J(str));
    }

    public gv4() {
        this.f11848a = new LinkedHashMap(0, 0.75f, true);
    }
}
