package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ci4 implements bi4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ l12 f4361a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f4362b;

    public ci4(l12 l12Var, boolean z) {
        this.f4361a = l12Var;
        this.f4362b = z;
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: a */
    public final int mo1175a() {
        l12 l12Var = this.f4361a;
        return (int) (l12Var.m2601m().f34777e == bv5.f3294i ? l12Var.m2601m().m10422i() & 4294967295L : l12Var.m2601m().m10422i() >> 32);
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: b */
    public final float mo1176b() {
        return bv4.m1346n(this.f4361a);
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: c */
    public final int mo1177c() {
        l12 l12Var = this.f4361a;
        return (-l12Var.m2601m().f34778f) + l12Var.m2601m().f34776d;
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: d */
    public final float mo1178d() {
        l12 l12Var = this.f4361a;
        return fx5.m3709a(l12Var.m2601m(), l12Var.mo2602n());
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: e */
    public final ub1 mo1179e() {
        boolean z = this.f4362b;
        l12 l12Var = this.f4361a;
        return z ? new ub1(l12Var.mo2602n(), 1) : new ub1(1, l12Var.mo2602n());
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: f */
    public final Object mo1180f(int i, hi4 hi4Var) {
        l12 l12Var = this.f4361a;
        l12Var.getClass();
        Object objMo2591b = l12Var.mo2591b(nf5.f23753i, new cx5(l12Var, i, null, (byte) 0), hi4Var);
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (objMo2591b != ap1Var) {
            objMo2591b = dc9Var;
        }
        return objMo2591b == ap1Var ? objMo2591b : dc9Var;
    }
}
