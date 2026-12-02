package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h01 extends nb5 implements zz0, zd4 {

    /* JADX INFO: renamed from: w */
    public hm1 f11981w;

    /* JADX INFO: renamed from: x */
    public boolean f11982x;

    /* JADX INFO: renamed from: n1 */
    public static final uj7 m4342n1(h01 h01Var, im5 im5Var, C0058bh c0058bh) {
        uj7 uj7Var;
        if (h01Var.f23514v && h01Var.f11982x) {
            im5 im5VarM11354Q = C0823w5.m11354Q(h01Var);
            if (!im5Var.mo5175j1().f23514v) {
                im5Var = null;
            }
            if (im5Var != null && (uj7Var = (uj7) c0058bh.mo240b()) != null) {
                return uj7Var.m10739m(im5VarM11354Q.mo635N(im5Var, false).m10734h());
            }
        }
        return null;
    }

    @Override // p000.zz0
    /* JADX INFO: renamed from: A0 */
    public final Object mo3541A0(im5 im5Var, C0058bh c0058bh, pn1 pn1Var) {
        Object objM5370t = iz1.m5370t(new g01(this, im5Var, c0058bh, new C0053bc(this, im5Var, c0058bh, (byte) 17), null), pn1Var);
        return objM5370t == ap1.f1423i ? objM5370t : dc9.f5870a;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.zd4
    /* JADX INFO: renamed from: r */
    public final void mo2458r(be4 be4Var) {
        this.f11982x = true;
    }
}
