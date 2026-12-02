package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class af0 {

    /* JADX INFO: renamed from: a */
    public short f674a;

    /* JADX INFO: renamed from: b */
    public short f675b;

    /* JADX INFO: renamed from: c */
    public float f676c;

    /* JADX INFO: renamed from: d */
    public long f677d;

    /* JADX INFO: renamed from: e */
    public long f678e;

    /* JADX INFO: renamed from: f */
    public long f679f;

    /* JADX INFO: renamed from: g */
    public float f680g;

    /* JADX INFO: renamed from: h */
    public int f681h;

    /* JADX INFO: renamed from: a */
    public final float m273a(long j) {
        long j2 = this.f677d;
        if (j < j2) {
            return 0.0f;
        }
        long j3 = this.f679f;
        if (j3 < 0 || j < j3) {
            return sp4.m9911b((j - j2) / this.f674a, 0.0f, 1.0f) * 0.5f;
        }
        float f = this.f680g;
        return (sp4.m9911b((j - j3) / this.f681h, 0.0f, 1.0f) * f) + (1.0f - f);
    }
}
