package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qc1 {

    /* JADX INFO: renamed from: a */
    public final String f28592a;

    /* JADX INFO: renamed from: b */
    public final long f28593b;

    /* JADX INFO: renamed from: c */
    public final int f28594c;

    public qc1(long j, int i, String str) {
        this.f28592a = str;
        this.f28593b = j;
        this.f28594c = i;
        if (str.length() == 0) {
            fr2.m3618q("The name of a color space cannot be null and must contain at least 1 character");
            throw null;
        }
        if (i < -1 || i > 63) {
            fr2.m3618q("The id must be between -1 and 63");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public float mo5250a(int i) {
        return i == 0 ? 1.0f : 0.5f;
    }

    /* JADX INFO: renamed from: b */
    public float mo5251b(int i) {
        return i == 0 ? 0.0f : -0.5f;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo5252c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public long mo5253d(float f, float f2, float f3) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 < -0.5f) {
            f2 = -0.5f;
        }
        if (f2 > 0.5f) {
            f2 = 0.5f;
        }
        if (f3 < -0.5f) {
            f3 = -0.5f;
        }
        float f4 = f3 <= 0.5f ? f3 : 0.5f;
        float[] fArr = lr5.f20271g;
        float f5 = (fArr[6] * f4) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f4) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f4) + (fArr[5] * f2) + (fArr[2] * f);
        float f8 = f5 * f5 * f5;
        float f9 = f6 * f6 * f6;
        float f10 = f7 * f7 * f7;
        float[] fArr2 = lr5.f20270f;
        return (((long) Float.floatToRawIntBits((fArr2[6] * f10) + ((fArr2[3] * f9) + (fArr2[0] * f8)))) << 32) | (((long) Float.floatToRawIntBits((fArr2[7] * f10) + (fArr2[4] * f9) + (fArr2[1] * f8))) & 4294967295L);
    }

    /* JADX INFO: renamed from: e */
    public float mo5254e(float f, float f2, float f3) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 < -0.5f) {
            f2 = -0.5f;
        }
        if (f2 > 0.5f) {
            f2 = 0.5f;
        }
        if (f3 < -0.5f) {
            f3 = -0.5f;
        }
        float f4 = f3 <= 0.5f ? f3 : 0.5f;
        float[] fArr = lr5.f20271g;
        float f5 = (fArr[6] * f4) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f4) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f4) + (fArr[5] * f2) + (fArr[2] * f);
        float f8 = f5 * f5 * f5;
        float f9 = f6 * f6 * f6;
        float f10 = f7 * f7 * f7;
        float[] fArr2 = lr5.f20270f;
        return (fArr2[8] * f10) + (fArr2[5] * f9) + (fArr2[2] * f8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        qc1 qc1Var = (qc1) obj;
        if (this.f28594c == qc1Var.f28594c && this.f28592a.equals(qc1Var.f28592a)) {
            return ds7.m2506y(this.f28593b, qc1Var.f28593b);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public long mo5255f(float f, float f2, float f3, float f4, qc1 qc1Var) {
        float[] fArr = lr5.f20268d;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        float fM4841k = i15.m4841k(f5);
        float fM4841k2 = i15.m4841k(f6);
        float fM4841k3 = i15.m4841k(f7);
        float[] fArr2 = lr5.f20269e;
        return jo7.m5798e((fArr2[6] * fM4841k3) + (fArr2[3] * fM4841k2) + (fArr2[0] * fM4841k), (fArr2[7] * fM4841k3) + (fArr2[4] * fM4841k2) + (fArr2[1] * fM4841k), (fArr2[8] * fM4841k3) + (fArr2[5] * fM4841k2) + (fArr2[2] * fM4841k), f4, qc1Var);
    }

    public int hashCode() {
        return tc5.m10161d(this.f28592a.hashCode() * 31, 31, this.f28593b) + this.f28594c;
    }

    public final String toString() {
        return this.f28592a + " (id=" + this.f28594c + ", model=" + ds7.m2478T(this.f28593b) + ")";
    }
}
