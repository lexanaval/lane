package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tk9 {

    /* JADX INFO: renamed from: k */
    public static final tk9 f34319k;

    /* JADX INFO: renamed from: a */
    public final float f34320a;

    /* JADX INFO: renamed from: b */
    public final float f34321b;

    /* JADX INFO: renamed from: c */
    public final float f34322c;

    /* JADX INFO: renamed from: d */
    public final float f34323d;

    /* JADX INFO: renamed from: e */
    public final float f34324e;

    /* JADX INFO: renamed from: f */
    public final float f34325f;

    /* JADX INFO: renamed from: g */
    public final float[] f34326g;

    /* JADX INFO: renamed from: h */
    public final float f34327h;

    /* JADX INFO: renamed from: i */
    public final float f34328i;

    /* JADX INFO: renamed from: j */
    public final float f34329j;

    static {
        float[] fArr = vv6.f37648c;
        float fM11114E = (float) ((((double) vv6.m11114E()) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = vv6.f37644a;
        float f = fArr[0];
        float[] fArr3 = fArr2[0];
        float f2 = fArr3[0] * f;
        float f3 = fArr[1];
        float f4 = (fArr3[1] * f3) + f2;
        float f5 = fArr[2];
        float f6 = (fArr3[2] * f5) + f4;
        float[] fArr4 = fArr2[1];
        float f7 = (fArr4[2] * f5) + (fArr4[1] * f3) + (fArr4[0] * f);
        float[] fArr5 = fArr2[2];
        float f8 = (f5 * fArr5[2]) + (f3 * fArr5[1]) + (f * fArr5[0]);
        float fM10159b = tc5.m10159b((float) Math.exp(((-fM11114E) - 42.0f) / 92.0f), 0.2777778f, 1.0f, 1.0f);
        double d = fM10159b;
        if (d > 1.0d) {
            fM10159b = 1.0f;
        } else if (d < 0.0d) {
            fM10159b = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f6) * fM10159b) + 1.0f) - fM10159b, (((100.0f / f7) * fM10159b) + 1.0f) - fM10159b, (((100.0f / f8) * fM10159b) + 1.0f) - fM10159b};
        float f9 = 1.0f / ((5.0f * fM11114E) + 1.0f);
        float f10 = f9 * f9 * f9 * f9;
        float f11 = 1.0f - f10;
        float fCbrt = (0.1f * f11 * f11 * ((float) Math.cbrt(((double) fM11114E) * 5.0d))) + (f10 * fM11114E);
        float fM11114E2 = vv6.m11114E() / fArr[1];
        double d2 = fM11114E2;
        float fSqrt = ((float) Math.sqrt(d2)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d2, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f6)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f7)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f8)) / 100.0d, 0.42d)};
        float f12 = fArr7[0];
        float f13 = (f12 * 400.0f) / (f12 + 27.13f);
        float f14 = fArr7[1];
        float f15 = (f14 * 400.0f) / (f14 + 27.13f);
        float f16 = fArr7[2];
        float[] fArr8 = {f13, f15, (400.0f * f16) / (f16 + 27.13f)};
        f34319k = new tk9(fM11114E2, ov6.m8198z(fArr8[2], 0.05f, (fArr8[0] * 2.0f) + fArr8[1], fPow), fPow, fPow, 0.69f, 1.0f, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public tk9(float f, float f2, float f3, float f4, float f5, float f6, float[] fArr, float f7, float f8, float f9) {
        this.f34325f = f;
        this.f34320a = f2;
        this.f34321b = f3;
        this.f34322c = f4;
        this.f34323d = f5;
        this.f34324e = f6;
        this.f34326g = fArr;
        this.f34327h = f7;
        this.f34328i = f8;
        this.f34329j = f9;
    }
}
