package p000;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class er2 implements cn8, rb7 {

    /* JADX INFO: renamed from: a */
    public final HashMap f8256a;

    /* JADX INFO: renamed from: b */
    public ArrayDeque f8257b;

    public er2() {
        mb9 mb9Var = mb9.f21164i;
        this.f8256a = new HashMap();
        this.f8257b = new ArrayDeque();
    }

    /* JADX INFO: renamed from: a */
    public final void m3147a(bf2 bf2Var) {
        mb9 mb9Var = mb9.f21164i;
        synchronized (this) {
            if (!this.f8256a.containsKey(l14.class)) {
                this.f8256a.put(l14.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f8256a.get(l14.class)).put(bf2Var, mb9Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m3148b(bf2 bf2Var) {
        bf2Var.getClass();
        if (this.f8256a.containsKey(l14.class)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f8256a.get(l14.class);
            concurrentHashMap.remove(bf2Var);
            if (concurrentHashMap.isEmpty()) {
                this.f8256a.remove(l14.class);
            }
        }
    }
}
