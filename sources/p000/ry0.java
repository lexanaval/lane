package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ry0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31295i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f31296j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f31297k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f31298l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f31299m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f31300n;

    public /* synthetic */ ry0(uj7 uj7Var, hv5 hv5Var, o01 o01Var, float f, C0951zm c0951zm) {
        this.f31297k = uj7Var;
        this.f31298l = hv5Var;
        this.f31299m = o01Var;
        this.f31296j = f;
        this.f31300n = c0951zm;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        long j;
        byte b = this.f31295i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f31300n;
        Object obj3 = this.f31299m;
        Object obj4 = this.f31298l;
        Object obj5 = this.f31297k;
        switch (b) {
            case 0:
                uj7 uj7Var = (uj7) obj5;
                hv5 hv5Var = (hv5) obj4;
                o01 o01Var = (o01) obj3;
                float f = this.f31296j;
                C0951zm c0951zm = (C0951zm) obj2;
                md2 md2Var = (md2) obj;
                float f2 = -uj7Var.f35799a;
                float f3 = -uj7Var.f35800b;
                ((ct7) md2Var.mo194y0().f25076j).m2131x(f2, f3);
                try {
                    md2.m7153t(md2Var, hv5Var.f13378b, o01Var, 0.0f, new vl8(f * 2.0f, 0.0f, 0, 0, null, 30), null, 0, 52);
                    float fIntBitsToFloat = (Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) + 1.0f) / Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
                    float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
                    long jMo7154K0 = md2Var.mo7154K0();
                    oa1 oa1VarMo194y0 = md2Var.mo194y0();
                    long jM7889E = oa1VarMo194y0.m7889E();
                    oa1VarMo194y0.m7923v().mo9341i();
                    try {
                        ((ct7) oa1VarMo194y0.f25076j).m2128u(jMo7154K0, fIntBitsToFloat, fIntBitsToFloat2);
                        j = jM7889E;
                        try {
                            md2.m7153t(md2Var, c0951zm, o01Var, 0.0f, null, null, 0, 28);
                            oa1VarMo194y0.m7923v().mo9349q();
                            oa1VarMo194y0.m7907Y(j);
                            ((ct7) md2Var.mo194y0().f25076j).m2131x(-f2, -f3);
                            return dc9Var;
                        } catch (Throwable th) {
                            th = th;
                            oa1VarMo194y0.m7923v().mo9349q();
                            oa1VarMo194y0.m7907Y(j);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = jM7889E;
                    }
                } catch (Throwable th3) {
                    ((ct7) md2Var.mo194y0().f25076j).m2131x(-f2, -f3);
                    throw th3;
                }
                break;
            default:
                long jLongValue = ((Long) obj).longValue();
                Object obj6 = ((ck7) obj5).f4584i;
                obj6.getClass();
                cp4.m2041x((C0144dt) obj6, jLongValue, this.f31296j, (InterfaceC0957zs) obj4, (C0255gt) obj3, (y73) obj2);
                return dc9Var;
        }
    }

    public /* synthetic */ ry0(ck7 ck7Var, float f, InterfaceC0957zs interfaceC0957zs, C0255gt c0255gt, y73 y73Var) {
        this.f31297k = ck7Var;
        this.f31296j = f;
        this.f31298l = interfaceC0957zs;
        this.f31299m = c0255gt;
        this.f31300n = y73Var;
    }
}
