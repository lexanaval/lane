package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jy7 implements uy7 {

    /* JADX INFO: renamed from: k */
    public static final d65 f17009k = new d65(new ww7((byte) 3), new sw7((byte) 11), (byte) 25);

    /* JADX INFO: renamed from: a */
    public final hy5 f17010a;

    /* JADX INFO: renamed from: g */
    public float f17016g;

    /* JADX INFO: renamed from: b */
    public final hy5 f17011b = new hy5(0);

    /* JADX INFO: renamed from: c */
    public final hy5 f17012c = new hy5(0);

    /* JADX INFO: renamed from: d */
    public final ky5 f17013d = i15.m4847q(Boolean.FALSE);

    /* JADX INFO: renamed from: e */
    public final ee5 f17014e = new ee5();

    /* JADX INFO: renamed from: f */
    public final hy5 f17015f = new hy5(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: h */
    public final i22 f17017h = new i22(new ae1(this, (byte) 3));

    /* JADX INFO: renamed from: i */
    public final q42 f17018i = ae8.m271b(new g50(this, (byte) 7));

    /* JADX INFO: renamed from: j */
    public final q42 f17019j = ae8.m271b(new g50(this, (byte) 8));

    public jy7(int i) {
        this.f17010a = new hy5(i);
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: a */
    public final boolean mo2590a() {
        return this.f17017h.mo2590a();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: b */
    public final Object mo2591b(nf5 nf5Var, m83 m83Var, nn1 nn1Var) {
        Object objMo2591b = this.f17017h.mo2591b(nf5Var, m83Var, nn1Var);
        return objMo2591b == ap1.f1423i ? objMo2591b : dc9.f5870a;
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: c */
    public final boolean mo2592c() {
        return ((Boolean) this.f17019j.getValue()).booleanValue();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: d */
    public final boolean mo2593d() {
        return ((Boolean) this.f17018i.getValue()).booleanValue();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: e */
    public final float mo2594e(float f) {
        return this.f17017h.mo2594e(f);
    }

    /* JADX INFO: renamed from: f */
    public final void m5900f(int i) {
        hy5 hy5Var = this.f17010a;
        this.f17015f.m4728i(i);
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            if (hy5Var.m4727h() > i) {
                hy5Var.m4728i(i);
            }
        } finally {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
        }
    }
}
