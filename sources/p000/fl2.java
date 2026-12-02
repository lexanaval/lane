package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fl2 {

    /* JADX INFO: renamed from: a */
    public static final bp4 f9553a;

    /* JADX INFO: renamed from: b */
    public static final ArrayList f9554b;

    /* JADX INFO: renamed from: c */
    public static final long f9555c;

    /* JADX INFO: renamed from: d */
    public static final long f9556d;

    /* JADX INFO: renamed from: e */
    public static final long f9557e;

    static {
        bp4 bp4VarM13037p = zl5.m13037p();
        for (int i = 0; i < 132; i++) {
            float f = i;
            float f2 = ((f / 132.0f) * 0.84f) + 0.11f;
            double d = f * 0.34f;
            float fSin = (float) Math.sin(d);
            if (fSin >= -0.14f) {
                float fPow = ((float) Math.pow(1.0f - f2, 0.8600000143051147d)) * 0.345f;
                bp4VarM13037p.add(new o11(((float) Math.cos(d)) * fPow, f2 - 0.025f, fSin * fPow, (m3572b(i + 99) * 0.5f) + 0.65f));
            }
        }
        f9553a = zl5.m13034m(bp4VarM13037p);
        ArrayList arrayList = new ArrayList(112);
        int i2 = 0;
        while (i2 < 112) {
            arrayList.add(new nw2(m3572b((i2 * 11) + 91), m3572b((i2 * 19) + 41), m3572b((i2 * 17) + 201) * 6.2831855f, (m3572b((i2 * 21) + 71) * 0.65f) + 0.65f, (i2 < 0 || i2 >= 65) ? (65 > i2 || i2 >= 103) ? 2 : 1 : 0));
            i2++;
        }
        f9554b = arrayList;
        f9555c = jo7.m5801h(4291420402L);
        f9556d = jo7.m5801h(4294958753L);
        f9557e = jo7.m5801h(4293622315L);
    }

    /* JADX INFO: renamed from: a */
    public static final void m3571a(md2 md2Var, eo9 eo9Var, boolean z) {
        float f = eo9Var.f8145d;
        int i = eo9Var.f8143b;
        float f2 = f * eo9Var.f8148g;
        if (f2 > 0.0f) {
            ArrayList arrayList = f9554b;
            int size = i == 0 ? 83 : arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                nw2 nw2Var = (nw2) arrayList.get(i2);
                byte b = nw2Var.f24478c;
                float f3 = nw2Var.f24480e;
                if ((b == 2) == z) {
                    float f4 = eo9Var.f8142a;
                    float f5 = b;
                    float f6 = (((((((b * b) * 4.0f) + ((13.0f * f5) + 7.0f)) * f4) * f3) + (nw2Var.f24477b * 1050.0f)) % 1050.0f) - 125.0f;
                    float fSin = (((((f5 * 7.0f) + 9.0f) * ((float) Math.sin(ov6.m8198z(f5, 0.07f, 0.23f, f4) + nw2Var.f24479d))) + ((((1.8f * f5) + 2.0f) * f4) + (nw2Var.f24476a * 590.0f))) % 590.0f) - 95.0f;
                    if (fSin >= -8.0f && f6 >= -8.0f && fSin <= 408.0f && f6 <= 814.0f) {
                        float f7 = (b != 0 ? b != 1 ? 5.5f : 1.45f : 0.65f) * f3;
                        float f8 = i == 2 ? 160.0f : 555.0f;
                        float fM7751j = (1.0f - ((nv4.m7751j(((f8 + 170.0f) - f6) / 30.0f, 0.0f, 1.0f) * nv4.m7751j(((f6 - f8) + 25.0f) / 25.0f, 0.0f, 1.0f)) * 0.66f)) * f2 * (i == 0 ? 0.72f : 1.0f);
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fSin)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
                        long j = f9555c;
                        if (z) {
                            md2.m7150h0(md2Var, j, f7, jFloatToRawIntBits, 0.035f * fM7751j, null, 112);
                            md2.m7150h0(md2Var, j, f7 * 0.65f, jFloatToRawIntBits, fM7751j * 0.08f, null, 112);
                        } else {
                            md2.m7150h0(md2Var, j, f7 * 0.76f, jFloatToRawIntBits, fM7751j * (b == 0 ? 0.25f : 0.55f), null, 112);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final float m3572b(int i) {
        int i2 = (i * 747796405) + 289133645;
        return (((i2 ^ (i2 >>> 16)) * 277803737) >>> 8) / 1.6777215E7f;
    }
}
