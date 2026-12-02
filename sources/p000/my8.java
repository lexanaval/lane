package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class my8 extends nb5 implements ke4 {

    /* JADX INFO: renamed from: A */
    public C0585pr f23011A;

    /* JADX INFO: renamed from: B */
    public C0585pr f23012B;

    /* JADX INFO: renamed from: C */
    public float f23013C;

    /* JADX INFO: renamed from: D */
    public float f23014D;

    /* JADX INFO: renamed from: w */
    public ee5 f23015w;

    /* JADX INFO: renamed from: x */
    public boolean f23016x;

    /* JADX INFO: renamed from: y */
    public tf8 f23017y;

    /* JADX INFO: renamed from: z */
    public boolean f23018z;

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:37:0x008d  */
    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        float f;
        float f2 = vv6.f37642Y;
        boolean z = (o15Var.mo27a(nl1.m7603h(j)) == 0 || o15Var.mo29q(nl1.m7602g(j)) == 0) ? false : true;
        if (this.f23018z) {
            f = vv6.f37635R;
        } else {
            f = (z || this.f23016x) ? mp8.f22604a : mp8.f22605b;
        }
        float fMo859r0 = u15Var.mo859r0(f);
        C0585pr c0585pr = this.f23012B;
        int iFloatValue = (int) (c0585pr != null ? ((Number) c0585pr.m8478e()).floatValue() : fMo859r0);
        boolean z2 = iFloatValue >= 0;
        if (!(z2 & z2)) {
            uy3.m10832a("width and height must be >= 0");
        }
        l36 l36VarMo30s = o15Var.mo30s(ol1.m8078h(iFloatValue, iFloatValue, iFloatValue, iFloatValue));
        float fMo859r1 = u15Var.mo859r0((mp8.f22607d - u15Var.mo858e0(fMo859r0)) / 2.0f);
        float fMo859r2 = u15Var.mo859r0((mp8.f22606c - mp8.f22604a) - mp8.f22608e);
        if (this.f23018z) {
            boolean z3 = this.f23016x;
            if (z3) {
                fMo859r1 = fMo859r2 - u15Var.mo859r0(f2);
            } else if (!z3) {
                fMo859r1 = u15Var.mo859r0(f2);
            } else if (this.f23016x) {
                fMo859r1 = fMo859r2;
            }
        } else if (this.f23016x) {
            fMo859r1 = fMo859r2;
        }
        C0585pr c0585pr2 = this.f23012B;
        if (!z14.m12811j(c0585pr2 != null ? (Float) c0585pr2.f27704e.getValue() : null, fMo859r0)) {
            e65.m2776G(m7465b1(), null, null, new ky8(this, fMo859r0, null, (byte) 0), 3);
        }
        C0585pr c0585pr3 = this.f23011A;
        if (!z14.m12811j(c0585pr3 != null ? (Float) c0585pr3.f27704e.getValue() : null, fMo859r1)) {
            e65.m2776G(m7465b1(), null, null, new ky8(this, fMo859r1, null, (byte) 1), 3);
        }
        if (Float.isNaN(this.f23014D) && Float.isNaN(this.f23013C)) {
            this.f23014D = fMo859r0;
            this.f23013C = fMo859r1;
        }
        return u15Var.mo7507T(iFloatValue, iFloatValue, xn2.f40641i, new C0578pk(l36VarMo30s, this, fMo859r1, (byte) 8));
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        e65.m2776G(m7465b1(), null, null, new ly8(this, null, (byte) 0), 3);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: h1 */
    public final void mo3223h1() {
        this.f23011A = null;
        this.f23012B = null;
        this.f23014D = Float.NaN;
        this.f23013C = Float.NaN;
    }
}
