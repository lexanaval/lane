package p000;

import android.graphics.Bitmap;
import android.graphics.Paint;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xo2 {

    /* JADX INFO: renamed from: a */
    public final bp2 f40689a;

    /* JADX INFO: renamed from: b */
    public final List f40690b;

    /* JADX INFO: renamed from: c */
    public final List f40691c;

    /* JADX INFO: renamed from: d */
    public final pi8 f40692d;

    /* JADX INFO: renamed from: e */
    public final gf1 f40693e;

    /* JADX INFO: renamed from: f */
    public final lf1 f40694f;

    /* JADX INFO: renamed from: g */
    public final LinkedHashSet f40695g;

    /* JADX INFO: renamed from: h */
    public final boolean f40696h;

    /* JADX INFO: renamed from: i */
    public final C0617qm f40697i;

    /* JADX INFO: renamed from: j */
    public final float[] f40698j;

    /* JADX INFO: renamed from: k */
    public final C0951zm f40699k;

    /* JADX INFO: renamed from: l */
    public final C0617qm f40700l;

    /* JADX INFO: renamed from: m */
    public final C0617qm f40701m;

    /* JADX INFO: renamed from: n */
    public final float[] f40702n;

    /* JADX INFO: renamed from: o */
    public float f40703o;

    public xo2(bp2 bp2Var, List list, List list2, pi8 pi8Var, gf1 gf1Var, lf1 lf1Var, LinkedHashSet linkedHashSet) {
        bp2Var.getClass();
        list.getClass();
        list2.getClass();
        pi8Var.getClass();
        linkedHashSet.getClass();
        this.f40689a = bp2Var;
        this.f40690b = list;
        this.f40691c = list2;
        this.f40692d = pi8Var;
        this.f40693e = gf1Var;
        this.f40694f = lf1Var;
        this.f40695g = linkedHashSet;
        this.f40696h = true;
        this.f40697i = zl5.m13028g();
        this.f40698j = l15.m6480a();
        C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
        C0951zm.m13051c(c0951zmM1818a, f95.m3336d(-0.5f, -0.5f, 0.5f, 0.5f, Float.intBitsToFloat(1016296636), Float.intBitsToFloat(1016296636)));
        this.f40699k = c0951zmM1818a;
        C0617qm c0617qmM13028g = zl5.m13028g();
        ((Paint) c0617qmM13028g.f28970b).setAntiAlias(true);
        c0617qmM13028g.m8761l(2);
        this.f40700l = c0617qmM13028g;
        C0617qm c0617qmM13028g2 = zl5.m13028g();
        c0617qmM13028g2.m8759j(jo7.m5801h(4279769372L));
        this.f40701m = c0617qmM13028g2;
        this.f40702n = new float[5];
        this.f40703o = 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public final float m12251a(int i) {
        if (this.f40696h) {
            switch (i) {
                case 0:
                    return 0.0f;
                case 1:
                    return 6800.0f;
                case 2:
                    return 16800.0f;
                case 3:
                    return 19000.0f;
                case 4:
                    return 30000.0f;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    return 31700.0f;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    return 37100.0f;
                default:
                    return 43500.0f;
            }
        }
        oa1 oa1Var = cp2.f4899a;
        if (i == 0) {
            return 0.0f;
        }
        if (i == 1) {
            return 6800.0f;
        }
        if (i == 2) {
            return 16200.0f;
        }
        if (i != 3) {
            return i != 4 ? 38300.0f : 31900.0f;
        }
        return 26500.0f;
    }

    /* JADX INFO: renamed from: b */
    public final void m12252b(md2 md2Var, C0765ul c0765ul, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f3 < 0.1f || f + f3 < 0.0f || f - f3 > 400.0f || f2 + f3 < 0.0f || f2 - f3 > 805.9113f) {
            return;
        }
        x61 x61VarM7923v = md2Var.mo194y0().m7923v();
        x61VarM7923v.mo9341i();
        float[] fArr = this.f40698j;
        l15.m6483d(fArr);
        vz4.m11212z(this.f40698j, f4, f, f2, f6, f5, f3);
        x61VarM7923v.mo9345m(fArr);
        x61VarM7923v.mo9336d(this.f40699k, 1);
        if (c0765ul != null) {
            Bitmap bitmap = c0765ul.f35826a;
            int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
            x61VarM7923v.mo9333a(0.001f, 0.001f);
            float f7 = this.f40703o;
            C0617qm c0617qm = this.f40700l;
            c0617qm.m8757h(f7);
            long width = (((long) ((bitmap.getWidth() - iMin) / 2)) << 32) | (((long) ((bitmap.getHeight() - iMin) / 2)) & 4294967295L);
            long j = iMin;
            x61VarM7923v.mo9338f(c0765ul, width, (j & 4294967295L) | (j << 32), -2143188681204L, 4294967297000L, c0617qm);
            x61VarM7923v = x61VarM7923v;
        } else {
            float f8 = this.f40703o;
            C0617qm c0617qm2 = this.f40701m;
            c0617qm2.m8757h(f8);
            x61VarM7923v.mo9344l(-0.5f, -0.5f, 0.5f, 0.5f, c0617qm2);
            float f9 = f3 * f4;
            bp2 bp2Var = this.f40689a;
            float fMin = Math.min(1.0f, (0.72f * f9) / ((int) (bp2Var.f3078p.f32984c >> 32))) / f9;
            x61VarM7923v.mo9333a(fMin, fMin);
            sw8 sw8Var = bp2Var.f3078p;
            rq4.m9394l(md2Var, sw8Var, 0L, (((long) Float.floatToRawIntBits((-((int) (sw8Var.f32984c >> 32))) * 0.5f)) << 32) | (((long) Float.floatToRawIntBits((-10.0f) * f4)) & 4294967295L), this.f40703o, 242);
        }
        x61VarM7923v.mo9349q();
    }

    /* JADX INFO: renamed from: c */
    public final void m12253c(float f, float f2, md2 md2Var, boolean z) {
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i;
        float f8;
        xo2 xo2Var = this;
        ArrayList arrayList = xo2Var.f40694f.f19665c;
        int i2 = 0;
        while (true) {
            f3 = 1.5f;
            f4 = 55.0f;
            f5 = 77.0f;
            f6 = 60.2f;
            f7 = 20.0f;
            if (i2 >= 6) {
                break;
            }
            float f9 = (i2 * 60.2f) + 20.0f;
            float f10 = 77.0f * f2;
            md2.m7139F0(md2Var, bc1.m1005c(0.3f, bc1.f2451e), (((long) Float.floatToRawIntBits(f9 * f2)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), (((long) Float.floatToRawIntBits((f9 + 55.0f) * f2)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), f2 * 1.5f, 1, 480);
            i2++;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            uf2 uf2Var = (uf2) obj;
            float f11 = f3;
            if (uf2Var.f35594a == lf2.f19672m) {
                float f12 = 0.0f;
                float fM7751j = nv4.m7751j((f / (uf2Var.f35595b + uf2Var.f35596c)) * 6.0f, 0.0f, 6.0f);
                int i4 = 0;
                for (i = 6; i4 < i; i = 6) {
                    float f13 = i4;
                    float f14 = f4;
                    float fM7751j2 = nv4.m7751j(fM7751j - f13, f12, 1.0f);
                    if (fM7751j2 > f12) {
                        f8 = f5;
                        float f15 = (f13 * f6) + f7;
                        float f16 = f8 * f2;
                        md2.m7139F0(md2Var, bc1.m1005c(0.85f, bc1.f2451e), (((long) Float.floatToRawIntBits(f15 * f2)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L), (((long) Float.floatToRawIntBits(((f14 * fM7751j2) + f15) * f2)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L), f2 * f11, 1, 480);
                    } else {
                        f8 = f5;
                    }
                    i4++;
                    f4 = f14;
                    f5 = f8;
                    f12 = 0.0f;
                    f6 = 60.2f;
                    f7 = 20.0f;
                }
                sw8 sw8Var = xo2Var.f40689a.f3077o;
                oa1 oa1Var = cp2.f4899a;
                xo2Var.m12254d(md2Var, sw8Var, 20.0f, 90.0f, f2, 1.0f - cp2.m1992a(f, ((uf2) xb1.m12067r0(arrayList)).f35595b, ((uf2) xb1.m12067r0(arrayList)).f35595b + 1500.0f));
                long j = bc1.f2451e;
                float f17 = 22.0f * f2;
                md2.m7150h0(md2Var, bc1.m1005c(0.2f, j), f17, (((long) Float.floatToRawIntBits(361.0f * f2)) << 32) | (((long) Float.floatToRawIntBits(39.0f * f2)) & 4294967295L), 0.0f, null, 120);
                float f18 = 353.0f * f2;
                float f19 = 31.0f * f2;
                float f20 = 369.0f * f2;
                float f21 = 47.0f * f2;
                float f22 = 2.0f * f2;
                md2.m7139F0(md2Var, j, (((long) Float.floatToRawIntBits(f18)) << 32) | (((long) Float.floatToRawIntBits(f19)) & 4294967295L), (((long) Float.floatToRawIntBits(f20)) << 32) | (((long) Float.floatToRawIntBits(f21)) & 4294967295L), f22, 1, 480);
                md2.m7139F0(md2Var, j, (((long) Float.floatToRawIntBits(f20)) << 32) | (((long) Float.floatToRawIntBits(f19)) & 4294967295L), (((long) Float.floatToRawIntBits(f18)) << 32) | (((long) Float.floatToRawIntBits(f21)) & 4294967295L), f22, 1, 480);
                float f23 = 764.0f * f2;
                md2.m7150h0(md2Var, bc1.m1005c(0.65f, j), f17, (((long) Float.floatToRawIntBits(42.0f * f2)) << 32) | (((long) Float.floatToRawIntBits(f23)) & 4294967295L), 0.0f, null, 120);
                long jM5801h = jo7.m5801h(4279769125L);
                if (z) {
                    C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                    float f24 = 37.0f * f2;
                    c0951zmM1818a.m13056h(f24, 756.0f * f2);
                    c0951zmM1818a.m13055g(49.0f * f2, f23);
                    c0951zmM1818a.m13055g(f24, 772.0f * f2);
                    c0951zmM1818a.m13052d();
                    md2.m7147Z0(md2Var, c0951zmM1818a, jM5801h, 0.0f, null, 60);
                    return;
                }
                float f25 = 38.0f * f2;
                float f26 = 757.0f * f2;
                float f27 = 771.0f * f2;
                float f28 = 3.0f * f2;
                md2.m7139F0(md2Var, jM5801h, (((long) Float.floatToRawIntBits(f25)) << 32) | (((long) Float.floatToRawIntBits(f26)) & 4294967295L), (((long) Float.floatToRawIntBits(f25)) << 32) | (((long) Float.floatToRawIntBits(f27)) & 4294967295L), f28, 0, 496);
                float f29 = 46.0f * f2;
                md2.m7139F0(md2Var, jM5801h, (((long) Float.floatToRawIntBits(f29)) << 32) | (((long) Float.floatToRawIntBits(f26)) & 4294967295L), (((long) Float.floatToRawIntBits(f29)) << 32) | (((long) Float.floatToRawIntBits(f27)) & 4294967295L), f28, 0, 496);
                return;
            }
            xo2Var = this;
            f3 = f11;
        }
        px7.m8571h("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: d */
    public final void m12254d(md2 md2Var, sw8 sw8Var, float f, float f2, float f3, float f4) {
        if (this.f40703o * f4 > 0.0f) {
            rq4.m9394l(md2Var, sw8Var, 0L, (((long) Float.floatToRawIntBits(f * f3)) << 32) | (((long) Float.floatToRawIntBits(f2 * f3)) & 4294967295L), nv4.m7751j(this.f40703o * f4, 0.0f, 1.0f), 242);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m12255e(md2 md2Var, sw8 sw8Var, float f, float f2, float f3, float f4, float f5) {
        if (f4 <= 0.0f || f5 >= 1.0f) {
            return;
        }
        float f6 = f * f3;
        float f7 = (f2 - 3.0f) * f3;
        float f8 = 400.0f * f3;
        float f9 = ((((int) (sw8Var.f32984c & 4294967295L)) / f3) + f2 + 5.0f) * f3;
        oa1 oa1VarMo194y0 = md2Var.mo194y0();
        long jM7889E = oa1VarMo194y0.m7889E();
        oa1VarMo194y0.m7923v().mo9341i();
        try {
            ((ct7) oa1VarMo194y0.f25076j).m2114d(f6, f7, f8, f9, 1);
            float f10 = (((int) (sw8Var.f32984c & 4294967295L)) / f3) + 12.0f;
            m12254d(md2Var, sw8Var, f, (((1.0f - f4) * f10) + f2) - (f10 * f5), f3, 1.0f);
        } finally {
            ov6.m8194v(oa1VarMo194y0, jM7889E);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m12256f(md2 md2Var, float f, float f2, float f3) throws Throwable {
        int i;
        long j;
        oa1 oa1Var;
        long j2;
        long j3;
        long j4;
        float f4;
        float f5;
        String str;
        float f6;
        int i2;
        long j5;
        long j6;
        float f7 = 62.0f * f2;
        float f8 = (-0.08f) * f7;
        bp2 bp2Var = this.f40689a;
        String str2 = bp2Var.f3069g;
        ArrayList arrayList = bp2Var.f3068f;
        int length = str2.length();
        float f9 = 0.0f;
        int i3 = 0;
        while (true) {
            i = 10;
            if (i3 >= length) {
                break;
            }
            int iDigit = Character.digit((int) str2.charAt(i3), 10);
            Integer numValueOf = iDigit >= 0 ? Integer.valueOf(iDigit) : null;
            f9 += (numValueOf == null ? 0.28f * f7 : (int) (((sw8) arrayList.get(numValueOf.intValue())).f32984c >> 32)) + f8;
            i3++;
        }
        float f10 = f9 - f8;
        float fMin = Math.min(1.0f, (360.0f * f2) / f10);
        float f11 = 420.0f * f2;
        oa1 oa1VarMo194y0 = md2Var.mo194y0();
        long jM7889E = oa1VarMo194y0.m7889E();
        oa1VarMo194y0.m7923v().mo9341i();
        try {
            float f12 = 200.0f * f2;
            oa1Var = oa1VarMo194y0;
            try {
                float f13 = 1.0f;
                ((ct7) oa1VarMo194y0.f25076j).m2128u((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), fMin, fMin);
                float f14 = 1.0f - f3;
                float f15 = (0.84f * f14 * f7) + (f11 - (0.76f * f7));
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
                float f16 = (0.08f * f7) + f11;
                oa1 oa1VarMo194y1 = md2Var.mo194y0();
                long jM7889E2 = oa1VarMo194y1.m7889E();
                oa1VarMo194y1.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y1.f25076j).m2114d(0.0f, f15, fIntBitsToFloat, f16, 1);
                    float f17 = f12 - (f10 / 2.0f);
                    String str3 = bp2Var.f3069g;
                    int length2 = str3.length();
                    int i4 = 0;
                    int i5 = 0;
                    while (i5 < length2) {
                        try {
                            int iDigit2 = Character.digit((int) str3.charAt(i5), i);
                            Integer numValueOf2 = Integer.valueOf(iDigit2);
                            if (iDigit2 < 0) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 == null) {
                                f4 = f7;
                                f5 = f8;
                                str = str3;
                                f6 = f14;
                                i2 = length2;
                                j5 = jM7889E;
                                j6 = jM7889E2;
                                f17 = (f7 * 0.28f) + f8 + f17;
                            } else {
                                f4 = f7;
                                f5 = f8;
                                float fIntValue = numValueOf2.intValue() - ((f13 - cp2.f4899a.m7913i(f, (i4 * 85) + 10800.0f, (i4 * 90) + 13000.0f)) * (((i4 % 3) * 5) + 17.0f));
                                int iFloor = (int) Math.floor(fIntValue);
                                float f18 = fIntValue - iFloor;
                                int i6 = -1;
                                while (i6 < 2) {
                                    sw8 sw8Var = (sw8) arrayList.get((((iFloor + i6) % 10) + 10) % 10);
                                    int i7 = iFloor;
                                    float f19 = f14;
                                    int i8 = length2;
                                    float f20 = ((int) (((sw8) arrayList.get(numValueOf2.intValue())).f32984c >> 32)) / ((int) (sw8Var.f32984c >> 32));
                                    oa1 oa1VarMo194y2 = md2Var.mo194y0();
                                    float f21 = f18;
                                    int i9 = i4;
                                    long jM7889E3 = oa1VarMo194y2.m7889E();
                                    oa1VarMo194y2.m7923v().mo9341i();
                                    String str4 = str3;
                                    try {
                                        j3 = jM7889E;
                                        try {
                                            ((ct7) oa1VarMo194y2.f25076j).m2128u((((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), f20, f13);
                                            j4 = jM7889E2;
                                            try {
                                                rq4.m9394l(md2Var, sw8Var, 0L, (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits((f19 * f4) + ((i6 - f21) * f4 * 1.17f) + (f11 - sw8Var.f32985d))) & 4294967295L), this.f40703o, 242);
                                                try {
                                                    oa1VarMo194y2.m7923v().mo9349q();
                                                    oa1VarMo194y2.m7907Y(jM7889E3);
                                                    i6++;
                                                    iFloor = i7;
                                                    f14 = f19;
                                                    length2 = i8;
                                                    f18 = f21;
                                                    str3 = str4;
                                                    i4 = i9;
                                                    jM7889E = j3;
                                                    jM7889E2 = j4;
                                                    f13 = 1.0f;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    j = j3;
                                                    j2 = j4;
                                                    try {
                                                        oa1VarMo194y1.m7923v().mo9349q();
                                                        oa1VarMo194y1.m7907Y(j2);
                                                        throw th;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        ov6.m8194v(oa1Var, j);
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                oa1VarMo194y2.m7923v().mo9349q();
                                                oa1VarMo194y2.m7907Y(jM7889E3);
                                                throw th;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            j4 = jM7889E2;
                                            oa1VarMo194y2.m7923v().mo9349q();
                                            oa1VarMo194y2.m7907Y(jM7889E3);
                                            throw th;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        j3 = jM7889E;
                                    }
                                }
                                str = str3;
                                f6 = f14;
                                i2 = length2;
                                j5 = jM7889E;
                                j6 = jM7889E2;
                                i4++;
                                f17 = ((int) (((sw8) arrayList.get(numValueOf2.intValue())).f32984c >> 32)) + f5 + f17;
                            }
                            i5++;
                            f14 = f6;
                            i = i;
                            f7 = f4;
                            f8 = f5;
                            length2 = i2;
                            str3 = str;
                            jM7889E = j5;
                            jM7889E2 = j6;
                            f13 = 1.0f;
                        } catch (Throwable th6) {
                            th = th6;
                            j3 = jM7889E;
                            j4 = jM7889E2;
                        }
                    }
                    long j7 = jM7889E;
                    long j8 = jM7889E2;
                    try {
                        oa1VarMo194y1.m7923v().mo9349q();
                        oa1VarMo194y1.m7907Y(j8);
                        ov6.m8194v(oa1Var, j7);
                    } catch (Throwable th7) {
                        th = th7;
                        oa1Var = oa1Var;
                        j = j7;
                        ov6.m8194v(oa1Var, j);
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    j = jM7889E;
                    j2 = jM7889E2;
                }
            } catch (Throwable th9) {
                th = th9;
                j = jM7889E;
                oa1Var = oa1Var;
            }
        } catch (Throwable th10) {
            th = th10;
            j = jM7889E;
            oa1Var = oa1VarMo194y0;
        }
    }

    /* JADX INFO: renamed from: g */
    public final float m12257g(int i) {
        if (this.f40696h) {
            switch (i) {
                case 0:
                    return 4800.0f;
                case 1:
                    return 14500.0f;
                case 2:
                    return 18250.0f;
                case 3:
                    return 27300.0f;
                case 4:
                    return 31250.0f;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    return 35900.0f;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    return 40700.0f;
                default:
                    return 48200.0f;
            }
        }
        oa1 oa1Var = cp2.f4899a;
        if (i == 0) {
            return 4800.0f;
        }
        if (i == 1) {
            return 14500.0f;
        }
        if (i == 2) {
            return 24500.0f;
        }
        if (i != 3) {
            return i != 4 ? 43000.0f : 35500.0f;
        }
        return 30700.0f;
    }

    /* JADX INFO: renamed from: h */
    public final int m12258h(float f) {
        boolean z = this.f40696h;
        List list = this.f40691c;
        if (!z) {
            oa1 oa1Var = cp2.f4899a;
            int size = list.size();
            if (f < 6800.0f) {
                return 0;
            }
            if (f < 16200.0f) {
                return 1;
            }
            if (f < 26500.0f || size == 0) {
                return 2;
            }
            if (f >= 31900.0f) {
                return f < 38300.0f ? 4 : 5;
            }
            return 3;
        }
        int size2 = list.size();
        if (f < 6800.0f) {
            return 0;
        }
        if (f < 16800.0f) {
            return 1;
        }
        if (f < 19000.0f) {
            return 2;
        }
        if (f < 30000.0f || size2 == 0) {
            return 3;
        }
        if (f < 31700.0f) {
            return 4;
        }
        if (f < 37100.0f) {
            return 5;
        }
        return f < 43500.0f ? 6 : 7;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x033b  */
    /* JADX INFO: renamed from: i */
    public final void m12259i(md2 md2Var, float f, float f2) throws Throwable {
        List list;
        int i;
        int i2;
        float f3;
        int i3;
        bp2 bp2Var;
        float f4;
        float f5;
        float f6;
        md2 md2Var2;
        float f7;
        float f8;
        boolean z;
        char c;
        int i4;
        float f9;
        int i5;
        float f10;
        pi8 pi8Var;
        float[] fArr;
        int i6;
        int i7;
        int i8;
        oa1 oa1Var;
        long j;
        int i9;
        oa1 oa1Var2;
        long j2;
        long j3;
        float[] fArr2;
        float fM1992a;
        oa1 oa1Var3;
        xo2 xo2Var = this;
        float f11 = f;
        float f12 = xo2Var.f40694f.f19664b;
        List list2 = xo2Var.f40691c;
        if (f11 >= f12) {
            if (f11 < f12 + 900.0f && !list2.isEmpty()) {
                oa1 oa1Var4 = cp2.f4899a;
                float fM1992a2 = cp2.m1992a(f11, f12, 900.0f + f12);
                oa1 oa1VarMo194y0 = md2Var.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2131x((-480.0f) * fM1992a2 * f2, (-52.0f) * fM1992a2 * f2);
                    xo2Var.m12260j(md2Var, f12 - 5200.0f, f2);
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                } catch (Throwable th) {
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                    throw th;
                }
            }
            gf1 gf1Var = xo2Var.f40693e;
            if (gf1Var != null) {
                gf1Var.m4063d(f11, xo2Var.f40703o, md2Var, false);
                return;
            }
            return;
        }
        List list3 = xo2Var.f40690b;
        bp2 bp2Var2 = xo2Var.f40689a;
        if (f11 < 7600.0f) {
            oa1 oa1Var5 = cp2.f4899a;
            float fM7913i = cp2.f4900b.m7913i(f11, 300.0f, 1500.0f);
            float fM1992a3 = cp2.m1992a(f11, 6000.0f, 7400.0f);
            oa1 oa1VarMo194y1 = md2Var.mo194y0();
            i = 0;
            long jM7889E2 = oa1VarMo194y1.m7889E();
            oa1VarMo194y1.m7923v().mo9341i();
            try {
                ct7 ct7Var = (ct7) oa1VarMo194y1.f25076j;
                ct7Var.m2131x((-250.0f) * fM1992a3 * f2, (-360.0f) * fM1992a3 * f2);
                float f13 = (fM1992a3 * 0.22f) + 1.0f;
                ct7Var.m2128u((((long) Float.floatToRawIntBits(200.0f * f2)) << 32) | (((long) Float.floatToRawIntBits(320.0f * f2)) & 4294967295L), f13, f13);
                try {
                    sw8 sw8Var = bp2Var2.f3063a;
                    i2 = 3;
                    int i10 = 1;
                    oa1Var3 = oa1VarMo194y1;
                    try {
                        m12255e(md2Var, sw8Var, (400.0f - (((int) (sw8Var.f32984c >> 32)) / f2)) * 0.5f, 260.0f, f2, fM7913i, 0.0f);
                        ov6.m8194v(oa1Var3, jM7889E2);
                        float[] fArr3 = {86.0f, 300.0f, 349.0f};
                        float[] fArr4 = {631.0f, 196.0f, 620.0f};
                        float[] fArr5 = {116.0f, 86.0f, 96.0f};
                        int iMin = Math.min(3, list3.size());
                        int i11 = 0;
                        while (i11 < iMin) {
                            oa1 oa1Var6 = cp2.f4899a;
                            float f14 = i11;
                            float f15 = 240.0f * f14;
                            float fM7913i2 = cp2.f4899a.m7913i(f11, 1750.0f + f15, f15 + 3050.0f);
                            float f16 = f14 * 90.0f;
                            float fM1992a4 = cp2.m1992a(f11, 6050.0f + f16, f16 + 7350.0f);
                            float f17 = i11 == 0 ? -180.0f : 600.0f;
                            float f18 = (i11 * 90) + 1055.9114f;
                            float f19 = i11 == 0 ? -280.0f : 680.0f;
                            float f20 = i11 == i10 ? -220.0f : 990.0f;
                            C0765ul c0765ul = (C0765ul) list3.get(i11);
                            int i12 = i10;
                            float f21 = fArr3[i11];
                            float fM8174b = ov6.m8174b(f19, f21, fM1992a4, ov6.m8174b(f21, f17, fM7913i2, f17));
                            float f22 = fArr4[i11];
                            int i13 = i11;
                            List list4 = list3;
                            int i14 = iMin;
                            m12252b(md2Var, c0765ul, fM8174b, ov6.m8174b(f20, f22, fM1992a4, ov6.m8174b(f22, f18, fM7913i2, f18)), tc5.m10159b(fM1992a4, 0.2f, 1.0f, ov6.m8198z(fM7913i2, 0.35f, 0.65f, fArr5[i11])), f2, (i11 == 0 ? -9.0f : 7.0f) * (fM7913i2 - fM1992a4), (1.0f - fM7913i2) * (i11 == 0 ? 14.0f : -14.0f));
                            i11 = i13 + 1;
                            iMin = i14;
                            i10 = i12;
                            list3 = list4;
                        }
                        list = list3;
                        i3 = i10;
                        bp2Var = bp2Var2;
                        f3 = 1.0f;
                        sw8 sw8Var2 = bp2Var.f3064b;
                        oa1 oa1Var7 = cp2.f4899a;
                        xo2Var = this;
                        xo2Var.m12255e(md2Var, sw8Var2, 26.0f, 420.0f, f2, cp2.f4900b.m7913i(f11, 3900.0f, 4700.0f), cp2.m1992a(f11, 5900.0f, 6550.0f));
                    } catch (Throwable th2) {
                        th = th2;
                        ov6.m8194v(oa1Var3, jM7889E2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    oa1Var3 = oa1VarMo194y1;
                }
            } catch (Throwable th4) {
                th = th4;
                oa1Var3 = oa1VarMo194y1;
            }
        } else {
            list = list3;
            i = 0;
            i2 = 3;
            f3 = 1.0f;
            i3 = 1;
            bp2Var = bp2Var2;
        }
        mf2 mf2Var = mf2.f22136i;
        LinkedHashSet linkedHashSet = xo2Var.f40695g;
        if (!linkedHashSet.contains(mf2Var) || f11 < 6800.0f || f11 >= 17500.0f) {
            f4 = f3;
        } else {
            for (int i15 = i; i15 < i2; i15++) {
                oa1 oa1Var8 = cp2.f4899a;
                float f23 = i15 * 160.0f;
                float fM7913i3 = cp2.f4900b.m7913i(f11, 7200.0f + f23, f23 + 8150.0f);
                float f24 = i15 * 80;
                xo2Var.m12255e(md2Var, (sw8) bp2Var.f3065c.get(i15), (400.0f - (((int) (((sw8) bp2Var.f3065c.get(i15)).f32984c >> 32)) / f2)) * 0.5f, (i15 * 60) + 300.0f, f2, fM7913i3, cp2.m1992a(f11, 10000.0f + f24, f24 + 10800.0f));
            }
            if (f11 >= 10700.0f) {
                oa1 oa1Var9 = cp2.f4899a;
                float fM7913i4 = cp2.f4899a.m7913i(f11, 10700.0f, 11600.0f);
                float fM1992a5 = cp2.m1992a(f11, 16000.0f, 17300.0f);
                oa1 oa1VarMo194y2 = md2Var.mo194y0();
                long jM7889E3 = oa1VarMo194y2.m7889E();
                oa1VarMo194y2.m7923v().mo9341i();
                try {
                    ct7 ct7Var2 = (ct7) oa1VarMo194y2.f25076j;
                    f4 = f3;
                    ct7Var2.m2131x((-390.0f) * fM1992a5 * f2, (-300.0f) * fM1992a5 * f2);
                    float f25 = 200.0f * f2;
                    float f26 = 420.0f * f2;
                    ct7Var2.m2127t((-8.0f) * fM1992a5, (((long) Float.floatToRawIntBits(f25)) << 32) | (((long) Float.floatToRawIntBits(f26)) & 4294967295L));
                    float f27 = f4 - (fM1992a5 * 0.35f);
                    ct7Var2.m2128u((((long) Float.floatToRawIntBits(f25)) << 32) | (((long) Float.floatToRawIntBits(f26)) & 4294967295L), f27, f27);
                    xo2Var.m12256f(md2Var, f11, f2, fM7913i4);
                    ov6.m8194v(oa1VarMo194y2, jM7889E3);
                    sw8 sw8Var3 = bp2Var.f3067e;
                    if (sw8Var3 != null) {
                        xo2Var.m12255e(md2Var, sw8Var3, (400.0f - (((int) (sw8Var3.f32984c >> 32)) / f2)) * 0.5f, 330.0f, f2, fM7913i4, fM1992a5);
                    }
                    sw8 sw8Var4 = bp2Var.f3066d;
                    xo2Var = this;
                    xo2Var.m12255e(md2Var, sw8Var4, (400.0f - (((int) (sw8Var4.f32984c >> 32)) / f2)) * 0.5f, 455.0f, f2, cp2.f4900b.m7913i(f11, 13300.0f, 13900.0f), cp2.m1992a(f11, 15750.0f, 16350.0f));
                } catch (Throwable th5) {
                    ov6.m8194v(oa1VarMo194y2, jM7889E3);
                    throw th5;
                }
            } else {
                f4 = f3;
            }
        }
        boolean z2 = xo2Var.f40696h;
        if (z2) {
            f5 = f11 - 2800.0f;
            f6 = f11 - 5200.0f;
        } else {
            f5 = f11;
            f6 = f5;
        }
        mf2 mf2Var2 = mf2.f22137j;
        if (!linkedHashSet.contains(mf2Var2) || f5 < 16200.0f || (f5 >= 27950.0f && !list2.isEmpty())) {
            md2Var2 = md2Var;
            f7 = f2;
            f8 = 26500.0f;
            z = z2;
            c = 4;
            i4 = 2;
        } else {
            float f28 = f5 - 16200.0f;
            float fM7913i5 = list2.isEmpty() ? 0.0f : cp2.f4899a.m7913i(f5, 26500.0f, 27950.0f);
            int size = list.size();
            int i16 = size > 3 ? 3 : size;
            int i17 = i16 - 1;
            while (true) {
                fArr2 = xo2Var.f40702n;
                if (-1 >= i17) {
                    break;
                }
                hz0.m4764V(f28, i17, fArr2);
                List list5 = list;
                C0765ul c0765ul2 = (C0765ul) list5.get(i17);
                float f29 = fArr2[i] - (650.0f * fM7913i5);
                float f30 = fArr2[i3] - (35.0f * fM7913i5);
                float fM10159b = tc5.m10159b(fM7913i5, 0.14f, f4, fArr2[2]);
                float f31 = fM7913i5;
                float f32 = fArr2[3];
                float f33 = (12.0f * f31) + fArr2[4];
                xo2Var = this;
                xo2Var.m12252b(md2Var, c0765ul2, f29, f30, fM10159b, f2, f32, f33);
                i17--;
                bp2Var = bp2Var;
                f28 = f28;
                fM7913i5 = f31;
                z2 = z2;
                list = list5;
                f4 = 1.0f;
            }
            float f34 = f28;
            float f35 = fM7913i5;
            z = z2;
            f8 = 26500.0f;
            c = 4;
            i4 = 2;
            bp2 bp2Var3 = bp2Var;
            if (i16 == 0) {
                int i18 = i;
                hz0.m4764V(f34, i18, fArr2);
                m12252b(md2Var, null, fArr2[i18] - (650.0f * f35), fArr2[i3], fArr2[2], f2, 0.0f, 0.0f);
            }
            if (list2.isEmpty()) {
                fM1992a = 0.0f;
            } else {
                oa1 oa1Var10 = cp2.f4899a;
                fM1992a = cp2.m1992a(f5, 26140.0f, 26680.0f);
            }
            sw8 sw8Var5 = bp2Var3.f3070h;
            sw8 sw8Var6 = bp2Var3.f3071i;
            oa1 oa1Var11 = cp2.f4900b;
            m12255e(md2Var, sw8Var5, 26.0f, 526.5f, f2, oa1Var11.m7913i(f34, 5750.0f, 6330.0f), fM1992a);
            m12255e(md2Var, sw8Var6, 26.0f, 556.0f, f2, oa1Var11.m7913i(f34, 5870.0f, 6450.0f), fM1992a);
            md2Var2 = md2Var;
            xo2Var = this;
            xo2Var.m12255e(md2Var2, bp2Var3.f3072j, 26.0f, (((int) (sw8Var6.f32984c & 4294967295L)) / f2) + 556.0f + 12.0f, f2, oa1Var11.m7913i(f34, 6550.0f, 7130.0f), fM1992a);
            f7 = f2;
        }
        if (f6 >= f8 && !list2.isEmpty()) {
            xo2Var.m12260j(md2Var2, f6, f7);
        }
        if (!z) {
            return;
        }
        float f36 = 30000.0f;
        if (f11 < 30000.0f && !linkedHashSet.contains(mf2Var2)) {
            return;
        }
        float f37 = xo2Var.f40703o;
        int size2 = list2.size();
        pi8 pi8Var2 = xo2Var.f40692d;
        float[] fArr6 = pi8Var2.f27354b;
        int i19 = size2 > 0 ? i3 : 0;
        int i20 = 0;
        while (true) {
            if (i20 == 0) {
                f9 = 16800.0f;
                i5 = i3;
            } else {
                f9 = f36;
                i5 = 3;
            }
            if (f11 >= f9) {
                if (f11 >= (i20 == 0 ? i5 == 3 ? 21420.0f : 19900.0f : 33150.0f)) {
                    f10 = f37;
                    pi8Var = pi8Var2;
                    fArr = fArr6;
                    i7 = i19;
                    i8 = i20;
                    i6 = i3;
                } else {
                    float f38 = f7 * 140.0f;
                    float f39 = f7 * 400.0f;
                    float f40 = f7 * 717.0f;
                    oa1 oa1VarMo194y3 = md2Var2.mo194y0();
                    long jM7889E4 = oa1VarMo194y3.m7889E();
                    oa1VarMo194y3.m7923v().mo9341i();
                    try {
                        ((ct7) oa1VarMo194y3.f25076j).m2114d(0.0f, f38, f39, f40, 1);
                        int i21 = 0;
                        while (true) {
                            i9 = i4;
                            if (i21 >= i9) {
                                break;
                            }
                            nv4.m7737A(f11, i20, i5, i21, pi8Var2.f27354b);
                            sw8 sw8Var7 = (sw8) ((List) pi8Var2.f27353a.get(i20)).get(i21);
                            pi8 pi8Var3 = pi8Var2;
                            long j4 = sw8Var7.f32984c;
                            int i22 = i21;
                            int i23 = (int) (j4 >> 32);
                            float f41 = i23;
                            float f42 = f41 / f7;
                            int i24 = (int) (j4 & 4294967295L);
                            float f43 = i24;
                            float f44 = f43 / f7;
                            float f45 = (fArr6[0] + (i5 == 2 ? i22 == 0 ? (f42 * 0.5f) + 26.0f : 374.0f - (f42 * 0.5f) : 200.0f)) - 200.0f;
                            float f46 = fArr6[i3];
                            oa1 oa1Var12 = oa1VarMo194y3;
                            try {
                                oa1 oa1VarMo194y4 = md2Var.mo194y0();
                                long jM7889E5 = oa1VarMo194y4.m7889E();
                                oa1VarMo194y4.m7923v().mo9341i();
                                try {
                                    ct7 ct7Var3 = (ct7) oa1VarMo194y4.f25076j;
                                    oa1Var2 = oa1VarMo194y4;
                                    long j5 = jM7889E4;
                                    try {
                                        ct7Var3.m2131x(f45 * f2, f46 * f2);
                                        i4 = 2;
                                        float f47 = fArr6[2];
                                        ct7Var3.m2128u(0L, f47, f47);
                                        int i25 = i3;
                                        if (i5 == i25) {
                                            float f48 = (-i24) * 0.5f;
                                            try {
                                                j3 = jM7889E5;
                                                oa1Var = oa1Var12;
                                                try {
                                                    rq4.m9394l(md2Var, sw8Var7, 0L, (((long) Float.floatToRawIntBits((-i23) * 0.5f)) << 32) | (((long) Float.floatToRawIntBits(f48)) & 4294967295L), nv4.m7751j(fArr6[c] * f37, 0.0f, 1.0f), 242);
                                                    jM7889E5 = j3;
                                                    j = j5;
                                                    try {
                                                        oa1Var2.m7923v().mo9349q();
                                                        oa1Var2.m7907Y(jM7889E5);
                                                        i21 = i22 + 1;
                                                        i20 = i20;
                                                        f11 = f;
                                                        oa1VarMo194y3 = oa1Var;
                                                        jM7889E4 = j;
                                                        fArr6 = fArr6;
                                                        i5 = i5;
                                                        pi8Var2 = pi8Var3;
                                                        i3 = i25;
                                                        f37 = f37;
                                                        i19 = i19;
                                                        f7 = f2;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        ov6.m8194v(oa1Var, j);
                                                        throw th;
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    jM7889E5 = j3;
                                                    oa1Var2 = oa1Var2;
                                                    j = j5;
                                                    oa1Var2.m7923v().mo9349q();
                                                    oa1Var2.m7907Y(jM7889E5);
                                                    throw th;
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                j3 = jM7889E5;
                                                oa1Var = oa1Var12;
                                            }
                                        } else {
                                            oa1Var = oa1Var12;
                                            float f49 = (-i23) * 0.5f;
                                            float f50 = 4.0f * f2;
                                            float f51 = f49 - f50;
                                            float f52 = (-i24) * 0.5f;
                                            float f53 = f52 - f50;
                                            float f54 = (f41 * 0.5f) + f50;
                                            float f55 = (f43 * 0.5f) + f50;
                                            try {
                                                oa1 oa1VarMo194y5 = md2Var.mo194y0();
                                                long jM7889E6 = oa1VarMo194y5.m7889E();
                                                oa1VarMo194y5.m7923v().mo9341i();
                                                try {
                                                    ((ct7) oa1VarMo194y5.f25076j).m2114d(f51, f53, f54, f55, 1);
                                                    j = j5;
                                                    j2 = jM7889E6;
                                                    jM7889E5 = jM7889E5;
                                                    try {
                                                        rq4.m9394l(md2Var, sw8Var7, 0L, (((long) Float.floatToRawIntBits(f49)) << 32) | (((long) Float.floatToRawIntBits(((f44 + 12.0f) * (1.0f - fArr6[3]) * f2) + f52)) & 4294967295L), nv4.m7751j(fArr6[c] * f37, 0.0f, 1.0f), 242);
                                                        try {
                                                            oa1VarMo194y5.m7923v().mo9349q();
                                                            oa1VarMo194y5.m7907Y(j2);
                                                            oa1Var2.m7923v().mo9349q();
                                                            oa1Var2.m7907Y(jM7889E5);
                                                            i21 = i22 + 1;
                                                            i20 = i20;
                                                            f11 = f;
                                                            oa1VarMo194y3 = oa1Var;
                                                            jM7889E4 = j;
                                                            fArr6 = fArr6;
                                                            i5 = i5;
                                                            pi8Var2 = pi8Var3;
                                                            i3 = i25;
                                                            f37 = f37;
                                                            i19 = i19;
                                                            f7 = f2;
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            oa1Var2 = oa1Var2;
                                                            oa1Var2.m7923v().mo9349q();
                                                            oa1Var2.m7907Y(jM7889E5);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                        try {
                                                            oa1VarMo194y5.m7923v().mo9349q();
                                                            oa1VarMo194y5.m7907Y(j2);
                                                            throw th;
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                        }
                                                    }
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    jM7889E5 = jM7889E5;
                                                    j2 = jM7889E6;
                                                    j = j5;
                                                }
                                            } catch (Throwable th13) {
                                                th = th13;
                                                jM7889E5 = jM7889E5;
                                                oa1Var2 = oa1Var2;
                                                j = j5;
                                            }
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        oa1Var2 = oa1Var2;
                                        j = j5;
                                        oa1Var = oa1Var12;
                                    }
                                } catch (Throwable th15) {
                                    th = th15;
                                    oa1Var2 = oa1VarMo194y4;
                                    j = jM7889E4;
                                }
                                oa1Var2.m7923v().mo9349q();
                                oa1Var2.m7907Y(jM7889E5);
                                throw th;
                            } catch (Throwable th16) {
                                th = th16;
                                oa1Var = oa1Var12;
                                j = jM7889E4;
                                ov6.m8194v(oa1Var, j);
                                throw th;
                            }
                        }
                        i4 = i9;
                        f10 = f37;
                        pi8Var = pi8Var2;
                        fArr = fArr6;
                        i6 = i3;
                        ov6.m8194v(oa1VarMo194y3, jM7889E4);
                        i8 = i20;
                        i7 = i19;
                    } catch (Throwable th17) {
                        th = th17;
                        oa1Var = oa1VarMo194y3;
                    }
                }
            } else {
                f10 = f37;
                pi8Var = pi8Var2;
                fArr = fArr6;
                i6 = i3;
                i7 = i19;
                i8 = i20;
            }
            if (i8 == i7) {
                return;
            }
            i20 = i8 + 1;
            md2Var2 = md2Var;
            f11 = f;
            f7 = f2;
            i19 = i7;
            fArr6 = fArr;
            pi8Var2 = pi8Var;
            i3 = i6;
            f37 = f10;
            f36 = 30000.0f;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12260j(md2 md2Var, float f, float f2) {
        float f3;
        float fM1992a;
        float[] fArr;
        float fM8174b;
        float[] fArr2;
        float f4;
        float fM8198z;
        float f5 = f - 26500.0f;
        List list = this.f40691c;
        int size = list.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            int size2 = list.size();
            float[] fArr3 = hz0.f13530w;
            float[] fArr4 = hz0.f13529v;
            int iM7752k = nv4.m7752k(i2, i, 4);
            oa1 oa1Var = cp2.f4899a;
            float fM7913i = cp2.f4899a.m7913i(f5, 0.0f, 1450.0f);
            float f6 = iM7752k;
            float f7 = 95.0f * f6;
            int i3 = i;
            float fM1992a2 = cp2.m1992a(f5, f7 + 5400.0f, f7 + 7400.0f);
            float f8 = f6 * 65.0f;
            float fM1992a3 = cp2.m1992a(f5, f8 + 11800.0f, f8 + 14200.0f);
            float fM1992a4 = cp2.m1992a(f5, 7400.0f, 11800.0f);
            if (iM7752k == 0) {
                fM1992a = 0.0f;
                f3 = 1.0f;
            } else {
                float f9 = (iM7752k - 1) * 1100.0f;
                f3 = 1.0f;
                fM1992a = (1.0f - cp2.m1992a(f5, 7900.0f + f9, f9 + 8650.0f)) * cp2.m1992a(f5, f9 + 6800.0f, f9 + 7550.0f);
            }
            if (iM7752k == 0) {
                fArr = fArr3;
                fM8174b = ov6.m8174b(f3, fM7913i, 512.0f, 200.0f);
            } else {
                fArr = fArr3;
                fM8174b = iM7752k % 2 == 0 ? -250.0f : 650.0f;
            }
            if (iM7752k == 0) {
                fArr2 = fArr4;
                float fM8174b2 = ov6.m8174b(1.0f, fM7913i, 35.0f, 312.31528f);
                fM8198z = ov6.m8198z(fM7913i, 0.12f, 0.88f, 356.65027f);
                f4 = fM8174b2;
            } else {
                fArr2 = fArr4;
                f4 = fArr2[iM7752k] + 160.0f;
                fM8198z = fArr[iM7752k] * 0.75f;
            }
            float f10 = (0.22f * fM1992a4) + 1.0f;
            float fM8174b3 = ov6.m8174b(hz0.f13528u[iM7752k], 200.0f, f10, 200.0f) - (24.0f * fM1992a4);
            int i4 = iM7752k % 2;
            float f11 = i4 == 0 ? 8.0f : -8.0f;
            float f12 = fArr2[iM7752k];
            int i5 = size;
            float fM8174b4 = ov6.m8174b(f12, 450.0f, f10, 450.0f) - (80.0f * fM1992a4);
            float f13 = fArr[iM7752k] * f10;
            float f14 = f5;
            float fM8198z2 = ov6.m8198z(fM1992a, 0.25f, 1.0f, f13);
            float fM8174b5 = ov6.m8174b((f11 * fM1992a) + fM8174b3, fM8174b, fM1992a2, fM8174b);
            float fM8174b6 = ov6.m8174b(fM8174b4, f4, fM1992a2, f4) - (((float) Math.pow((float) Math.sin(3.1415927f * fM1992a2), 2.0d)) * 45.0f);
            float fM8174b7 = ov6.m8174b(fM8198z2, fM8198z, fM1992a2, fM8198z);
            float fM8174b8 = ov6.m8174b(87.0f, fM8174b5, fM1992a3, fM8174b5);
            float[] fArr5 = this.f40702n;
            fArr5[i3] = fM8174b8;
            fArr5[1] = (((((5 - nv4.m7752k(size2, 1, 5)) * 25.0f) + ((i2 * 100.0f) + 250.0f)) - fM8174b6) * fM1992a3) + fM8174b6;
            fArr5[2] = ov6.m8174b(76.0f, fM8174b7, fM1992a3, fM8174b7);
            float f15 = 1.0f - fM1992a3;
            fArr5[3] = (i4 == 0 ? -4.0f : 4.0f) * fM1992a2 * f15;
            fArr5[4] = (iM7752k == 0 ? 1.0f - fM7913i : 1.0f - fM1992a2) * (-12.0f) * f15;
            m12252b(md2Var, (C0765ul) list.get(i2), fArr5[i3], fArr5[1], fArr5[2], f2, fArr5[3], fArr5[4]);
            i2++;
            i = i3;
            f5 = f14;
            size = i5;
        }
        float f16 = f5;
        oa1 oa1Var2 = cp2.f4899a;
        float fM1992a5 = cp2.m1992a(f, 31550.0f, 32150.0f);
        bp2 bp2Var = this.f40689a;
        float f17 = (((int) (((sw8) bp2Var.f3074l.get(i)).f32984c & 4294967295L)) / f2) + 556.0f + 12.0f;
        m12255e(md2Var, (sw8) bp2Var.f3073k.get(0), 26.0f, 526.5f, f2, cp2.m1993b(0, f), fM1992a5);
        m12255e(md2Var, (sw8) bp2Var.f3074l.get(0), 26.0f, 556.0f, f2, cp2.m1993b(1, f), fM1992a5);
        m12255e(md2Var, (sw8) bp2Var.f3075m.get(0), 26.0f, f17, f2, cp2.m1993b(2, f), fM1992a5);
        m12255e(md2Var, (sw8) bp2Var.f3076n.get(0), 26.0f, f17 + 25.0f, f2, cp2.m1993b(3, f), fM1992a5);
        m12255e(md2Var, bp2Var.f3079q, 22.0f, 139.0f, f2, cp2.f4900b.m7913i(f16, 13700.0f, 14350.0f), 0.0f);
        int size3 = list.size();
        for (int i6 = 0; i6 < size3; i6++) {
            float f18 = i6;
            float f19 = f18 * 95.0f;
            float fM7913i2 = cp2.f4900b.m7913i(f16, 14100.0f + f19, f19 + 14700.0f);
            float fM7752k = ((5 - nv4.m7752k(list.size(), 1, 5)) * 25.0f) + (f18 * 100.0f) + 250.0f;
            m12255e(md2Var, (sw8) bp2Var.f3082t.get(i6), 17.0f, fM7752k - 9.0f, f2, fM7913i2, 0.0f);
            sw8 sw8Var = (sw8) bp2Var.f3080r.get(i6);
            sw8 sw8Var2 = (sw8) bp2Var.f3081s.get(i6);
            float f20 = fM7752k - ((((((int) (sw8Var.f32984c & 4294967295L)) + ((int) (sw8Var2.f32984c & 4294967295L))) / f2) + 7.0f) * 0.5f);
            m12255e(md2Var, sw8Var, 142.0f, f20, f2, fM7913i2, 0.0f);
            m12255e(md2Var, sw8Var2, 142.0f, (((int) (sw8Var.f32984c & 4294967295L)) / f2) + f20 + 7.0f, f2, fM7913i2, 0.0f);
        }
    }
}
