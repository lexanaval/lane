package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gk9 {

    /* JADX INFO: renamed from: a */
    public final hk9 f11436a = new hk9();

    /* JADX INFO: renamed from: p */
    public final void m4133p(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        hk9 hk9Var = this.f11436a;
        if (hk9Var.f12957d) {
            hk9.m4591a(autoCloseable);
            return;
        }
        synchronized (hk9Var.f12954a) {
            autoCloseable2 = (AutoCloseable) hk9Var.f12955b.put(str, autoCloseable);
        }
        hk9.m4591a(autoCloseable2);
    }

    /* JADX INFO: renamed from: q */
    public final void m4134q() {
        hk9 hk9Var = this.f11436a;
        if (!hk9Var.f12957d) {
            hk9Var.f12957d = true;
            synchronized (hk9Var.f12954a) {
                Iterator it = hk9Var.f12955b.values().iterator();
                while (it.hasNext()) {
                    hk9.m4591a((AutoCloseable) it.next());
                }
                Iterator it2 = hk9Var.f12956c.iterator();
                while (it2.hasNext()) {
                    hk9.m4591a((AutoCloseable) it2.next());
                }
                hk9Var.f12956c.clear();
            }
        }
        mo319s();
    }

    /* JADX INFO: renamed from: r */
    public final AutoCloseable m4135r(String str) {
        AutoCloseable autoCloseable;
        hk9 hk9Var = this.f11436a;
        synchronized (hk9Var.f12954a) {
            autoCloseable = (AutoCloseable) hk9Var.f12955b.get(str);
        }
        return autoCloseable;
    }

    /* JADX INFO: renamed from: s */
    public void mo319s() {
    }
}
