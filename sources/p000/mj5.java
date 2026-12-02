package p000;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mj5 {

    /* JADX INFO: renamed from: a */
    public cr4 f22316a;

    /* JADX INFO: renamed from: b */
    public boolean f22317b;

    /* JADX INFO: renamed from: c */
    public s58 f22318c;

    /* JADX INFO: renamed from: a */
    public abstract void mo7204a();

    /* JADX INFO: renamed from: b */
    public abstract void mo7205b();

    /* JADX INFO: renamed from: c */
    public abstract void mo7206c(kj5 kj5Var);

    /* JADX INFO: renamed from: d */
    public abstract void mo7207d(kj5 kj5Var);

    /* JADX INFO: renamed from: e */
    public final void m7208e() {
        s58 s58Var = this.f22318c;
        if (s58Var == null || !((LinkedHashSet) s58Var.f31637l).remove(this)) {
            return;
        }
        pj5 pj5Var = (pj5) s58Var.f31636k;
        if (equals(pj5Var.f27378f)) {
            if (pj5Var.f27379g == -1) {
                mo7204a();
            }
            pj5Var.f27378f = null;
            pj5Var.f27379g = 0;
            pj5Var.f27380h = null;
        }
        pj5Var.f27376d.remove(this);
        pj5Var.f27377e.remove(this);
        this.f22318c = null;
        pj5Var.m8437b();
    }

    /* JADX INFO: renamed from: f */
    public final void m7209f(boolean z) {
        if (this.f22317b != z) {
            this.f22317b = z;
            s58 s58Var = this.f22318c;
            if (s58Var != null) {
                ((pj5) s58Var.f31636k).m8437b();
            }
        }
    }
}
