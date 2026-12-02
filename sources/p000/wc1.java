package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wc1 {

    /* JADX INFO: renamed from: a */
    public static final xc1 f38507a = new xc1(r00.f29642c, fv7.f10117v);

    /* JADX INFO: renamed from: a */
    public static final xc1 m11457a(b00 b00Var, kx0 kx0Var, k93 k93Var, int i) {
        if (z14.m12812k(b00Var, r00.f29642c) && kx0Var.equals(fv7.f10117v)) {
            k93Var.m6065c0(-1446604504);
            k93Var.m6090p(false);
            return f38507a;
        }
        k93Var.m6065c0(-1446550657);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && k93Var.m6070f(b00Var)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !k93Var.m6070f(kx0Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objM6051Q = k93Var.m6051Q();
        if (z3 || objM6051Q == ti1.f33974a) {
            objM6051Q = new xc1(b00Var, kx0Var);
            k93Var.m6083l0(objM6051Q);
        }
        xc1 xc1Var = (xc1) objM6051Q;
        k93Var.m6090p(false);
        return xc1Var;
    }
}
