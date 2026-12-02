package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: tz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0742tz {

    /* JADX INFO: renamed from: a */
    public final float f34874a;

    /* JADX INFO: renamed from: b */
    public final float f34875b;

    /* JADX INFO: renamed from: c */
    public final float f34876c;

    /* JADX INFO: renamed from: d */
    public final float f34877d;

    /* JADX INFO: renamed from: e */
    public final float f34878e;

    /* JADX INFO: renamed from: f */
    public final float f34879f;

    /* JADX INFO: renamed from: g */
    public final float f34880g;

    /* JADX INFO: renamed from: h */
    public float f34881h;

    /* JADX INFO: renamed from: i */
    public float f34882i;

    /* JADX INFO: renamed from: j */
    public final float[] f34883j;

    /* JADX INFO: renamed from: k */
    public final float f34884k;

    /* JADX INFO: renamed from: l */
    public final float f34885l;

    /* JADX INFO: renamed from: m */
    public final float f34886m;

    /* JADX INFO: renamed from: n */
    public final float f34887n;

    /* JADX INFO: renamed from: o */
    public final float f34888o;

    /* JADX INFO: renamed from: p */
    public final boolean f34889p;

    /* JADX INFO: renamed from: q */
    public final float f34890q;

    /* JADX INFO: renamed from: r */
    public final float f34891r;

    public C0742tz(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        boolean z;
        int i2;
        float f7 = f3;
        this.f34874a = f;
        this.f34875b = f2;
        this.f34876c = f7;
        this.f34877d = f4;
        this.f34878e = f5;
        this.f34879f = f6;
        float f8 = f5 - f7;
        float f9 = f6 - f4;
        int i3 = 1;
        boolean z2 = i == 1 || (i == 4 ? f9 > 0.0f : i == 5 && f9 < 0.0f);
        float f10 = z2 ? -1.0f : 1.0f;
        this.f34886m = f10;
        float f11 = 1.0f / (f2 - f);
        this.f34884k = f11;
        float[] fArr = new float[101];
        this.f34883j = fArr;
        boolean z3 = i == 3;
        if (z3 || Math.abs(f8) < 0.001f || Math.abs(f9) < 0.001f) {
            float fHypot = (float) Math.hypot(f9, f8);
            this.f34880g = fHypot;
            this.f34885l = fHypot * f11;
            this.f34890q = f8 * f11;
            this.f34891r = f9 * f11;
            this.f34887n = Float.NaN;
            this.f34888o = Float.NaN;
            z = true;
        } else {
            this.f34887n = f8 * f10;
            this.f34888o = f9 * (-f10);
            this.f34890q = z2 ? f5 : f7;
            this.f34891r = z2 ? f4 : f6;
            float f12 = f4 - f6;
            float[] fArr2 = kf2.f17749a;
            float f13 = f12;
            int i4 = 1;
            float fHypot2 = 0.0f;
            float f14 = 0.0f;
            while (true) {
                double d = (float) (((((double) i4) * 90.0d) / 90.0d) * 0.017453292519943295d);
                i2 = i3;
                float fSin = ((float) Math.sin(d)) * f8;
                float fCos = ((float) Math.cos(d)) * f12;
                fHypot2 += (float) Math.hypot(fSin - f14, fCos - f13);
                fArr2[i4] = fHypot2;
                if (i4 == 90) {
                    break;
                }
                i4++;
                f14 = fSin;
                f13 = fCos;
                i3 = i2;
            }
            this.f34880g = fHypot2;
            int i5 = i2;
            while (true) {
                fArr2[i5] = fArr2[i5] / fHypot2;
                if (i5 == 90) {
                    break;
                } else {
                    i5++;
                }
            }
            for (int i6 = 0; i6 < 101; i6++) {
                float f15 = i6 / 100.0f;
                int iBinarySearch = Arrays.binarySearch(fArr2, 0, 91, f15);
                if (iBinarySearch >= 0) {
                    fArr[i6] = iBinarySearch / 90.0f;
                } else if (iBinarySearch == -1) {
                    fArr[i6] = 0.0f;
                } else {
                    int i7 = -iBinarySearch;
                    int i8 = i7 - 2;
                    float f16 = i8;
                    float f17 = fArr2[i8];
                    fArr[i6] = (((f15 - f17) / (fArr2[i7 - i2] - f17)) + f16) / 90.0f;
                }
            }
            this.f34885l = this.f34880g * this.f34884k;
            z = z3;
        }
        this.f34889p = z;
    }

    /* JADX INFO: renamed from: a */
    public final float m10590a() {
        float f = this.f34887n * this.f34882i;
        return f * this.f34886m * (this.f34885l / ((float) Math.hypot(f, (-this.f34888o) * this.f34881h)));
    }

    /* JADX INFO: renamed from: b */
    public final float m10591b() {
        float f = this.f34887n * this.f34882i;
        float f2 = (-this.f34888o) * this.f34881h;
        return f2 * this.f34886m * (this.f34885l / ((float) Math.hypot(f, f2)));
    }

    /* JADX INFO: renamed from: c */
    public final void m10592c(float f) {
        float f2 = (this.f34886m == -1.0f ? this.f34875b - f : f - this.f34874a) * this.f34884k;
        float fM8174b = 0.0f;
        if (f2 > 0.0f) {
            fM8174b = 1.0f;
            if (f2 < 1.0f) {
                float f3 = f2 * 100.0f;
                int i = (int) f3;
                float[] fArr = this.f34883j;
                float f4 = fArr[i];
                fM8174b = ov6.m8174b(fArr[i + 1], f4, f3 - i, f4);
            }
        }
        double d = fM8174b * 1.5707964f;
        this.f34881h = (float) Math.sin(d);
        this.f34882i = (float) Math.cos(d);
    }
}
