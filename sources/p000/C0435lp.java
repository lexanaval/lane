package p000;

/* JADX INFO: renamed from: lp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0435lp implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20156i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f20157j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f20158k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f20159l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f20160m;

    public /* synthetic */ C0435lp(C0363jr c0363jr, boolean z, w73 w73Var, gy5 gy5Var) {
        this.f20159l = c0363jr;
        this.f20157j = z;
        this.f20158k = w73Var;
        this.f20160m = gy5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        float fIntBitsToFloat;
        byte b = this.f20156i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f20160m;
        Object obj3 = this.f20159l;
        Object obj4 = this.f20158k;
        boolean z = this.f20157j;
        switch (b) {
            case 0:
                C0765ul c0765ul = (C0765ul) obj3;
                yx0 yx0Var = (yx0) obj2;
                ve4 ve4Var = (ve4) obj;
                ve4Var.m11009a();
                a71 a71Var = ve4Var.f36969i;
                if (((Boolean) ((w73) obj4).mo240b()).booleanValue()) {
                    if (z) {
                        long jMo7154K0 = a71Var.mo7154K0();
                        oa1 oa1Var = a71Var.f301j;
                        long jM7889E = oa1Var.m7889E();
                        oa1Var.m7923v().mo9341i();
                        try {
                            ((ct7) oa1Var.f25076j).m2128u(jMo7154K0, -1.0f, 1.0f);
                            md2.m7140K(ve4Var, c0765ul, 0L, 0.0f, yx0Var, 0, 46);
                        } finally {
                            ov6.m8194v(oa1Var, jM7889E);
                        }
                    } else {
                        md2.m7140K(ve4Var, c0765ul, 0L, 0.0f, yx0Var, 0, 46);
                    }
                }
                return dc9Var;
            case 1:
                w73 w73Var = (w73) obj4;
                gy5 gy5Var = (gy5) obj2;
                e42 e42Var = (e42) obj;
                e42Var.getClass();
                int i = ((C0363jr) obj3).m5833e().f24595d;
                return new p04(((long) (-i15.m4844n(((Number) gy5Var.getValue()).floatValue(), Math.max(((Number) w73Var.mo240b()).intValue(), i) + (z ? 0 : e42Var.mo849H0(12.0f)), e42Var.mo849H0(16.0f) + i))) & 4294967295L);
            default:
                gy5 gy5Var2 = (gy5) obj4;
                ji9 ji9Var = (ji9) obj3;
                fc1 fc1Var = (fc1) obj2;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fIntBitsToFloat2 = 0.0f;
                if (gy5Var2.m4324h() <= 0.0f) {
                    return dc9Var;
                }
                float fMo859r0 = md2Var.mo859r0(40.0f);
                float fMo859r1 = md2Var.mo859r0(32.0f);
                float fIntBitsToFloat3 = z ? 0.0f : Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - fMo859r0;
                float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) - fMo859r1) / 2.0f;
                if (z) {
                    fIntBitsToFloat = gy5Var2.m4324h();
                } else {
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - gy5Var2.m4324h();
                    fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
                }
                float f = fIntBitsToFloat2;
                float f2 = fIntBitsToFloat;
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
                oa1 oa1VarMo194y0 = md2Var.mo194y0();
                long jM7889E2 = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2114d(f, 0.0f, f2, fIntBitsToFloat5, 1);
                    long jM5801h = z ? jo7.m5801h(4283475031L) : jo7.m5801h(4294590785L);
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fMo859r1)) & 4294967295L);
                    float fMo859r2 = md2Var.mo859r0(9.0f);
                    md2.m7142N0(md2Var, jM5801h, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMo859r2)) << 32) | (((long) Float.floatToRawIntBits(fMo859r2)) & 4294967295L), null, 240);
                    float fMo859r3 = md2Var.mo859r0(22.0f);
                    float f3 = ((fMo859r0 - fMo859r3) / 2.0f) + fIntBitsToFloat3;
                    float f4 = ((fMo859r1 - fMo859r3) / 2.0f) + fIntBitsToFloat4;
                    ((ct7) md2Var.mo194y0().f25076j).m2131x(f3, f4);
                    try {
                        lx5.m7000h(ji9Var, md2Var, (((long) Float.floatToRawIntBits(fMo859r3)) << 32) | (((long) Float.floatToRawIntBits(fMo859r3)) & 4294967295L), fc1Var, 2);
                        ((ct7) md2Var.mo194y0().f25076j).m2131x(-f3, -f4);
                        ov6.m8194v(oa1VarMo194y0, jM7889E2);
                        return dc9Var;
                    } catch (Throwable th) {
                        ((ct7) md2Var.mo194y0().f25076j).m2131x(-f3, -f4);
                        throw th;
                    }
                } catch (Throwable th2) {
                    ov6.m8194v(oa1VarMo194y0, jM7889E2);
                    throw th2;
                }
        }
    }

    public /* synthetic */ C0435lp(w73 w73Var, boolean z, C0765ul c0765ul, yx0 yx0Var) {
        this.f20158k = w73Var;
        this.f20157j = z;
        this.f20159l = c0765ul;
        this.f20160m = yx0Var;
    }

    public /* synthetic */ C0435lp(boolean z, gy5 gy5Var, ji9 ji9Var, fc1 fc1Var) {
        this.f20157j = z;
        this.f20158k = gy5Var;
        this.f20159l = ji9Var;
        this.f20160m = fc1Var;
    }
}
