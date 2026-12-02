package p000;

import android.graphics.Color;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g61 {

    /* JADX INFO: renamed from: a */
    public final float f10584a;

    /* JADX INFO: renamed from: b */
    public final float f10585b;

    /* JADX INFO: renamed from: c */
    public final float f10586c;

    /* JADX INFO: renamed from: d */
    public final float f10587d;

    /* JADX INFO: renamed from: e */
    public final float f10588e;

    /* JADX INFO: renamed from: f */
    public final float f10589f;

    public g61(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f10584a = f;
        this.f10585b = f2;
        this.f10586c = f3;
        this.f10587d = f4;
        this.f10588e = f5;
        this.f10589f = f6;
    }

    /* JADX INFO: renamed from: a */
    public static g61 m3939a(int i) {
        tk9 tk9Var = tk9.f34319k;
        float fM11135u = vv6.m11135u(Color.red(i));
        float fM11135u2 = vv6.m11135u(Color.green(i));
        float fM11135u3 = vv6.m11135u(Color.blue(i));
        float[][] fArr = vv6.f37650d;
        float[] fArr2 = fArr[0];
        float f = (fArr2[2] * fM11135u3) + (fArr2[1] * fM11135u2) + (fArr2[0] * fM11135u);
        float[] fArr3 = fArr[1];
        float f2 = (fArr3[2] * fM11135u3) + (fArr3[1] * fM11135u2) + (fArr3[0] * fM11135u);
        float[] fArr4 = fArr[2];
        float f3 = (fM11135u3 * fArr4[2]) + (fM11135u2 * fArr4[1]) + (fM11135u * fArr4[0]);
        float[][] fArr5 = vv6.f37644a;
        float[] fArr6 = fArr5[0];
        float f4 = (fArr6[2] * f3) + (fArr6[1] * f2) + (fArr6[0] * f);
        float[] fArr7 = fArr5[1];
        float f5 = (fArr7[2] * f3) + (fArr7[1] * f2) + (fArr7[0] * f);
        float[] fArr8 = fArr5[2];
        float f6 = (f3 * fArr8[2]) + (f2 * fArr8[1]) + (f * fArr8[0]);
        float[] fArr9 = tk9Var.f34326g;
        float f7 = tk9Var.f34328i;
        float f8 = tk9Var.f34323d;
        float f9 = tk9Var.f34320a;
        float f10 = fArr9[0] * f4;
        float f11 = fArr9[1] * f5;
        float f12 = fArr9[2] * f6;
        float f13 = tk9Var.f34327h;
        float fPow = (float) Math.pow(((double) (Math.abs(f10) * f13)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f11) * f13)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f12) * f13)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f10) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f11) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f12) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f14 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d)) / 11.0f;
        float f15 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f16 = fSignum2 * 20.0f;
        float f17 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f16)) / 20.0f;
        float f18 = (((fSignum * 40.0f) + f16) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f15, f14)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f19 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f18 * tk9Var.f34321b) / f9, f8 * tk9Var.f34329j)) * 100.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, tk9Var.f34325f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * tk9Var.f34324e) * tk9Var.f34322c) * ((float) Math.sqrt((f15 * f15) + (f14 * f14)))) / (f17 + 0.305f), 0.9d)) * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float f20 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f7 * fPow5 * 0.0228f) + 1.0f)) * 43.85965f;
        double d2 = f19;
        return new g61(fAtan2, fPow5, fPow4, f20, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    /* JADX INFO: renamed from: b */
    public static g61 m3940b(float f, float f2, float f3) {
        tk9 tk9Var = tk9.f34319k;
        float f4 = tk9Var.f34323d;
        float f5 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((((double) (tk9Var.f34328i * f2)) * 0.0228d) + 1.0d)) * 43.85965f;
        double d = (3.1415927f * f3) / 180.0f;
        return new g61(f3, f2, f, f5, fLog * ((float) Math.cos(d)), fLog * ((float) Math.sin(d)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX INFO: renamed from: c */
    public final int m3941c(tk9 tk9Var) {
        float fSqrt;
        float f = this.f10585b;
        double d = f;
        float f2 = this.f10586c;
        if (d != 0.0d) {
            double d2 = f2;
            if (d2 != 0.0d) {
                fSqrt = f / ((float) Math.sqrt(d2 / 100.0d));
            } else {
                fSqrt = 0.0f;
            }
        } else {
            fSqrt = 0.0f;
        }
        float f3 = tk9Var.f34325f;
        float f4 = tk9Var.f34327h;
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, f3), 0.73d), 1.1111111111111112d);
        double d3 = (this.f10584a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d3) + 3.8d)) * 0.25f;
        float fPow2 = tk9Var.f34320a * ((float) Math.pow(((double) f2) / 100.0d, (1.0d / ((double) tk9Var.f34323d)) / ((double) tk9Var.f34329j)));
        float f5 = fCos * 3846.1538f * tk9Var.f34324e * tk9Var.f34322c;
        float f6 = fPow2 / tk9Var.f34321b;
        float fSin = (float) Math.sin(d3);
        float fCos2 = (float) Math.cos(d3);
        float f7 = (((0.305f + f6) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f5 * 23.0f)));
        float f8 = fCos2 * f7;
        float f9 = f7 * fSin;
        float f10 = f6 * 460.0f;
        float f11 = ((288.0f * f9) + ((451.0f * f8) + f10)) / 1403.0f;
        float f12 = ((f10 - (891.0f * f8)) - (261.0f * f9)) / 1403.0f;
        float f13 = ((f10 - (f8 * 220.0f)) - (f9 * 6300.0f)) / 1403.0f;
        float f14 = 100.0f / f4;
        float fSignum = Math.signum(f11) * f14 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f11)) * 27.13d) / (400.0d - ((double) Math.abs(f11)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f12) * f14 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f12)) * 27.13d) / (400.0d - ((double) Math.abs(f12)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f13) * f14 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f13)) * 27.13d) / (400.0d - ((double) Math.abs(f13)))), 2.380952380952381d));
        float[] fArr = tk9Var.f34326g;
        float f15 = fSignum / fArr[0];
        float f16 = fSignum2 / fArr[1];
        float f17 = fSignum3 / fArr[2];
        float[][] fArr2 = vv6.f37646b;
        float[] fArr3 = fArr2[0];
        float f18 = (fArr3[2] * f17) + (fArr3[1] * f16) + (fArr3[0] * f15);
        float[] fArr4 = fArr2[1];
        float f19 = (fArr4[2] * f17) + (fArr4[1] * f16) + (fArr4[0] * f15);
        float[] fArr5 = fArr2[2];
        return vc1.m10996a(f18, f19, (f17 * fArr5[2]) + (f16 * fArr5[1]) + (f15 * fArr5[0]));
    }
}
