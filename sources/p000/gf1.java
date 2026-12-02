package p000;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gf1 {

    /* JADX INFO: renamed from: a */
    public final qf2 f10993a;

    /* JADX INFO: renamed from: b */
    public final lf1 f10994b;

    /* JADX INFO: renamed from: c */
    public final Map f10995c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f10996d;

    /* JADX INFO: renamed from: e */
    public final float f10997e;

    /* JADX INFO: renamed from: f */
    public float f10998f;

    /* JADX INFO: renamed from: g */
    public final C0617qm f10999g;

    /* JADX INFO: renamed from: h */
    public final float[] f11000h;

    /* JADX INFO: renamed from: i */
    public final C0951zm f11001i;

    /* JADX INFO: renamed from: j */
    public final C0951zm f11002j;

    /* JADX INFO: renamed from: k */
    public final C0951zm f11003k;

    /* JADX INFO: renamed from: l */
    public final LinkedHashMap f11004l;

    public gf1(qf2 qf2Var, lf1 lf1Var, Map map, LinkedHashMap linkedHashMap, float f) {
        qf2Var.getClass();
        this.f10993a = qf2Var;
        this.f10994b = lf1Var;
        this.f10995c = map;
        this.f10996d = linkedHashMap;
        this.f10997e = f;
        this.f10998f = 1.0f;
        C0617qm c0617qmM13028g = zl5.m13028g();
        ((Paint) c0617qmM13028g.f28970b).setAntiAlias(true);
        c0617qmM13028g.m8761l(2);
        this.f10999g = c0617qmM13028g;
        this.f11000h = l15.m6480a();
        C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
        RectF rectF = c0951zmM1818a.f43577b;
        if (rectF == null) {
            rectF = new RectF();
            c0951zmM1818a.f43577b = rectF;
        }
        rectF.set(-0.5f, -0.5f, 0.5f, 0.5f);
        Path path = c0951zmM1818a.f43576a;
        RectF rectF2 = c0951zmM1818a.f43577b;
        rectF2.getClass();
        Path.Direction direction = Path.Direction.CCW;
        path.addOval(rectF2, direction);
        this.f11001i = c0951zmM1818a;
        C0951zm c0951zmM1818a2 = AbstractC0100cn.m1818a();
        C0951zm.m13051c(c0951zmM1818a2, f95.m3336d(-0.5f, -0.5f, 0.5f, 0.5f, Float.intBitsToFloat(1014350479), Float.intBitsToFloat(1014350479)));
        this.f11002j = c0951zmM1818a2;
        C0951zm c0951zmM1818a3 = AbstractC0100cn.m1818a();
        RectF rectF3 = c0951zmM1818a3.f43577b;
        if (rectF3 == null) {
            rectF3 = new RectF();
            c0951zmM1818a3.f43577b = rectF3;
        }
        rectF3.set(-0.5f, -0.5f, 0.5f, 0.5f);
        Path path2 = c0951zmM1818a3.f43576a;
        RectF rectF4 = c0951zmM1818a3.f43577b;
        rectF4.getClass();
        path2.addOval(rectF4, direction);
        this.f11003k = c0951zmM1818a3;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(s05.m9521t(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            C0765ul c0765ul = (C0765ul) entry.getValue();
            int width = c0765ul.f35826a.getWidth();
            int height = c0765ul.f35826a.getHeight();
            if (width <= 0 || height <= 0) {
                fr2.m3618q("Failed requirement.");
                throw null;
            }
            int iMin = Math.min(width, height);
            int i = (width - iMin) / 2;
            int i2 = (height - iMin) / 2;
            linkedHashMap2.put(key, new t04(i, i2, i + iMin, iMin + i2));
        }
        this.f11004l = linkedHashMap2;
    }

    /* JADX INFO: renamed from: j */
    public static void m4059j(gf1 gf1Var, md2 md2Var, String str, float f, float f2, float f3, float f4) {
        float f5 = gf1Var.f10997e;
        sw8 sw8Var = (sw8) gf1Var.f10995c.get(str);
        if (sw8Var != null) {
            long j = sw8Var.f32984c;
            float fM7913i = cp2.f4900b.m7913i(f2, f3, f4);
            if (fM7913i <= 0.0f) {
                return;
            }
            float f6 = (f - 2.0f) * f5;
            float f7 = 400.0f * f5;
            float f8 = ((int) (j & 4294967295L)) / f5;
            float f9 = (f8 + f + 2.0f) * f5;
            oa1 oa1VarMo194y0 = md2Var.mo194y0();
            long jM7889E = oa1VarMo194y0.m7889E();
            oa1VarMo194y0.m7923v().mo9341i();
            try {
                ((ct7) oa1VarMo194y0.f25076j).m2114d(0.0f, f6, f7, f9, 1);
                gf1Var.m4065f(md2Var, str, 22.0f, ((f8 + 6.0f) * (1.0f - fM7913i)) + f, 1.0f, false);
            } finally {
                ov6.m8194v(oa1VarMo194y0, jM7889E);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4060a(md2 md2Var, float f) {
        md2 md2Var2;
        ch2 ch2Var;
        float f2 = this.f10997e;
        ArrayList arrayList = this.f10993a.f28700a.f16298g;
        oa1 oa1Var = cp2.f4899a;
        float f3 = 1.0f;
        float fM1992a = 1.0f - cp2.m1992a(f, 2000.0f, 2800.0f);
        oa1 oa1VarMo194y0 = md2Var.mo194y0();
        long jM7889E = oa1VarMo194y0.m7889E();
        oa1VarMo194y0.m7923v().mo9341i();
        try {
            float f4 = 1.0f - fM1992a;
            ((ct7) oa1VarMo194y0.f25076j).m2131x((-430.0f) * f4 * f2, f4 * (-70.0f) * f2);
            m4065f(md2Var, "who", 28.0f, 160.0f, cp2.m1992a(f, 100.0f, 900.0f) * fM1992a, false);
            oa1VarMo194y0.m7923v().mo9349q();
            oa1VarMo194y0.m7907Y(jM7889E);
            int size = arrayList.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    String str = ((if2) arrayList.get(size)).f14471a;
                    float f5 = size * 150.0f;
                    float fM7913i = cp2.f4899a.m7913i(f, 1700.0f + f5, f5 + 4300.0f);
                    oa1 oa1Var2 = cp2.f4899a;
                    float fM1992a2 = cp2.m1992a(f, 4600.0f, 7300.0f);
                    int i2 = size % 5;
                    float f6 = new float[]{206.0f, 68.0f, 332.0f, 94.0f, 308.0f}[i2];
                    float f7 = new float[]{412.0f, 235.0f, 568.0f, 632.0f, 210.0f}[i2];
                    float f8 = size == 0 ? 206.0f : new float[]{0.0f, 102.0f, 148.0f, 90.0f, 82.0f}[i2];
                    int i3 = size % 2;
                    float f9 = i3 == 0 ? 590.0f : -190.0f;
                    float fM8174b = ov6.m8174b(f6, f9, fM7913i, f9);
                    float f10 = f3 - fM7913i;
                    float f11 = f3;
                    float f12 = (390.0f * f10) + f7;
                    if (size == 0) {
                        ch2Var = new ch2(200.0f, 390.0f, 356.64f, 0.0f, 24);
                    } else {
                        ch2Var = new ch2(i3 == 0 ? 650.0f : -250.0f, f7 - 180.0f, f8 * 0.55f, 0.0f, 24);
                    }
                    float fM8174b2 = ov6.m8174b(ch2Var.f4277a, f6, fM1992a2, fM8174b);
                    float fM8174b3 = ov6.m8174b(ch2Var.f4278b, f7, fM1992a2, f12);
                    float fM8174b4 = ov6.m8174b(ch2Var.f4279c, f8, fM1992a2, ov6.m8198z(fM7913i, 0.45f, 0.55f, f8));
                    float f13 = f11 - fM1992a2;
                    md2Var2 = md2Var;
                    m4061b(md2Var2, str, new ch2(fM8174b2, fM8174b3, fM8174b4, (i3 == 0 ? 12.0f : -12.0f) * f10 * f13, f10 * 30.0f * f13), true);
                    if (i < 0) {
                        break;
                    }
                    f3 = f11;
                    size = i;
                }
            } else {
                md2Var2 = md2Var;
            }
            m4059j(this, md2Var2, "artist-category", 584.0f, f, 7500.0f, 8070.0f);
            m4059j(this, md2Var, "artist-name", 608.0f, f, 7670.0f, 8300.0f);
            Object obj = this.f10995c.get("artist-name");
            obj.getClass();
            m4059j(this, md2Var, "artist-fact", (((int) (((sw8) obj).f32984c & 4294967295L)) / f2) + 608.0f + 8.0f, f, 8430.0f, 9030.0f);
        } catch (Throwable th) {
            ov6.m8194v(oa1VarMo194y0, jM7889E);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4061b(md2 md2Var, String str, ch2 ch2Var, boolean z) {
        float f = ch2Var.f4279c;
        if (f >= 0.1f) {
            float f2 = ch2Var.f4277a;
            if (f2 + f < 0.0f || f2 - f > 400.0f) {
                return;
            }
            float f3 = ch2Var.f4278b;
            if (f3 + f < 0.0f || f3 - f > 806.0f) {
                return;
            }
            x61 x61VarM7923v = md2Var.mo194y0().m7923v();
            x61VarM7923v.mo9341i();
            float[] fArr = this.f11000h;
            l15.m6483d(fArr);
            vz4.m11212z(this.f11000h, this.f10997e, ch2Var.f4277a, ch2Var.f4278b, ch2Var.f4281e, ch2Var.f4280d, ch2Var.f4279c);
            x61VarM7923v.mo9345m(fArr);
            x61VarM7923v.mo9336d(z ? this.f11001i : this.f11002j, 1);
            C0765ul c0765ul = (C0765ul) this.f10996d.get(str);
            C0617qm c0617qm = this.f10999g;
            if (c0765ul != null) {
                Bitmap bitmap = c0765ul.f35826a;
                int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
                x61VarM7923v.mo9333a(0.001f, 0.001f);
                c0617qm.m8757h(this.f10998f);
                long width = (((long) ((bitmap.getWidth() - iMin) / 2)) << 32) | (((long) ((bitmap.getHeight() - iMin) / 2)) & 4294967295L);
                long j = iMin;
                x61VarM7923v.mo9338f(c0765ul, width, (j << 32) | (j & 4294967295L), -2143188681204L, 4294967297000L, c0617qm);
            } else {
                c0617qm.m8759j(jo7.m5801h(4280427302L));
                c0617qm.m8757h(this.f10998f);
                x61VarM7923v.mo9344l(-0.5f, -0.5f, 0.5f, 0.5f, c0617qm);
                c0617qm.m8759j(jo7.m5801h(4285164400L));
                c0617qm.m8757h(this.f10998f);
                x61VarM7923v.mo9335c(0.1f, 3184315597L, c0617qm);
                x61VarM7923v.mo9339g(-0.2f, 0.05f, 0.2f, 0.42f, c0617qm);
            }
            x61VarM7923v.mo9349q();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4062c(md2 md2Var, float f) {
        float f2;
        float f3;
        float f4 = this.f10997e;
        if (f < 4700.0f) {
            oa1 oa1Var = cp2.f4899a;
            float fM1992a = cp2.m1992a(f, 3400.0f, 4700.0f);
            oa1 oa1VarMo194y0 = md2Var.mo194y0();
            long jM7889E = oa1VarMo194y0.m7889E();
            oa1VarMo194y0.m7923v().mo9341i();
            try {
                ((ct7) oa1VarMo194y0.f25076j).m2131x((-430.0f) * fM1992a * f4, (-35.0f) * fM1992a * f4);
                m4059j(this, md2Var, "new-heading", 150.0f, f, 0.0f, 800.0f);
                ov6.m8194v(oa1VarMo194y0, jM7889E);
            } catch (Throwable th) {
                ov6.m8194v(oa1VarMo194y0, jM7889E);
                throw th;
            }
        }
        List listM12033M0 = xb1.m12033M0(this.f10993a.f28700a.f16303l, 2);
        int size = listM12033M0.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                String str = ((xf2) listM12033M0.get(size)).f40225a;
                float f5 = size * 350;
                float fM7913i = cp2.f4899a.m7913i(f, 1400.0f + f5, f5 + 3900.0f);
                oa1 oa1Var2 = cp2.f4899a;
                float fM1992a2 = cp2.m1992a(f, 4200.0f, 6100.0f);
                if (size == 0) {
                    f2 = 270.0f;
                    f3 = 390.0f;
                } else {
                    f2 = 100.0f;
                    f3 = 560.0f;
                }
                m4061b(md2Var, str, new ch2(((size == 0 ? 200.0f - f2 : -300.0f) * fM1992a2) + f2, ((size == 0 ? 360.0f - f3 : -180.0f) * fM1992a2) + f3, ((size == 0 ? 136.64f : -80.0f) * fM1992a2) + ((size == 0 ? 220.0f : 125.0f) * fM7913i), (1.0f - fM1992a2) * (size == 0 ? -10.0f : 14.0f), (1.0f - fM7913i) * 60.0f), true);
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        m4059j(this, md2Var, "discovery-name", 570.0f, f, 6100.0f, 6750.0f);
        Object obj = this.f10995c.get("discovery-name");
        obj.getClass();
        m4059j(this, md2Var, "discovery-subtitle", (((int) (((sw8) obj).f32984c & 4294967295L)) / f4) + 570.0f + 12.0f, f, 6800.0f, 7350.0f);
    }

    /* JADX INFO: renamed from: d */
    public final void m4063d(float f, float f2, md2 md2Var, boolean z) {
        float f3;
        float fM1992a;
        lf2 lf2Var;
        this.f10998f = f2;
        lf1 lf1Var = this.f10994b;
        uf2 uf2VarM6793a = lf1Var.m6793a(f);
        lf2 lf2Var2 = lf2.f19673n;
        lf2 lf2Var3 = lf2.f19672m;
        if (!z || (lf2Var = uf2VarM6793a.f35594a) == lf2Var3 || lf2Var == lf2Var2) {
            f3 = uf2VarM6793a.f35595b;
        } else {
            f = lf1Var.m6796e(f);
            f3 = uf2VarM6793a.f35595b;
        }
        float f4 = f - f3;
        lf2 lf2Var4 = uf2VarM6793a.f35594a;
        if (lf2Var4 == lf2Var3 || lf2Var4 == lf2Var2 || z) {
            fM1992a = 0.0f;
        } else {
            oa1 oa1Var = cp2.f4899a;
            float f5 = uf2VarM6793a.f35596c;
            fM1992a = cp2.m1992a(f4, f5 - 900.0f, f5);
        }
        oa1 oa1VarMo194y0 = md2Var.mo194y0();
        long jM7889E = oa1VarMo194y0.m7889E();
        oa1VarMo194y0.m7923v().mo9341i();
        try {
            ct7 ct7Var = (ct7) oa1VarMo194y0.f25076j;
            float f6 = this.f10997e;
            ct7Var.m2131x((-480.0f) * fM1992a * f6, (-52.0f) * fM1992a * f6);
            int iOrdinal = uf2VarM6793a.f35594a.ordinal();
            if (iOrdinal == 0) {
                m4060a(md2Var, f4);
            } else if (iOrdinal == 1) {
                m4068i(md2Var, f4, z);
            } else if (iOrdinal == 2) {
                m4062c(md2Var, f4);
            } else if (iOrdinal == 3) {
                m4066g(md2Var, f4);
            } else if (iOrdinal == 4) {
                m4064e(md2Var, f4, z);
            } else {
                if (iOrdinal != 5) {
                    throw new sf1();
                }
                m4069k(md2Var, f4, z);
            }
            ov6.m8194v(oa1VarMo194y0, jM7889E);
        } catch (Throwable th) {
            ov6.m8194v(oa1VarMo194y0, jM7889E);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [int] */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX INFO: renamed from: e */
    public final void m4064e(md2 md2Var, float f, boolean z) {
        ?? r18;
        List list;
        boolean z2;
        float f2 = this.f10997e;
        float f3 = (!z || f >= 11500.0f) ? f : 10500.0f;
        this.f10993a.getClass();
        oa1 oa1Var = cp2.f4899a;
        float fM1992a = 1.0f - cp2.m1992a(f, 11500.0f, 12200.0f);
        float fM1992a2 = cp2.m1992a(f3, 4400.0f, 6200.0f);
        float fM1992a3 = (cp2.m1992a(f3, 7000.0f, 8600.0f) * 85.0f) + 260.0f;
        float fM1992a4 = 1.0f - (cp2.m1992a(f3, 7000.0f, 8600.0f) * 0.28f);
        oa1 oa1VarMo194y0 = md2Var.mo194y0();
        long jM7889E = oa1VarMo194y0.m7889E();
        oa1VarMo194y0.m7923v().mo9341i();
        try {
            ((ct7) oa1VarMo194y0.f25076j).m2128u((((long) Float.floatToRawIntBits(200.0f * f2)) << 32) | (((long) Float.floatToRawIntBits((fM1992a3 + 48.0f) * f2)) & 4294967295L), fM1992a4, fM1992a4);
            float f4 = (fM1992a3 - 3.0f) * f2;
            float f5 = f2 * 400.0f;
            float f6 = (fM1992a3 + 118.0f) * f2;
            oa1 oa1VarMo194y1 = md2Var.mo194y0();
            long jM7889E2 = oa1VarMo194y1.m7889E();
            oa1VarMo194y1.m7923v().mo9341i();
            try {
                ((ct7) oa1VarMo194y1.f25076j).m2114d(0.0f, f4, f5, f6, 1);
                m4065f(md2Var, "final-year", 200.0f, ((1.0f - fM1992a2) * 118.0f) + fM1992a3, fM1992a2 * fM1992a, true);
                oa1VarMo194y1.m7923v().mo9349q();
                oa1VarMo194y1.m7907Y(jM7889E2);
                ov6.m8194v(oa1VarMo194y0, jM7889E);
                if (z || f3 >= 6200.0f) {
                    r18 = 0;
                    list = wn2.f38991i;
                } else {
                    float f7 = f3 >= 0.0f ? f3 : 0.0f;
                    ArrayList arrayList = new ArrayList(3);
                    int i = 0;
                    for (int i2 = 3; i < i2; i2 = 3) {
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 250.0f;
                        fArr[2] = 600.0f;
                        float f8 = fArr[i];
                        float[] fArr2 = new float[i2];
                        // fill-array-data instruction
                        fArr2[0] = 2000.0f;
                        fArr2[1] = 2550.0f;
                        fArr2[2] = 2900.0f;
                        float f9 = fArr2[i];
                        oa1 oa1Var2 = cp2.f4899a;
                        float fM1992a5 = cp2.m1992a(f7, f8, f9);
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 2800.0f;
                        fArr3[1] = 3300.0f;
                        fArr3[2] = 3100.0f;
                        float[] fArr4 = new float[i2];
                        // fill-array-data instruction
                        fArr4[0] = 5200.0f;
                        fArr4[1] = 5600.0f;
                        fArr4[2] = 5700.0f;
                        float fM1992a6 = cp2.m1992a(f7, fArr3[i], fArr4[i]);
                        float[] fArr5 = new float[i2];
                        // fill-array-data instruction
                        fArr5[0] = 138.4f;
                        fArr5[1] = 178.0f;
                        fArr5[2] = 340.0f;
                        float f10 = fArr5[i];
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 246.0f;
                        fArr6[1] = 534.7f;
                        fArr6[2] = 92.7f;
                        float f11 = fArr6[i];
                        float[] fArr7 = new float[i2];
                        // fill-array-data instruction
                        fArr7[0] = 154.7f;
                        fArr7[1] = 236.4f;
                        fArr7[2] = 146.0f;
                        float f12 = fArr7[i];
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 750.0f;
                        fArr8[1] = 890.0f;
                        fArr8[2] = 680.0f;
                        float f13 = fArr8[i];
                        float[] fArr9 = new float[i2];
                        // fill-array-data instruction
                        fArr9[0] = 460.0f;
                        fArr9[1] = 820.0f;
                        fArr9[2] = -150.0f;
                        float f14 = fArr9[i];
                        float[] fArr10 = new float[i2];
                        // fill-array-data instruction
                        fArr10[0] = -500.0f;
                        fArr10[1] = -500.0f;
                        fArr10[2] = -300.0f;
                        float[] fArr11 = new float[i2];
                        // fill-array-data instruction
                        fArr11[0] = -80.0f;
                        fArr11[1] = 360.0f;
                        fArr11[2] = -130.0f;
                        float f15 = 1.0f - fM1992a5;
                        arrayList.add(new cv2(i, new ch2(ov6.m8174b(fArr10[i], f10, fM1992a6, ov6.m8174b(f10, f13, fM1992a5, f13)), ov6.m8174b(fArr11[i], f11, fM1992a6, ov6.m8174b(f11, f14, fM1992a5, f14)), ov6.m8198z(fM1992a6, 0.26f, (fM1992a5 * 0.28f) + 0.72f, f12), ((new float[]{-2.0f, 3.0f, -2.0f}[i] * fM1992a5) + (new float[]{-5.0f, 5.0f, -3.0f}[i] * f15)) - (4.0f * fM1992a6), (fM1992a6 * 8.0f) + (new float[]{12.0f, -8.0f, 10.0f}[i] * f15))));
                        i++;
                    }
                    r18 = 0;
                    list = arrayList;
                }
                Iterator it = zl5.m13005E(2, Integer.valueOf((int) r18), 1).iterator();
                while (it.hasNext()) {
                    cv2 cv2Var = (cv2) xb1.m12061l0(((Number) it.next()).intValue(), list);
                    if (cv2Var != null) {
                        int i3 = cv2Var.f5140a;
                        if (this.f10996d.containsKey("final-art-" + i3)) {
                            String strM8185m = ov6.m8185m(i3, "final-art-");
                            ch2 ch2Var = cv2Var.f5141b;
                            z2 = r18 == true ? 1 : 0;
                            m4061b(md2Var, strM8185m, ch2Var, z2);
                        } else {
                            z2 = r18 == true ? 1 : 0;
                        }
                        r18 = z2;
                    }
                }
                oa1 oa1Var3 = cp2.f4899a;
                m4065f(md2Var, "final-brand", 200.0f, ((1.0f - cp2.m1992a(f3, 9700.0f, 10300.0f)) * 10.0f) + 310.0f, cp2.m1992a(f3, 9700.0f, 10300.0f) * fM1992a, true);
                float fM1992a7 = (1.0f - cp2.m1992a(f3, 9200.0f, 9700.0f)) * cp2.m1992a(f3, 7800.0f, 8400.0f) * fM1992a;
                float f16 = f2 * 467.0f;
                float f17 = f2 * 523.0f;
                oa1 oa1VarMo194y2 = md2Var.mo194y0();
                long jM7889E3 = oa1VarMo194y2.m7889E();
                oa1VarMo194y2.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y2.f25076j).m2114d(0.0f, f16, f5, f17, 1);
                    m4065f(md2Var, "final-phrase", 200.0f, ((1.0f - cp2.m1992a(f3, 7800.0f, 8400.0f)) * 48.0f) + 470.0f, fM1992a7, true);
                } finally {
                    ov6.m8194v(oa1VarMo194y2, jM7889E3);
                }
            } catch (Throwable th) {
                oa1VarMo194y1.m7923v().mo9349q();
                oa1VarMo194y1.m7907Y(jM7889E2);
                throw th;
            }
        } catch (Throwable th2) {
            ov6.m8194v(oa1VarMo194y0, jM7889E);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4065f(md2 md2Var, String str, float f, float f2, float f3, boolean z) {
        sw8 sw8Var = (sw8) this.f10995c.get(str);
        if (sw8Var == null || f3 <= 0.001f) {
            return;
        }
        float f4 = this.f10997e;
        if (z) {
            f -= (((int) (sw8Var.f32984c >> 32)) / f4) / 2.0f;
        }
        rq4.m9394l(md2Var, sw8Var, 0L, (((long) Float.floatToRawIntBits(f * f4)) << 32) | (((long) Float.floatToRawIntBits(f2 * f4)) & 4294967295L), nv4.m7751j(f3 * this.f10998f, 0.0f, 1.0f), 242);
    }

    /* JADX INFO: renamed from: g */
    public final void m4066g(md2 md2Var, float f) {
        wj2 wj2Var = this.f10993a.f28700a.f16305n;
        if (wj2Var == null) {
            return;
        }
        float f2 = this.f10997e;
        if (f < 2700.0f) {
            oa1 oa1Var = cp2.f4899a;
            float fM1992a = cp2.m1992a(f, 1500.0f, 2700.0f);
            oa1 oa1VarMo194y0 = md2Var.mo194y0();
            long jM7889E = oa1VarMo194y0.m7889E();
            oa1VarMo194y0.m7923v().mo9341i();
            try {
                ((ct7) oa1VarMo194y0.f25076j).m2131x((-430.0f) * fM1992a * f2, (-35.0f) * fM1992a * f2);
                m4059j(this, md2Var, "memory-heading", 158.0f, f, 0.0f, 780.0f);
                ov6.m8194v(oa1VarMo194y0, jM7889E);
            } catch (Throwable th) {
                ov6.m8194v(oa1VarMo194y0, jM7889E);
                throw th;
            }
        }
        oa1 oa1Var2 = cp2.f4899a;
        float fM7913i = cp2.f4899a.m7913i(f, 900.0f, 3000.0f);
        float fM1992a2 = cp2.m1992a(f, 3600.0f, 4900.0f);
        m4061b(md2Var, wj2Var.f38841f, new ch2(200.0f, (955.0f - (535.0f * fM7913i)) - (60.0f * fM1992a2), ((70.0f * fM7913i) + 260.0f) - (fM1992a2 * 30.0f), (1.0f - fM7913i) * 7.0f, 16), false);
        m4059j(this, md2Var, "memory-title", 554.0f, f, 4900.0f, 5500.0f);
        Object obj = this.f10995c.get("memory-title");
        obj.getClass();
        m4059j(this, md2Var, "memory-fact", (((int) (((sw8) obj).f32984c & 4294967295L)) / f2) + 554.0f + 12.0f, f, 5550.0f, 6150.0f);
    }

    /* JADX INFO: renamed from: h */
    public final void m4067h(md2 md2Var, String str, float f, bc5 bc5Var) {
        sw8 sw8Var;
        if (bc5Var.f2467a <= 0.001f || (sw8Var = (sw8) this.f10995c.get(str)) == null) {
            return;
        }
        float f2 = (int) (sw8Var.f32984c & 4294967295L);
        float f3 = this.f10997e;
        float f4 = f2 / f3;
        float f5 = (f - 2.0f) * f3;
        float f6 = f3 * 400.0f;
        float f7 = (f + f4 + 2.0f) * f3;
        oa1 oa1VarMo194y0 = md2Var.mo194y0();
        long jM7889E = oa1VarMo194y0.m7889E();
        oa1VarMo194y0.m7923v().mo9341i();
        try {
            ((ct7) oa1VarMo194y0.f25076j).m2114d(0.0f, f5, f6, f7, 1);
            m4065f(md2Var, str, bc5Var.f2468b + 200.0f, ((f4 + 8.0f) * bc5Var.f2469c) + f, bc5Var.f2467a, true);
        } finally {
            ov6.m8194v(oa1VarMo194y0, jM7889E);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX INFO: renamed from: i */
    public final void m4068i(md2 md2Var, float f, boolean z) throws Throwable {
        int i;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        ch2 ch2Var;
        ch2 ch2Var2;
        float f7;
        x61 x61Var;
        oa1 oa1Var;
        long j;
        qf2 qf2Var = this.f10993a;
        if (z) {
            i = 0;
        } else {
            qf2Var.getClass();
            i = 1;
        }
        jj2 jj2Var = qf2Var.f28700a;
        List list = jj2Var.f16300i;
        ac5 ac5Var = jj2Var.f16302k;
        oa1 oa1Var2 = cp2.f4899a;
        float f8 = 1400.0f;
        float f9 = 1.0f;
        float fM1992a = 1.0f - cp2.m1992a(f, 850.0f, 1400.0f);
        float f10 = this.f10997e;
        if (fM1992a > 0.001f) {
            oa1 oa1VarMo194y0 = md2Var.mo194y0();
            long jM7889E = oa1VarMo194y0.m7889E();
            oa1VarMo194y0.m7923v().mo9341i();
            try {
                ((ct7) oa1VarMo194y0.f25076j).m2131x((1.0f - fM1992a) * (-430.0f) * f10, 0.0f);
                oa1Var = oa1VarMo194y0;
                f2 = 0.0f;
                j = jM7889E;
                try {
                    m4059j(this, md2Var, "months-heading", 147.0f, f, 100.0f, 800.0f);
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
        } else {
            f2 = 0.0f;
        }
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                String str = ((ah2) list.get(size)).f775b;
                float fM226b = ac5Var.m226b(i, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x008d: INVOKE (r6v11 'fM226b' float) = (r11v0 'ac5Var' ac5), (r9v1 'i' int), (r4v0 float) VIRTUAL call: ac5.b(int, float):float A[DECLARE_VAR, MD:(int, float):float (m)] (LINE:142) in method: gf1.i(md2, float, boolean):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v0 float
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 987
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.gf1.m4068i(md2, float, boolean):void");
            }

            /* JADX INFO: renamed from: k */
            public final void m4069k(md2 md2Var, float f, boolean z) {
                int i;
                float f2;
                float f3;
                float fM1992a;
                float fM1992a2;
                gf1 gf1Var = this;
                if (f < 1500.0f) {
                    gf1Var.m4064e(md2Var, (z ? 2.5f * f : f) + 11500.0f, z);
                }
                Integer num = gf1Var.f10993a.f28702c;
                int iIntValue = num != null ? num.intValue() : 1;
                boolean z2 = iIntValue != 1;
                float f4 = z2 ? 200.0f : 28.0f;
                int i2 = 2;
                float f5 = iIntValue == 2 ? 174.0f : 574.0f;
                int i3 = 0;
                while (i3 < i2) {
                    String strM8185m = ov6.m8185m(i3, "winter-title-");
                    sw8 sw8Var = (sw8) gf1Var.f10995c.get(strM8185m);
                    int i4 = sw8Var != null ? (int) (sw8Var.f32984c & 4294967295L) : 0;
                    float f6 = gf1Var.f10997e;
                    float f7 = i4 / f6;
                    float f8 = i3;
                    float f9 = (44.0f * f8) + f5;
                    if (z) {
                        oa1 oa1Var = cp2.f4899a;
                        fM1992a2 = cp2.m1992a(f, 0.0f, 280.0f);
                    } else {
                        float f10 = f8 * 240.0f;
                        float f11 = (iIntValue == i2 ? 3500.0f : 4200.0f) + f10;
                        float f12 = (iIntValue == i2 ? 4500.0f : 5200.0f) + f10;
                        oa1 oa1Var2 = cp2.f4899a;
                        fM1992a2 = cp2.m1992a(f, f11, f12);
                    }
                    float f13 = fM1992a2;
                    float f14 = (f9 - 2.0f) * f6;
                    float f15 = f6 * 400.0f;
                    float f16 = (f9 + f7 + 2.0f) * f6;
                    oa1 oa1VarMo194y0 = md2Var.mo194y0();
                    long jM7889E = oa1VarMo194y0.m7889E();
                    oa1VarMo194y0.m7923v().mo9341i();
                    try {
                        ((ct7) oa1VarMo194y0.f25076j).m2114d(0.0f, f14, f15, f16, 1);
                        gf1Var.m4065f(md2Var, strM8185m, f4, ((f7 + 7.0f) * (1.0f - f13)) + f9, f13, z2);
                        oa1VarMo194y0.m7923v().mo9349q();
                        oa1VarMo194y0.m7907Y(jM7889E);
                        i3++;
                        i2 = 2;
                        gf1Var = this;
                    } catch (Throwable th) {
                        ov6.m8194v(oa1VarMo194y0, jM7889E);
                        throw th;
                    }
                }
                if (z) {
                    oa1 oa1Var3 = cp2.f4899a;
                    fM1992a = cp2.m1992a(f, 0.0f, 280.0f);
                    i = 2;
                } else {
                    i = 2;
                    if (iIntValue == 2) {
                        f2 = 4700.0f;
                        f3 = 5600.0f;
                    } else {
                        f2 = 5400.0f;
                        f3 = 6300.0f;
                    }
                    oa1 oa1Var4 = cp2.f4899a;
                    fM1992a = cp2.m1992a(f, f2, f3);
                }
                m4065f(md2Var, "winter-signature", f4, ov6.m8174b(1.0f, fM1992a, 9.0f, iIntValue == i ? 285.0f : 682.0f), fM1992a, z2);
            }
        }
