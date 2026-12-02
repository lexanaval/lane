package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eu8 {

    /* JADX INFO: renamed from: g */
    public static final gm7 f8416g = new gm7((byte) 7);

    /* JADX INFO: renamed from: a */
    public final u15 f8417a;

    /* JADX INFO: renamed from: b */
    public final ce4 f8418b;

    /* JADX INFO: renamed from: c */
    public final j03 f8419c;

    /* JADX INFO: renamed from: d */
    public final long f8420d;

    /* JADX INFO: renamed from: e */
    public final float f8421e;

    /* JADX INFO: renamed from: f */
    public final float f8422f;

    public eu8(u15 u15Var, ce4 ce4Var, j03 j03Var, long j) {
        this.f8417a = u15Var;
        this.f8418b = ce4Var;
        this.f8419c = j03Var;
        this.f8420d = j;
        this.f8421e = u15Var.mo184b();
        this.f8422f = u15Var.mo188k0();
    }

    public final String toString() {
        return "MeasureInputs(density=" + this.f8417a + ", densityValue=" + this.f8421e + ", fontScale=" + this.f8422f + ", layoutDirection=" + this.f8418b + ", fontFamilyResolver=" + this.f8419c + ", constraints=" + nl1.m7607l(this.f8420d) + ")";
    }
}
