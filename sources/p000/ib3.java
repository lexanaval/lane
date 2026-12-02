package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ib3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14184i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jg8 f14185j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f14186k;

    public /* synthetic */ ib3(float f, jg8 jg8Var, byte b) {
        this.f14184i = b;
        this.f14186k = f;
        this.f14185j = jg8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f14184i;
        float f = 2.0f;
        dc9 dc9Var = dc9.f5870a;
        float f2 = this.f14186k;
        jg8 jg8Var = this.f14185j;
        switch (b) {
            case 0:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                float fMo1146a = 1.0f - mb3.f21149c.mo1146a(nv4.m7751j(((Number) jg8Var.getValue()).floatValue(), 0.0f, 1.0f));
                float fMo184b = (ar7Var.f1547B.mo184b() * f2) - Float.intBitsToFloat((int) (ar7Var.f1570z >> 32));
                ar7Var.m559B(((fMo184b >= 0.0f ? fMo184b : 0.0f) / 2.0f) * fMo1146a);
                ar7Var.m560D((-(ar7Var.f1547B.mo184b() * 14.0f)) * fMo1146a);
                return dc9Var;
            case 1:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                ar7Var2.m562c(((Number) jg8Var.getValue()).floatValue() * f2);
                ar7Var2.m567i(2);
                return dc9Var;
            case 2:
                e42 e42Var = (e42) obj;
                e42Var.getClass();
                return new p04(((long) j15.m5435C(((1.0f - ((Number) jg8Var.getValue()).floatValue()) * e42Var.mo859r0((f2 + 12.0f) - 28.0f)) + e42Var.mo859r0(28.0f))) & 4294967295L);
            case 3:
                ar7 ar7Var3 = (ar7) obj;
                ar7Var3.getClass();
                float fM2169f = cy6.m2169f(((Number) jg8Var.getValue()).floatValue(), 0.21f);
                ar7Var3.m571n((0.65f * fM2169f) + 7.0f);
                ar7Var3.m559B(ar7Var3.f1547B.mo184b() * 1.8f * f2 * fM2169f);
                ar7Var3.m560D((-(ar7Var3.f1547B.mo184b() * 2.3f)) * f2 * fM2169f);
                return dc9Var;
            case 4:
                ar7 ar7Var4 = (ar7) obj;
                ar7Var4.getClass();
                float fM2169f2 = cy6.m2169f(((Number) jg8Var.getValue()).floatValue(), 0.0f);
                ar7Var4.m571n((0.55f * fM2169f2) - 4.0f);
                ar7Var4.m560D((-(ar7Var4.f1547B.mo184b() * 2.5f)) * f2 * fM2169f2);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ar7 ar7Var5 = (ar7) obj;
                ar7Var5.getClass();
                float fM2169f3 = cy6.m2169f(((Number) jg8Var.getValue()).floatValue(), 0.48f);
                ar7Var5.m571n((0.45f * fM2169f3) + 3.2f);
                ar7Var5.m560D(ar7Var5.f1547B.mo184b() * 2.0f * f2 * fM2169f3);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fMo859r0 = md2Var.mo859r0(4.0f * f2);
                float fM3841d = fy6.m3841d(1, ((Number) jg8Var.getValue()).floatValue());
                float fM3841d2 = fy6.m3841d(2, ((Number) jg8Var.getValue()).floatValue());
                float f3 = fM3841d + fM3841d2;
                ArrayList arrayList = new ArrayList(6);
                int i = 0;
                while (i < 6) {
                    arrayList.add(new nq5((((long) Float.floatToRawIntBits((((Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - (fMo859r0 * f)) * i) / 5.0f) + fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(((fy6.f10236c[i] * fM3841d2) + (fy6.f10235b[i] * fM3841d) + 0.5f + (((float) Math.sin((((double) i) * 0.4d) + (((Number) jg8Var.getValue()).doubleValue() * 3.141592653589793d * 4.0d))) * f3 * 0.014f)) * Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)))) & 4294967295L)));
                    i++;
                    f3 = f3;
                    f = f;
                }
                float f4 = f;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    int i3 = (int) (((nq5) obj2).f24231a >> 32);
                    md2.m7139F0(md2Var, bc1.m1005c(0.055f, bc1.f2451e), ((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3))) << 32, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)))) & 4294967295L), md2Var.mo859r0(0.65f), 0, 496);
                    arrayList = arrayList;
                }
                ArrayList arrayList2 = arrayList;
                C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                c0951zmM1818a.m13056h(Float.intBitsToFloat((int) (((nq5) xb1.m12058i0(arrayList2)).f24231a >> 32)), Float.intBitsToFloat((int) (((nq5) xb1.m12058i0(arrayList2)).f24231a & 4294967295L)));
                for (ox5 ox5Var : xb1.m12050a1(arrayList2)) {
                    long j = ((nq5) ox5Var.f26456i).f24231a;
                    long j2 = ((nq5) ox5Var.f26457j).f24231a;
                    int i4 = (int) (j2 >> 32);
                    float fIntBitsToFloat = (Float.intBitsToFloat(i4) + Float.intBitsToFloat((int) (j >> 32))) / f4;
                    int i5 = (int) (j2 & 4294967295L);
                    c0951zmM1818a.m13053e(fIntBitsToFloat, Float.intBitsToFloat((int) (j & 4294967295L)), fIntBitsToFloat, Float.intBitsToFloat(i5), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                }
                C0951zm c0951zmM1818a2 = AbstractC0100cn.m1818a();
                C0951zm.m13049a(c0951zmM1818a2, c0951zmM1818a);
                c0951zmM1818a2.m13055g(Float.intBitsToFloat((int) (((nq5) xb1.m12067r0(arrayList2)).f24231a >> 32)), Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)));
                c0951zmM1818a2.m13055g(Float.intBitsToFloat((int) (((nq5) xb1.m12058i0(arrayList2)).f24231a >> 32)), Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)));
                c0951zmM1818a2.m13052d();
                long j3 = bc1.f2451e;
                md2.m7147Z0(md2Var, c0951zmM1818a2, bc1.m1005c(0.035f, j3), 0.0f, null, 60);
                md2.m7147Z0(md2Var, c0951zmM1818a, bc1.m1005c(0.95f, j3), 0.0f, new vl8(md2Var.mo859r0(f4 * f2), 0.0f, 1, 0, null, 26), 52);
                int size2 = arrayList2.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList2.get(i6);
                    i6++;
                    md2.m7150h0(md2Var, bc1.f2451e, md2Var.mo859r0(f2 * 3.2f), ((nq5) obj3).f24231a, 0.0f, null, 120);
                }
                return dc9Var;
            default:
                ar7 ar7Var6 = (ar7) obj;
                ar7Var6.getClass();
                float fFloatValue = ((Number) jg8Var.getValue()).floatValue();
                float fM2005L = (1.0f - cp4.m2005L(fFloatValue, 0.86f, 0.96f)) * cp4.m2005L(fFloatValue, 0.6f, 0.74f);
                ar7Var6.m560D((-(ar7Var6.f1547B.mo184b() * 3.0f)) * f2 * fM2005L);
                ar7Var6.m572q((fM2005L * 0.04f) + 1.0f);
                ar7Var6.m573r(ar7Var6.f1554j);
                return dc9Var;
        }
    }

    public /* synthetic */ ib3(jg8 jg8Var, float f, byte b) {
        this.f14184i = b;
        this.f14185j = jg8Var;
        this.f14186k = f;
    }
}
