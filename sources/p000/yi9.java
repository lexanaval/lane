package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yi9 {

    /* JADX INFO: renamed from: a */
    public final boolean f41948a;

    /* JADX INFO: renamed from: b */
    public final xi9 f41949b;

    /* JADX INFO: renamed from: c */
    public final byte f41950c;

    /* JADX INFO: renamed from: d */
    public final zu1[] f41951d;

    /* JADX INFO: renamed from: e */
    public int f41952e;

    /* JADX INFO: renamed from: f */
    public final float[] f41953f;

    /* JADX INFO: renamed from: g */
    public final float[] f41954g;

    /* JADX INFO: renamed from: h */
    public final float[] f41955h;

    public yi9(boolean z, xi9 xi9Var) {
        byte b;
        this.f41948a = z;
        this.f41949b = xi9Var;
        if (z && xi9Var.equals(xi9.f40389i)) {
            fr2.m3619r("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int iOrdinal = xi9Var.ordinal();
        if (iOrdinal == 0) {
            b = 3;
        } else {
            if (iOrdinal != 1) {
                fr2.m3615n();
                throw null;
            }
            b = 2;
        }
        this.f41950c = b;
        this.f41951d = new zu1[20];
        this.f41953f = new float[20];
        this.f41954g = new float[20];
        this.f41955h = new float[3];
    }

    /* JADX INFO: renamed from: a */
    public final void m12650a(float f, long j) {
        int i = (this.f41952e + 1) % 20;
        this.f41952e = i;
        zu1[] zu1VarArr = this.f41951d;
        zu1 zu1Var = zu1VarArr[i];
        if (zu1Var != null) {
            zu1Var.f43939a = j;
            zu1Var.f43940b = f;
        } else {
            zu1 zu1Var2 = new zu1();
            zu1Var2.f43939a = j;
            zu1Var2.f43940b = f;
            zu1VarArr[i] = zu1Var2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final float m12651b() {
        boolean z;
        xi9 xi9Var;
        float[] fArr;
        int i;
        float[] fArr2;
        int i2;
        float f;
        float f2;
        float fSignum;
        int i3 = this.f41952e;
        zu1[] zu1VarArr = this.f41951d;
        zu1 zu1Var = zu1VarArr[i3];
        if (zu1Var == null) {
            return 0.0f;
        }
        int i4 = 0;
        zu1 zu1Var2 = zu1Var;
        do {
            zu1 zu1Var3 = zu1VarArr[i3];
            z = this.f41948a;
            xi9Var = this.f41949b;
            float[] fArr3 = this.f41953f;
            fArr = this.f41954g;
            if (zu1Var3 == null) {
                i = i4;
                fArr2 = fArr3;
                i2 = 1;
                f = 0.0f;
            } else {
                long j = zu1Var.f43939a;
                i = i4;
                f = 0.0f;
                long j2 = zu1Var3.f43939a;
                float f3 = j - j2;
                fArr2 = fArr3;
                i2 = 1;
                float fAbs = Math.abs(j2 - zu1Var2.f43939a);
                zu1Var2 = (xi9Var == xi9.f40389i || z) ? zu1Var3 : zu1Var;
                if (f3 <= 100.0f && fAbs <= 40.0f) {
                    fArr2[i] = zu1Var3.f43940b;
                    fArr[i] = -f3;
                    if (i3 == 0) {
                        i3 = 20;
                    }
                    i3--;
                    i4 = i + 1;
                }
            }
            i4 = i;
            break;
        } while (i4 < 20);
        if (i4 < this.f41950c) {
            return f;
        }
        int iOrdinal = xi9Var.ordinal();
        if (iOrdinal == 0) {
            try {
                float[] fArr4 = this.f41955h;
                gp4.m4256y(fArr, fArr2, i4, fArr4);
                f2 = fArr4[1];
            } catch (IllegalArgumentException unused) {
                f2 = f;
            }
            fSignum = f2;
        } else {
            if (iOrdinal != i2) {
                fr2.m3615n();
                return f;
            }
            int i5 = i4 - i2;
            float f4 = fArr[i5];
            int i6 = i5;
            float f5 = f;
            while (i6 > 0) {
                int i7 = i6 - 1;
                float f6 = fArr[i7];
                if (f4 != f6) {
                    float f7 = (z ? -fArr2[i7] : fArr2[i6] - fArr2[i7]) / (f4 - f6);
                    float fAbs2 = (Math.abs(f7) * (f7 - (Math.signum(f5) * ((float) Math.sqrt(Math.abs(f5) * 2.0f))))) + f5;
                    if (i6 == i5) {
                        fAbs2 *= 0.5f;
                    }
                    f5 = fAbs2;
                }
                i6--;
                f4 = f6;
            }
            fSignum = Math.signum(f5) * ((float) Math.sqrt(Math.abs(f5) * 2.0f));
        }
        return fSignum * 1000.0f;
    }

    /* JADX INFO: renamed from: c */
    public final float m12652c(float f) {
        if (f <= 0.0f) {
            sy3.m9965b("maximumVelocity should be a positive value. You specified=" + f);
        }
        float fM12651b = m12651b();
        if (fM12651b == 0.0f || Float.isNaN(fM12651b)) {
            return 0.0f;
        }
        if (fM12651b <= 0.0f) {
            float f2 = -f;
            if (fM12651b < f2) {
                return f2;
            }
        } else if (fM12651b > f) {
            return f;
        }
        return fM12651b;
    }

    public /* synthetic */ yi9() {
        this(false, xi9.f40389i);
    }

    public yi9(boolean z) {
        this(z, xi9.f40390j);
    }
}
