package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xq3 extends lx5 {

    /* JADX INFO: renamed from: n */
    public final oq3 f40769n;

    public xq3(oq3 oq3Var) {
        this.f40769n = oq3Var;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: i */
    public final long mo713i() {
        oq3 oq3Var = this.f40769n;
        int iMo3994b = oq3Var.mo3994b();
        float f = iMo3994b > 0 ? iMo3994b : Float.NaN;
        int iMo3993a = oq3Var.mo3993a();
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(iMo3993a > 0 ? iMo3993a : Float.NaN)) & 4294967295L);
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: j */
    public final void mo714j(md2 md2Var) {
        oq3 oq3Var = this.f40769n;
        int iMo3994b = oq3Var.mo3994b();
        float fIntBitsToFloat = iMo3994b > 0 ? Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) / iMo3994b : 1.0f;
        int iMo3993a = oq3Var.mo3993a();
        float fIntBitsToFloat2 = iMo3993a > 0 ? Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) / iMo3993a : 1.0f;
        oa1 oa1VarMo194y0 = md2Var.mo194y0();
        long jM7889E = oa1VarMo194y0.m7889E();
        oa1VarMo194y0.m7923v().mo9341i();
        try {
            ((ct7) oa1VarMo194y0.f25076j).m2128u(0L, fIntBitsToFloat, fIntBitsToFloat2);
            oq3Var.mo3996d(AbstractC0762ui.m10714b(md2Var.mo194y0().m7923v()));
        } finally {
            ov6.m8194v(oa1VarMo194y0, jM7889E);
        }
    }
}
