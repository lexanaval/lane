package p000;

/* JADX INFO: renamed from: cj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0096cj implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4376i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f4377j;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0096cj(int i, byte b) {
        this.f4376i = b;
        this.f4377j = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2, types: [long] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [long] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v4 */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Throwable {
        byte b = this.f4376i;
        byte b2 = this.f4377j;
        switch (b) {
            case 0:
                return Boolean.valueOf(((zz2) obj).m13187v1(b2));
            case 1:
                return Boolean.valueOf(((zz2) obj).m13187v1(b2));
            case 2:
                return Boolean.valueOf(((zz2) obj).m13187v1(b2));
            case 3:
                return Boolean.valueOf(((zz2) obj).m13187v1(b2));
            default:
                md2 md2Var = (md2) obj;
                Float fValueOf = Float.valueOf(2.0f);
                md2Var.getClass();
                char c = ' ';
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) / 24.0f;
                ?? r13 = 4294967295;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) / 24.0f;
                oa1 oa1VarMo194y0 = md2Var.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2128u(0L, fIntBitsToFloat, fIntBitsToFloat2);
                    ?? r20 = 0;
                    vl8 vl8Var = new vl8(2.0f, 0.0f, 1, 0, null, 26);
                    float f = 12.0f;
                    try {
                        if (b2 != 0) {
                            float f2 = 9.0f;
                            try {
                                if (b2 == 1) {
                                    long j = bc1.f2448b;
                                    r13 = jM7889E;
                                    md2.m7142N0(md2Var, j, 4629700418019000320L, 4724276010210557952L, 4593671620987453440L, vl8Var, 224);
                                    C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                                    c0951zmM1818a.m13056h(7.0f, 9.0f);
                                    c0951zmM1818a.m13055g(7.0f, 15.0f);
                                    c0951zmM1818a.m13056h(11.0f, 9.0f);
                                    c0951zmM1818a.m13055g(11.0f, 15.0f);
                                    c0951zmM1818a.m13056h(7.0f, 12.0f);
                                    c0951zmM1818a.m13055g(11.0f, 12.0f);
                                    md2.m7147Z0(md2Var, c0951zmM1818a, j, 0.0f, new vl8(1.5f, 0.0f, 1, 0, null, 26), 52);
                                    md2.m7142N0(md2Var, j, 4710765211321106432L, 4638707617277935616L, 4575657222473777152L, new vl8(1.3f, 0.0f, 0, 0, null, 30), 224);
                                    md2.m7139F0(md2Var, j, 4719772410580041728L, 4724276010210557952L, 1.3f, 1, 480);
                                } else if (b2 != 2) {
                                    try {
                                        int i = 0;
                                        for (Object obj2 : zl5.m13005E(Float.valueOf(4.0f), Float.valueOf(8.0f), Float.valueOf(12.0f), Float.valueOf(16.0f), Float.valueOf(20.0f))) {
                                            int i2 = i + 1;
                                            if (i < 0) {
                                                zl5.m13018R();
                                                throw null;
                                            }
                                            float fFloatValue = ((Number) obj2).floatValue();
                                            float fFloatValue2 = ((Number) zl5.m13005E(fValueOf, Float.valueOf(6.0f), Float.valueOf(f2), Float.valueOf(5.0f), fValueOf).get(i)).floatValue();
                                            float f3 = f - fFloatValue2;
                                            float f4 = f;
                                            char c2 = c;
                                            long j2 = jM7889E;
                                            md2.m7139F0(md2Var, bc1.f2448b, (((long) Float.floatToRawIntBits(fFloatValue)) << c2) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(fFloatValue)) << c2) | (((long) Float.floatToRawIntBits(fFloatValue2 + f4)) & 4294967295L), 2.0f, 1, 480);
                                            f = f4;
                                            i = i2;
                                            c = c2;
                                            jM7889E = j2;
                                            f2 = 9.0f;
                                        }
                                        r13 = jM7889E;
                                    } catch (Throwable th) {
                                        th = th;
                                        r20 = jM7889E;
                                        r13 = r20;
                                        ov6.m8194v(oa1VarMo194y0, r13);
                                        throw th;
                                    }
                                } else {
                                    C0951zm c0951zmM1818a2 = AbstractC0100cn.m1818a();
                                    c0951zmM1818a2.m13056h(12.0f, 12.0f);
                                    c0951zmM1818a2.m13053e(8.0f, 6.0f, 3.0f, 6.0f, 3.0f, 12.0f);
                                    c0951zmM1818a2.m13053e(3.0f, 18.0f, 8.0f, 18.0f, 12.0f, 12.0f);
                                    c0951zmM1818a2.m13053e(16.0f, 6.0f, 21.0f, 6.0f, 21.0f, 12.0f);
                                    c0951zmM1818a2.m13053e(21.0f, 18.0f, 16.0f, 18.0f, 12.0f, 12.0f);
                                    md2.m7147Z0(md2Var, c0951zmM1818a2, bc1.f2448b, 0.0f, vl8Var, 52);
                                    r13 = jM7889E;
                                }
                                ov6.m8194v(oa1VarMo194y0, r13);
                                return dc9.f5870a;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            r13 = jM7889E;
                            long j3 = bc1.f2448b;
                            md2.m7139F0(md2Var, j3, 4701758012052733952L, 4701758012072656896L, 2.0f, 1, 480);
                            C0951zm c0951zmM1818a3 = AbstractC0100cn.m1818a();
                            c0951zmM1818a3.m13056h(7.0f, 11.0f);
                            c0951zmM1818a3.m13055g(12.0f, 16.0f);
                            c0951zmM1818a3.m13055g(17.0f, 11.0f);
                            md2.m7147Z0(md2Var, c0951zmM1818a3, j3, 0.0f, vl8Var, 52);
                            C0951zm c0951zmM1818a4 = AbstractC0100cn.m1818a();
                            c0951zmM1818a4.m13056h(4.0f, 16.0f);
                            c0951zmM1818a4.m13055g(4.0f, 20.0f);
                            c0951zmM1818a4.m13055g(20.0f, 20.0f);
                            c0951zmM1818a4.m13055g(20.0f, 16.0f);
                            md2.m7147Z0(md2Var, c0951zmM1818a4, j3, 0.0f, vl8Var, 52);
                        }
                        ov6.m8194v(oa1VarMo194y0, r13);
                        return dc9.f5870a;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r13 = jM7889E;
                }
                break;
        }
    }
}
