package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ra0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30195i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ sw8 f30196j;

    public /* synthetic */ ra0(sw8 sw8Var, byte b) {
        this.f30195i = b;
        this.f30196j = sw8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f30195i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                sw8 sw8Var = this.f30196j;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                long jMo7154K0 = md2Var.mo7154K0();
                oa1 oa1VarMo194y0 = md2Var.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2127t(-16.0f, jMo7154K0);
                    float f = (-Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32))) * 0.12f;
                    float f2 = (-Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L))) * 1.6f;
                    rq4.m9394l(md2Var, sw8Var, 0L, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), 0.0f, 250);
                    return dc9Var;
                } finally {
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                }
            default:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                rq4.m9394l(md2Var2, this.f30196j, bc1.f2451e, 0L, 0.0f, 252);
                return dc9Var;
        }
    }
}
