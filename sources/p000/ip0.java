package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ip0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14989i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jg8 f14990j;

    public /* synthetic */ ip0(jg8 jg8Var, byte b) {
        this.f14989i = b;
        this.f14990j = jg8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f14989i;
        int i = 0;
        long j = 4294967295L;
        char c = ' ';
        dc9 dc9Var = dc9.f5870a;
        jg8 jg8Var = this.f14990j;
        switch (b) {
            case 0:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(((Number) jg8Var.getValue()).floatValue());
                return dc9Var;
            case 1:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                ar7Var2.m562c(1.0f - ((Number) jg8Var.getValue()).floatValue());
                return dc9Var;
            case 2:
                ar7 ar7Var3 = (ar7) obj;
                ar7Var3.getClass();
                ar7Var3.m562c(1.0f - ((Number) jg8Var.getValue()).floatValue());
                return dc9Var;
            case 3:
                ar7 ar7Var4 = (ar7) obj;
                ar7Var4.getClass();
                ar7Var4.m562c(((Number) jg8Var.getValue()).floatValue());
                return dc9Var;
            case 4:
                ar7 ar7Var5 = (ar7) obj;
                ar7Var5.getClass();
                ar7Var5.m562c(1.0f - ((Number) jg8Var.getValue()).floatValue());
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ar7 ar7Var6 = (ar7) obj;
                ar7Var6.getClass();
                ar7Var6.m562c(((Number) jg8Var.getValue()).floatValue());
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ar7 ar7Var7 = (ar7) obj;
                ar7Var7.getClass();
                ar7Var7.m562c(((Number) jg8Var.getValue()).floatValue());
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ar7 ar7Var8 = (ar7) obj;
                ar7Var8.getClass();
                ar7Var8.m562c(cp4.m2005L(((Number) jg8Var.getValue()).floatValue(), 0.14f, 0.85f));
                ar7Var8.m560D((1.0f - ar7Var8.f1556l) * ar7Var8.f1547B.mo184b() * 18.0f);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ar7 ar7Var9 = (ar7) obj;
                ar7Var9.getClass();
                ar7Var9.m562c(cp4.m2005L(((Number) jg8Var.getValue()).floatValue(), 0.3f, 1.0f));
                ar7Var9.m560D((1.0f - ar7Var9.f1556l) * ar7Var9.f1547B.mo184b() * 20.0f);
                return dc9Var;
            case 9:
                ar7 ar7Var10 = (ar7) obj;
                ar7Var10.getClass();
                ar7Var10.m562c(cp4.m2005L(((Number) jg8Var.getValue()).floatValue(), 0.05f, 0.95f) * 0.45f);
                return dc9Var;
            case 10:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                md2.m7144Q0(md2Var, (o01) jg8Var.getValue(), 0L, 0L, 0.0f, null, null, 0, 126);
                return dc9Var;
            case 11:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                float fMo859r0 = md2Var2.mo859r0(8.0f);
                float f = fMo859r0 / 2.0f;
                float fM4954c = (ib8.m4954c(md2Var2.mo7155h()) / 2.0f) - f;
                while (i < 24) {
                    float f2 = i;
                    float f3 = (360.0f * f2) / 24.0f;
                    long j2 = j;
                    long jMo7154K0 = md2Var2.mo7154K0();
                    oa1 oa1VarMo194y0 = md2Var2.mo194y0();
                    char c2 = c;
                    long jM7889E = oa1VarMo194y0.m7889E();
                    oa1VarMo194y0.m7923v().mo9341i();
                    try {
                        ((ct7) oa1VarMo194y0.f25076j).m2127t(f3, jMo7154K0);
                        dc9 dc9Var2 = dc9Var;
                        float f4 = fMo859r0;
                        float f5 = 0.36f * f4;
                        md2.m7142N0(md2Var2, jo7.m5779B(jo7.m5801h(4284835173L), bc1.f2451e, nv4.m7751j(((Number) jg8Var.getValue()).floatValue() - f2, 0.0f, 1.0f)), (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (md2Var2.mo7154K0() >> c2)) + fM4954c) - f)) << c2) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7154K0() & j2)) - f)) & j2), (((long) Float.floatToRawIntBits(f4)) << c2) | (((long) Float.floatToRawIntBits(f4)) & j2), (((long) Float.floatToRawIntBits(f5)) << c2) | (((long) Float.floatToRawIntBits(f5)) & j2), null, 240);
                        oa1VarMo194y0.m7923v().mo9349q();
                        oa1VarMo194y0.m7907Y(jM7889E);
                        i++;
                        dc9Var = dc9Var2;
                        j = j2;
                        c = c2;
                        fMo859r0 = f4;
                    } catch (Throwable th) {
                        ov6.m8194v(oa1VarMo194y0, jM7889E);
                        throw th;
                    }
                }
                return dc9Var;
            case 12:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                float fMo184b = u41Var.mo184b() * 16.0f;
                return u41Var.m10604c(new ft3(jg8Var, (((long) Float.floatToRawIntBits(fMo184b)) << 32) | (((long) Float.floatToRawIntBits(fMo184b)) & 4294967295L), (byte) 0));
            case 13:
                ar7 ar7Var11 = (ar7) obj;
                ar7Var11.getClass();
                ar7Var11.m560D(((Number) jg8Var.getValue()).floatValue());
                return dc9Var;
            case 14:
                ar7 ar7Var12 = (ar7) obj;
                ar7Var12.getClass();
                ar7Var12.m571n(((Number) jg8Var.getValue()).floatValue());
                return dc9Var;
            case 15:
                ar7 ar7Var13 = (ar7) obj;
                ar7Var13.getClass();
                float fMo184b2 = ar7Var13.f1547B.mo184b() * ((gb2) jg8Var.getValue()).f10801i;
                ar7Var13.m568j(fMo184b2 > 0.0f ? new gy0(fMo184b2, fMo184b2, 0) : null);
                ar7Var13.m575u(e65.f7205r);
                ar7Var13.m565f(true);
                return dc9Var;
            case 16:
                ar7 ar7Var14 = (ar7) obj;
                ar7Var14.getClass();
                ar7Var14.m562c(1.0f - ((Number) jg8Var.getValue()).floatValue());
                ar7Var14.m572q(1.0f - (((Number) jg8Var.getValue()).floatValue() * 0.06f));
                ar7Var14.m573r(ar7Var14.f1554j);
                return dc9Var;
            case 17:
                ar7 ar7Var15 = (ar7) obj;
                ar7Var15.getClass();
                ar7Var15.m562c(((Number) jg8Var.getValue()).floatValue());
                ar7Var15.m572q((((Number) jg8Var.getValue()).floatValue() * 0.06f) + 0.94f);
                ar7Var15.m573r(ar7Var15.f1554j);
                return dc9Var;
            case 18:
                ve4 ve4Var = (ve4) obj;
                ve4Var.getClass();
                float fFloatValue = ((Number) jg8Var.getValue()).floatValue();
                if (fFloatValue > 0.0f) {
                    ve4Var.m11009a();
                    if (fFloatValue < 1.0f) {
                        md2.m7146Y(ve4Var, sh3.f32289a, 0L, 0L, 1.0f - fFloatValue, null, null, 118);
                    }
                }
                return dc9Var;
            case 19:
                md2 md2Var3 = (md2) obj;
                md2Var3.getClass();
                md2.m7144Q0(md2Var3, new yd7(zl5.m13005E(new bc1(bc1.m1005c(0.15f, ((bc1) jg8Var.getValue()).f2457a)), new bc1(bc1.f2454h)), null, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var3.mo7155h() >> 32)) / 2.0f)) << 32, Float.intBitsToFloat((int) (md2Var3.mo7155h() >> 32)), 0), 0L, 0L, 0.0f, null, null, 0, 126);
                return dc9Var;
            case 20:
                u41 u41Var2 = (u41) obj;
                u41Var2.getClass();
                final float fMo184b3 = u41Var2.mo184b() * 52.0f;
                final float fIntBitsToFloat = Float.intBitsToFloat((int) (u41Var2.f35073i.mo4499h() & 4294967295L)) / 2.0f;
                final float fMo184b4 = u41Var2.mo184b() * 3.0f;
                final float f6 = fMo184b4 / 2.0f;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (u41Var2.f35073i.mo4499h() >> 32)) - f6;
                final float f7 = fIntBitsToFloat2 < f6 ? f6 : fIntBitsToFloat2;
                final float fIntBitsToFloat3 = Float.intBitsToFloat((int) (u41Var2.f35073i.mo4499h() & 4294967295L)) / 2.0f;
                Float fValueOf = Float.valueOf(0.0f);
                long j3 = bc1.f2451e;
                final yd7 yd7VarM13106C = C0958zt.m13106C(new ox5[]{new ox5(fValueOf, new bc1(bc1.m1005c(0.3f, j3))), new ox5(Float.valueOf(0.25f), new bc1(bc1.m1005c(0.22f, j3))), new ox5(Float.valueOf(0.55f), new bc1(bc1.m1005c(0.09f, j3))), new ox5(Float.valueOf(0.8f), new bc1(bc1.m1005c(0.02f, j3))), new ox5(Float.valueOf(1.0f), new bc1(bc1.f2454h))}, 0L, 1.0f);
                final jg8 jg8Var2 = this.f14990j;
                return u41Var2.m10604c(new y73() { // from class: mj6
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) throws Throwable {
                        md2 md2Var4;
                        long j4;
                        float f8 = fMo184b3;
                        float f9 = fIntBitsToFloat;
                        yd7 yd7Var = yd7VarM13106C;
                        md2 md2Var5 = (md2) obj2;
                        md2Var5.getClass();
                        float fM7751j = nv4.m7751j(((Number) jg8Var2.getValue()).floatValue(), 0.0f, 1.0f);
                        float f10 = f7;
                        float f11 = f6;
                        float fM8174b = ov6.m8174b(f10, f11, fM7751j, f11);
                        float f12 = fIntBitsToFloat3;
                        if (fM7751j > 0.0f) {
                            oa1 oa1VarMo194y1 = md2Var5.mo194y0();
                            long jM7889E2 = oa1VarMo194y1.m7889E();
                            oa1VarMo194y1.m7923v().mo9341i();
                            try {
                                ct7 ct7Var = (ct7) oa1VarMo194y1.f25076j;
                                ct7Var.m2131x(fM8174b, f12);
                                ct7Var.m2128u(0L, f8, f9);
                                md2Var4 = md2Var5;
                                j4 = jM7889E2;
                                try {
                                    md2.m7151m(md2Var4, yd7Var, 1.0f, 0L, null, 120);
                                    ov6.m8194v(oa1VarMo194y1, j4);
                                } catch (Throwable th2) {
                                    th = th2;
                                    ov6.m8194v(oa1VarMo194y1, j4);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j4 = jM7889E2;
                            }
                        } else {
                            md2Var4 = md2Var5;
                        }
                        long jM5801h = jo7.m5801h(4281084972L);
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L);
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L);
                        float f13 = fMo184b4;
                        md2.m7139F0(md2Var4, jM5801h, jFloatToRawIntBits, jFloatToRawIntBits2, f13, 1, 480);
                        if (fM7751j > 0.0f) {
                            md2 md2Var6 = md2Var4;
                            md2.m7139F0(md2Var6, bc1.m1005c(0.9f, bc1.f2451e), (((long) Float.floatToRawIntBits(f12)) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32), (((long) Float.floatToRawIntBits(fM8174b)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), f13, 1, 480);
                        }
                        return dc9.f5870a;
                    }
                });
            case 21:
                ar7 ar7Var16 = (ar7) obj;
                ar7Var16.getClass();
                float fFloatValue2 = ((Number) jg8Var.getValue()).floatValue();
                ar7Var16.m562c(fFloatValue2);
                ar7Var16.m572q((fFloatValue2 * 0.22f) + 0.78f);
                ar7Var16.m573r(ar7Var16.f1554j);
                return dc9Var;
            case 22:
                ar7 ar7Var17 = (ar7) obj;
                ar7Var17.getClass();
                ar7Var17.m562c(cp4.m2005L(((Number) jg8Var.getValue()).floatValue(), 0.28f, 0.72f));
                ar7Var17.m560D((1.0f - ar7Var17.f1556l) * ar7Var17.f1547B.mo184b() * 18.0f);
                return dc9Var;
            case 23:
                ar7 ar7Var18 = (ar7) obj;
                ar7Var18.getClass();
                ar7Var18.m562c(1.0f - cp4.m2005L(((Number) jg8Var.getValue()).floatValue(), 0.0f, 0.65f));
                ar7Var18.m560D(((Number) jg8Var.getValue()).floatValue() * (-(ar7Var18.f1547B.mo184b() * 40.0f)));
                return dc9Var;
            case 24:
                ar7 ar7Var19 = (ar7) obj;
                ar7Var19.getClass();
                ar7Var19.m562c(1.0f - ((Number) jg8Var.getValue()).floatValue());
                return dc9Var;
            case 25:
                ar7 ar7Var20 = (ar7) obj;
                ar7Var20.getClass();
                ar7Var20.m562c(1.0f - ((Number) jg8Var.getValue()).floatValue());
                return dc9Var;
            case 26:
                ar7 ar7Var21 = (ar7) obj;
                ar7Var21.getClass();
                ar7Var21.m562c(jg8Var != null ? ((Number) jg8Var.getValue()).floatValue() : 1.0f);
                return dc9Var;
            case 27:
                ar7 ar7Var22 = (ar7) obj;
                ar7Var22.getClass();
                ar7Var22.m562c(jg8Var != null ? ((Number) jg8Var.getValue()).floatValue() : 1.0f);
                return dc9Var;
            case 28:
                ar7 ar7Var23 = (ar7) obj;
                ar7Var23.getClass();
                ar7Var23.m562c(jg8Var != null ? ((Number) jg8Var.getValue()).floatValue() : 1.0f);
                return dc9Var;
            default:
                ar7 ar7Var24 = (ar7) obj;
                ar7Var24.getClass();
                ar7Var24.m562c(jg8Var != null ? ((Number) jg8Var.getValue()).floatValue() : 1.0f);
                return dc9Var;
        }
    }
}
