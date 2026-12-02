package p000;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ad6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0765ul f568m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f569n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f570o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ e42 f571p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ce4 f572q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ uj7 f573r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad6(C0765ul c0765ul, int i, int i2, e42 e42Var, ce4 ce4Var, uj7 uj7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f568m = c0765ul;
        this.f569n = i;
        this.f570o = i2;
        this.f571p = e42Var;
        this.f572q = ce4Var;
        this.f573r = uj7Var;
    }

    /* JADX INFO: renamed from: y */
    public static final float[] m248y(int[] iArr, C0765ul c0765ul, boolean z, uj7 uj7Var, int i, int i2, float f, float f2, float f3) {
        float f4;
        float f5;
        float f6;
        Bitmap bitmap = c0765ul.f35826a;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float[] fArr = new float[width << 2];
        float f7 = height * f;
        float f8 = 1.0f;
        if (f7 < 1.0f) {
            f7 = 1.0f;
        }
        int i3 = height - 1;
        float f9 = i3 * f3;
        int i4 = (int) (f9 - f7);
        if (i4 < 0) {
            i4 = 0;
        }
        int iCeil = (int) Math.ceil(f9 + f7);
        if (iCeil > i3) {
            iCeil = i3;
        }
        float f10 = 0.0f;
        if (i4 <= iCeil) {
            f5 = 0.0f;
            while (true) {
                float f11 = (i4 - f9) / f7;
                float f12 = f8 - (f11 * f11);
                if (f12 < f10) {
                    f12 = f10;
                }
                float f13 = f12 * f12;
                f5 += f13;
                int i5 = z ? i4 : i3 - i4;
                int i6 = 0;
                while (i6 < width) {
                    float f14 = f8;
                    int i7 = iArr[(i5 * width) + i6];
                    float f15 = i7 >>> 24;
                    float f16 = (f15 / 255.0f) * f13;
                    int i8 = i6 << 2;
                    fArr[i8] = (((i7 >>> 16) & 255) * f16) + fArr[i8];
                    int i9 = i8 + 1;
                    int i10 = i3;
                    fArr[i9] = (((i7 >>> 8) & 255) * f16) + fArr[i9];
                    int i11 = i8 + 2;
                    fArr[i11] = ((i7 & 255) * f16) + fArr[i11];
                    int i12 = i8 + 3;
                    fArr[i12] = (f15 * f13) + fArr[i12];
                    i6++;
                    f8 = f14;
                    i3 = i10;
                }
                int i13 = i3;
                f4 = f8;
                if (i4 == iCeil) {
                    break;
                }
                i4++;
                f8 = f4;
                i3 = i13;
                f10 = 0.0f;
            }
        } else {
            f4 = 1.0f;
            f5 = 0.0f;
        }
        float[] fArr2 = new float[i2 << 2];
        float f17 = width;
        float f18 = f17 * f2;
        if (f18 < f4) {
            f18 = f4;
        }
        for (int i14 = 0; i14 < i2; i14++) {
            float f19 = uj7Var.f35799a;
            float fM7751j = nv4.m7751j((((((i14 * i) / (i2 - 1)) - f19) / (uj7Var.f35801c - f19)) * f17) - 0.5f, 0.0f, f17 - f4);
            int i15 = (int) (fM7751j - f18);
            if (i15 < 0) {
                i15 = 0;
            }
            int i16 = (int) (fM7751j + f18);
            int i17 = width - 1;
            if (i16 > i17) {
                i16 = i17;
            }
            if (i15 <= i16) {
                float f20 = 0.0f;
                while (true) {
                    float f21 = (i15 - fM7751j) / f18;
                    float f22 = f4 - (f21 * f21);
                    if (f22 < 0.0f) {
                        f22 = 0.0f;
                    }
                    float f23 = f22 * f22;
                    f20 += f23;
                    for (int i18 = 0; i18 < 4; i18++) {
                        int i19 = (i14 << 2) + i18;
                        fArr2[i19] = (fArr[(i15 << 2) + i18] * f23) + fArr2[i19];
                    }
                    if (i15 == i16) {
                        break;
                    }
                    i15++;
                }
                f6 = f20;
            } else {
                f6 = 0.0f;
            }
            for (int i20 = 0; i20 < 4; i20++) {
                int i21 = (i14 << 2) + i20;
                fArr2[i21] = fArr2[i21] / (f6 * f5);
            }
        }
        return fArr2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((ad6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new ad6(this.f568m, this.f569n, this.f570o, this.f571p, this.f572q, this.f573r, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        int i;
        float[] fArr;
        float f;
        float f2;
        float[] fArr2;
        float f3;
        long jM5802i;
        ad6 ad6Var = this;
        yy4.m12769w(obj);
        C0765ul c0765ul = ad6Var.f568m;
        Bitmap bitmap = c0765ul.f35826a;
        int[] iArr = new int[bitmap.getHeight() * bitmap.getWidth()];
        C0765ul.m10742c(c0765ul, iArr, 126);
        int i2 = ad6Var.f569n;
        int i3 = ad6Var.f570o;
        C0765ul c0765ulM13025d = zl5.m13025d(i2, i3, 0, 28);
        int i4 = (i2 / 4) + 1;
        int i5 = i4 < 2 ? 2 : i4;
        a71 a71Var = new a71();
        C0725ti c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i2)) << 32) | (((long) Float.floatToRawIntBits(i3)) & 4294967295L);
        uj7 uj7Var = ad6Var.f573r;
        float f4 = uj7Var.f35802d;
        float f5 = uj7Var.f35800b;
        z61 z61Var = a71Var.f300i;
        e42 e42Var = z61Var.f42957a;
        ce4 ce4Var = z61Var.f42958b;
        e42 e42Var2 = e42Var;
        x61 x61Var = z61Var.f42959c;
        int i6 = i3;
        long j = z61Var.f42960d;
        int[] iArr2 = iArr;
        z61Var.f42957a = ad6Var.f571p;
        z61Var.f42958b = ad6Var.f572q;
        z61Var.f42959c = c0725tiM10713a;
        z61Var.f42960d = jFloatToRawIntBits;
        c0725tiM10713a.mo9341i();
        Iterator it = zl5.m13005E(Boolean.TRUE, Boolean.FALSE).iterator();
        while (it.hasNext()) {
            boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
            long j2 = j;
            z61 z61Var2 = z61Var;
            int i7 = ad6Var.f569n;
            float f6 = f5;
            C0765ul c0765ul2 = c0765ulM13025d;
            e42 e42Var3 = e42Var2;
            boolean z = zBooleanValue;
            x61 x61Var2 = x61Var;
            int[] iArr3 = iArr2;
            float[] fArrM248y = m248y(iArr3, c0765ul, z, uj7Var, i7, i5, 0.17f, 0.18f, 0.0f);
            float[] fArrM248y2 = m248y(iArr3, c0765ul, z, uj7Var, i7, i5, 0.3f, 0.45f, 0.0f);
            float[] fArrM248y3 = m248y(iArr3, c0765ul, z, uj7Var, i7, i5, 0.075f, 0.09f, 0.145f);
            float f7 = z ? 0.56f : 0.45f;
            int i8 = i6;
            int i9 = 0;
            while (i9 < i8) {
                int i10 = i8;
                float f8 = i9;
                float f9 = f8 + 0.5f;
                float f10 = (z ? f9 - f6 : f4 - f9) / (f4 - f6);
                if (f10 <= -0.14f || f10 >= 0.22f) {
                    i = i5;
                    fArr = fArrM248y3;
                    f = f7;
                } else {
                    float fM7751j = nv4.m7751j(f10 < 0.0f ? (-f10) / 0.14f : f10 / 0.22f, 0.0f, 1.0f);
                    float f11 = (1.0f - ((3.0f - (fM7751j * 2.0f)) * (fM7751j * fM7751j))) * 0.72f;
                    if (f10 > 0.025f) {
                        f2 = (f10 - 0.025f) / 0.12f;
                        fArr2 = fArrM248y3;
                    } else {
                        f2 = (0.025f - f10) / 0.16f;
                        fArr2 = fArrM248y2;
                    }
                    float fM7751j2 = nv4.m7751j(f2, 0.0f, 1.0f);
                    float fM10159b = tc5.m10159b(fM7751j2, 2.0f, 3.0f, fM7751j2 * fM7751j2);
                    ArrayList arrayList = new ArrayList(i5);
                    int i11 = 0;
                    while (i11 < i5) {
                        int i12 = i11 << 2;
                        int i13 = i12 + 3;
                        int i14 = i11;
                        float f12 = fArrM248y[i13];
                        float fM8174b = ov6.m8174b(fArr2[i13], f12, fM10159b, f12);
                        if (fM8174b <= 0.0f) {
                            jM5802i = bc1.f2454h;
                            f3 = fM10159b;
                        } else {
                            float f13 = fArrM248y[i12];
                            float f14 = ((((fArr2[i12] - f13) * fM10159b) + f13) * f7) / fM8174b;
                            int i15 = i12 + 1;
                            float f15 = fArrM248y[i15];
                            float f16 = (((fArr2[i15] - f15) * fM10159b) + f15) * f7;
                            f3 = fM10159b;
                            float f17 = f16 / fM8174b;
                            int i16 = i12 + 2;
                            float f18 = fArrM248y[i16];
                            jM5802i = jo7.m5802i(f14, f17, ((((fArr2[i16] - f18) * f3) + f18) * f7) / fM8174b, nv4.m7751j((fM8174b / 255.0f) * f11, 0.0f, 1.0f), 16);
                        }
                        arrayList.add(new bc1(jM5802i));
                        i11 = i14 + 1;
                        fM10159b = f3;
                        i5 = i5;
                        fArrM248y3 = fArrM248y3;
                        f7 = f7;
                    }
                    i = i5;
                    fArr = fArrM248y3;
                    f = f7;
                    float f19 = i7;
                    md2.m7144Q0(a71Var, new oo4(arrayList, null, 0L, ((long) Float.floatToRawIntBits(f19)) << 32, 0), ((long) Float.floatToRawIntBits(f8)) & 4294967295L, (((long) Float.floatToRawIntBits(f19)) << 32) | 1065353216, 0.0f, null, null, 0, 120);
                }
                i9++;
                c0725tiM10713a = c0725tiM10713a;
                f4 = f4;
                i8 = i10;
                c0765ul = c0765ul;
                z = z;
                uj7Var = uj7Var;
                i5 = i;
                fArrM248y3 = fArr;
                f7 = f;
            }
            e42Var2 = e42Var3;
            x61Var = x61Var2;
            z61Var = z61Var2;
            iArr2 = iArr3;
            f5 = f6;
            j = j2;
            c0765ulM13025d = c0765ul2;
            ad6Var = this;
            i6 = i8;
        }
        C0765ul c0765ul3 = c0765ulM13025d;
        z61 z61Var3 = z61Var;
        c0725tiM10713a.mo9349q();
        z61Var3.f42957a = e42Var2;
        z61Var3.f42958b = ce4Var;
        z61Var3.f42959c = x61Var;
        z61Var3.f42960d = j;
        return c0765ul3;
    }
}
