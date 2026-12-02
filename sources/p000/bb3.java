package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bb3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2412i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f2413j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f2414k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ jg8 f2415l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f2416m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f2417n;

    public /* synthetic */ bb3(float f, jg8 jg8Var, jv3 jv3Var, jg8 jg8Var2, float f2) {
        this.f2413j = f;
        this.f2415l = jg8Var;
        this.f2416m = jv3Var;
        this.f2417n = jg8Var2;
        this.f2414k = f2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Throwable {
        float f;
        byte b = this.f2412i;
        dc9 dc9Var = dc9.f5870a;
        float f2 = this.f2414k;
        Object obj2 = this.f2417n;
        Object obj3 = this.f2416m;
        jg8 jg8Var = this.f2415l;
        float f3 = this.f2413j;
        switch (b) {
            case 0:
                C0951zm c0951zm = (C0951zm) obj3;
                C0951zm c0951zm2 = (C0951zm) obj2;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                double dDoubleValue = ((Number) ((C0255gt) jg8Var).f11763j.getValue()).doubleValue() * 6.283185307179586d;
                float fSin = (float) Math.sin(dDoubleValue);
                float f4 = f3 * fSin;
                float fCos = f2 * (((float) Math.cos(dDoubleValue)) - 1.0f);
                ((ct7) md2Var.mo194y0().f25076j).m2131x(f4, fCos);
                try {
                    long j = bc1.f2451e;
                    md2.m7147Z0(md2Var, c0951zm, j, (1.0f - (0.14f * fSin)) * 0.075f, null, 56);
                    float f5 = ((fSin * 0.18f) + 1.0f) * 0.15f;
                    f = f4;
                    try {
                        md2.m7147Z0(md2Var, c0951zm2, j, f5, null, 56);
                        ((ct7) md2Var.mo194y0().f25076j).m2131x(-f, -fCos);
                        return dc9Var;
                    } catch (Throwable th) {
                        th = th;
                        md2Var = md2Var;
                        ((ct7) md2Var.mo194y0().f25076j).m2131x(-f, -fCos);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    f = f4;
                }
                break;
            default:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                float fFloatValue = ((((Number) jg8Var.getValue()).floatValue() * 0.25f) + 1.0f) * f3;
                float f6 = fFloatValue / 2.0f;
                long jM1005c = bc1.m1005c(((Number) ((jg8) obj2).getValue()).floatValue(), jo7.m5779B(jo7.m5801h(4280887593L), ((jv3) obj3).f16820j, ((Number) jg8Var.getValue()).floatValue()));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) - fFloatValue;
                if (fIntBitsToFloat < 0.0f) {
                    fIntBitsToFloat = 0.0f;
                }
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) - fFloatValue;
                float f7 = f2 - f6;
                md2.m7142N0(md2Var2, jM1005c, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 >= 0.0f ? fIntBitsToFloat2 : 0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(f7)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L), new vl8(fFloatValue, 0.0f, 0, 0, null, 30), 224);
                return dc9Var;
        }
    }

    public /* synthetic */ bb3(C0255gt c0255gt, float f, float f2, C0951zm c0951zm, C0951zm c0951zm2) {
        this.f2415l = c0255gt;
        this.f2413j = f;
        this.f2414k = f2;
        this.f2416m = c0951zm;
        this.f2417n = c0951zm2;
    }
}
