package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cy3 {

    /* JADX INFO: renamed from: a */
    public final kf5 f5262a = new kf5(0, new by3[16]);

    /* JADX INFO: renamed from: b */
    public final ky5 f5263b = i15.m4847q(Boolean.FALSE);

    /* JADX INFO: renamed from: c */
    public long f5264c = Long.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    public final ky5 f5265d = i15.m4847q(Boolean.TRUE);

    /* JADX INFO: renamed from: a */
    public final void m2163a(int i, k93 k93Var) {
        k93Var.m6067d0(-318043801);
        int i2 = (k93Var.m6074h(this) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            if (((Boolean) this.f5265d.getValue()).booleanValue() || ((Boolean) this.f5263b.getValue()).booleanValue()) {
                k93Var.m6065c0(-144841960);
                boolean zM6074h = k93Var.m6074h(this);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6074h || objM6051Q2 == c0769up) {
                    objM6051Q2 = new zs0(ef5Var, this, (nn1) null, (byte) 5);
                    k93Var.m6083l0(objM6051Q2);
                }
                ni0.m7556k((m83) objM6051Q2, k93Var, this);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-143455237);
                k93Var.m6090p(false);
            }
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pt3(this, i, (byte) 4);
        }
    }
}
