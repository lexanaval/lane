package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dx6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6863i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jg8 f6864j;

    public /* synthetic */ dx6(jg8 jg8Var, byte b) {
        this.f6863i = b;
        this.f6864j = jg8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Throwable {
        oa1 oa1Var;
        long j;
        byte b = this.f6863i;
        float f = 0.0f;
        float f2 = 1.0f;
        dc9 dc9Var = dc9.f5870a;
        jg8 jg8Var = this.f6864j;
        switch (b) {
            case 0:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(jg8Var != null ? ((Number) jg8Var.getValue()).floatValue() : 1.0f);
                return dc9Var;
            case 1:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                float fFloatValue = ((Number) jg8Var.getValue()).floatValue();
                ar7Var2.m562c(cp4.m2005L(fFloatValue, 0.94f, 0.995f) + (1.0f - cp4.m2005L(fFloatValue, 0.86f, 0.92f)));
                return dc9Var;
            case 2:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fMo859r0 = md2Var.mo859r0(2.6f);
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) - fMo859r0) / 2.0f;
                md2.m7142N0(md2Var, jo7.m5801h(4281348144L), ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L), (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L), null, 240);
                long jM5801h = jo7.m5801h(4294243572L);
                long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
                float fFloatValue2 = ((Number) jg8Var.getValue()).floatValue();
                md2.m7142N0(md2Var, jM5801h, jFloatToRawIntBits, (((long) Float.floatToRawIntBits((fFloatValue2 < 0.94f ? cp4.m2005L(fFloatValue2, 0.08f, 0.64f) : 0.0f) * fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L), (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L), null, 240);
                return dc9Var;
            case 3:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                float fFloatValue3 = ((Number) jg8Var.getValue()).floatValue();
                int i = 0;
                while (i < 3) {
                    int i2 = 0;
                    while (i2 < 2) {
                        float f3 = (i2 * 0.065f) + (i * 0.14f) + 0.1f;
                        float f4 = 0.44f + f3;
                        float fM7751j = nv4.m7751j((fFloatValue3 - f3) / (f4 - f3), f, f2);
                        float fM2005L = (f2 - cp4.m2005L(fM7751j, 0.78f, f2)) * cp4.m2005L(fM7751j, f, 0.16f);
                        if (fM2005L > f) {
                            float fM2005L2 = cp4.m2005L(fFloatValue3, f3, f4);
                            long jM7785b = nz6.m7785b(i, fM2005L2);
                            float fSin = ((float) Math.sin(fM2005L2 * 3.1415927f)) * (i - 1) * 10.0f;
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * Float.intBitsToFloat((int) (jM7785b >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * Float.intBitsToFloat((int) (jM7785b & 4294967295L)))) & 4294967295L);
                            float f5 = fM2005L * (i2 == 0 ? 0.88f : 0.54f);
                            float fMo859r1 = md2Var2.mo859r0(i2 == 0 ? 15.0f : 12.0f);
                            oa1 oa1VarMo194y0 = md2Var2.mo194y0();
                            long jM7889E = oa1VarMo194y0.m7889E();
                            oa1VarMo194y0.m7923v().mo9341i();
                            try {
                                ct7 ct7Var = (ct7) oa1VarMo194y0.f25076j;
                                float f6 = 0.25f * fMo859r1;
                                float f7 = fMo859r1 * 0.5f;
                                ct7Var.m2131x(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)) - f6, Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)) - f7);
                                ct7Var.m2127t(fSin, (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L));
                                float f8 = fMo859r1 / 20.0f;
                                ct7Var.m2128u(0L, f8, f8);
                                j = jM7889E;
                                oa1Var = oa1VarMo194y0;
                                try {
                                    md2.m7147Z0(md2Var2, (C0951zm) nz6.f24606a.getValue(), bc1.m1005c(f5, bc1.f2451e), 0.0f, null, 60);
                                    ov6.m8194v(oa1Var, j);
                                } catch (Throwable th) {
                                    th = th;
                                    ov6.m8194v(oa1Var, j);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                oa1Var = oa1VarMo194y0;
                                j = jM7889E;
                            }
                        }
                        i2++;
                        f2 = f2;
                        f = 0.0f;
                    }
                    i++;
                    f = 0.0f;
                }
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * 0.5f;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * 0.43f;
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * 0.61f;
                long jM1005c = bc1.m1005c((nz6.m7786c(fFloatValue3) * 0.18f) + 0.36f, bc1.f2451e);
                md2.m7139F0(md2Var2, jM1005c, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), md2Var2.mo859r0(2.5f), 1, 480);
                md2.m7139F0(md2Var2, jM1005c, (((long) Float.floatToRawIntBits(md2Var2.mo859r0(14.0f) + fIntBitsToFloat4)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3 - md2Var2.mo859r0(13.0f))) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), md2Var2.mo859r0(2.5f), 1, 480);
                md2.m7139F0(md2Var2, jM1005c, (((long) Float.floatToRawIntBits(md2Var2.mo859r0(13.0f) + fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(md2Var2.mo859r0(14.0f) + fIntBitsToFloat4)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), md2Var2.mo859r0(2.5f), 1, 480);
                return dc9Var;
            case 4:
                ar7 ar7Var3 = (ar7) obj;
                ar7Var3.getClass();
                ar7Var3.m572q((nz6.m7786c(((Number) jg8Var.getValue()).floatValue()) * 0.025f) + 1.0f);
                ar7Var3.m573r(ar7Var3.f1554j);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ar7 ar7Var4 = (ar7) obj;
                ar7Var4.getClass();
                float fFloatValue4 = ((Number) jg8Var.getValue()).floatValue();
                ar7Var4.m562c(((1.0f - cp4.m2005L(fFloatValue4, 0.86f, 0.96f)) * cp4.m2005L(fFloatValue4, 0.6f, 0.74f) * 0.55f) + 0.45f);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ar7 ar7Var5 = (ar7) obj;
                ar7Var5.getClass();
                ar7Var5.m562c(nv4.m7751j(1.0f - ((Number) jg8Var.getValue()).floatValue(), 0.0f, 1.0f));
                return dc9Var;
            default:
                ar7 ar7Var6 = (ar7) obj;
                ar7Var6.getClass();
                ar7Var6.m562c(((Number) jg8Var.getValue()).floatValue());
                return dc9Var;
        }
    }
}
