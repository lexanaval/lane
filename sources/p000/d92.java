package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d92 {

    /* JADX INFO: renamed from: a */
    public boolean f5693a;

    /* JADX INFO: renamed from: b */
    public final Object f5694b;

    /* JADX INFO: renamed from: c */
    public Object f5695c;

    /* JADX INFO: renamed from: d */
    public Object f5696d;

    public d92() {
        this.f5694b = new Object();
        this.f5695c = new ArrayList();
        this.f5696d = new ArrayList();
        this.f5693a = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m2279a(boolean z) {
        h92 h92Var = (h92) this.f5696d;
        synchronized (h92Var.f12389p) {
            if (this.f5693a) {
                throw new IllegalStateException("editor is closed");
            }
            if (z14.m12812k(((e92) this.f5694b).f7353g, this)) {
                h92Var.m4458f(this, z);
            }
            this.f5693a = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final hz5 m2280b(int i) {
        hz5 hz5Var;
        h92 h92Var = (h92) this.f5696d;
        synchronized (h92Var.f12389p) {
            if (this.f5693a) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.f5695c)[i] = true;
            Object obj = ((e92) this.f5694b).f7350d.get(i);
            e65.m2794s(h92Var.f12398y, (hz5) obj);
            hz5Var = (hz5) obj;
        }
        return hz5Var;
    }

    public d92(ih4 ih4Var, vm8 vm8Var, sv6 sv6Var) {
        this.f5694b = ih4Var;
        this.f5695c = vm8Var;
        this.f5696d = sv6Var;
        this.f5693a = true;
    }

    public d92(h92 h92Var, e92 e92Var) {
        this.f5696d = h92Var;
        this.f5694b = e92Var;
        this.f5695c = new boolean[2];
    }
}
