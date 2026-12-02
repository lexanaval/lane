package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cx2 implements tw2 {

    /* JADX INFO: renamed from: a */
    public final int f5234a;

    /* JADX INFO: renamed from: b */
    public final ze2 f5235b;

    /* JADX INFO: renamed from: c */
    public final long f5236c;

    /* JADX INFO: renamed from: d */
    public final long f5237d;

    public cx2(int i, int i2, ze2 ze2Var) {
        this.f5234a = i;
        this.f5235b = ze2Var;
        this.f5236c = ((long) i) * 1000000;
        this.f5237d = ((long) i2) * 1000000;
    }

    @Override // p000.tw2
    /* JADX INFO: renamed from: b */
    public final float mo1362b(long j, float f, float f2, float f3) {
        long j2 = j - this.f5237d;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = this.f5236c;
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 == 0) {
            return f3;
        }
        return (mo1365e(j4, f, f2, f3) - mo1365e(j4 - 1000000, f, f2, f3)) * 1000.0f;
    }

    @Override // p000.tw2
    /* JADX INFO: renamed from: c */
    public final long mo1363c(float f, float f2, float f3) {
        return this.f5237d + this.f5236c;
    }

    @Override // p000.tw2
    /* JADX INFO: renamed from: e */
    public final float mo1365e(long j, float f, float f2, float f3) {
        long j2 = j - this.f5237d;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = this.f5236c;
        if (j2 > j3) {
            j2 = j3;
        }
        float fMo1146a = this.f5235b.mo1146a(this.f5234a == 0 ? 1.0f : j2 / j3);
        return (f2 * fMo1146a) + ((1.0f - fMo1146a) * f);
    }
}
