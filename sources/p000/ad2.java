package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ad2 extends nb5 implements ke4 {

    /* JADX INFO: renamed from: w */
    public C0723tg f560w;

    /* JADX INFO: renamed from: x */
    public m83 f561x;

    /* JADX INFO: renamed from: y */
    public bv5 f562y;

    /* JADX INFO: renamed from: z */
    public boolean f563z;

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        Object objM12061l0;
        l36 l36VarMo30s = o15Var.mo30s(j);
        boolean z = true;
        if (!u15Var.mo1151o0() || !this.f563z) {
            ox5 ox5Var = (ox5) this.f561x.mo5o(new x04((((long) l36VarMo30s.f19043i) << 32) | (((long) l36VarMo30s.f19044j) & 4294967295L)), new nl1(j));
            i02 i02Var = (i02) ox5Var.f26456i;
            Object obj = ox5Var.f26457j;
            if (!i02Var.m4810c(obj) && (objM12061l0 = xb1.m12061l0(0, i02Var.f13570a)) != null) {
                obj = objM12061l0;
            }
            this.f560w.m10302f(i02Var, obj);
            this.f563z = true;
        }
        if (!u15Var.mo1151o0() && !this.f563z) {
            z = false;
        }
        this.f563z = z;
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0643ra((Object) u15Var, (Object) this, (Object) l36VarMo30s, (byte) 19));
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        this.f563z = false;
    }
}
