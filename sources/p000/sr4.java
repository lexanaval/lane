package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sr4 extends fe5 {

    /* JADX INFO: renamed from: l */
    public final sz9 f32763l;

    /* JADX INFO: renamed from: m */
    public mn4 f32764m;

    /* JADX INFO: renamed from: n */
    public xa1 f32765n;

    public sr4(sz9 sz9Var) {
        this.f32763l = sz9Var;
        if (sz9Var.f33144a == null) {
            sz9Var.f33144a = this;
        } else {
            fr2.m3619r("There is already a listener registered");
            throw null;
        }
    }

    @Override // p000.fe5
    /* JADX INFO: renamed from: e */
    public final void mo3475e() {
        sz9 sz9Var = this.f32763l;
        sz9Var.f33145b = true;
        sz9Var.f33147d = false;
        sz9Var.f33146c = false;
        sz9Var.f33152i.drainPermits();
        sz9Var.m9971d();
    }

    @Override // p000.fe5
    /* JADX INFO: renamed from: f */
    public final void mo3476f() {
        this.f32763l.f33145b = false;
    }

    @Override // p000.fe5
    /* JADX INFO: renamed from: g */
    public final void mo3477g(hp5 hp5Var) {
        super.mo3477g(hp5Var);
        this.f32764m = null;
        this.f32765n = null;
    }

    /* JADX INFO: renamed from: i */
    public final void m9918i() {
        mn4 mn4Var = this.f32764m;
        xa1 xa1Var = this.f32765n;
        if (mn4Var == null || xa1Var == null) {
            return;
        }
        super.mo3477g(xa1Var);
        m3474d(mn4Var, xa1Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.f32763l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
