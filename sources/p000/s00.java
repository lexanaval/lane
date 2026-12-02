package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s00 {

    /* JADX INFO: renamed from: a */
    public final float f31371a;

    /* JADX INFO: renamed from: b */
    public final float f31372b;

    public s00(float f, e42 e42Var) {
        this.f31371a = f;
        this.f31372b = e42Var.mo184b() * 386.0878f * 160.0f * 0.84f;
    }

    /* JADX INFO: renamed from: a */
    public final rw2 m9455a(float f) {
        double dM9456b = m9456b(f);
        return new rw2((long) (Math.exp(dM9456b / 1.3582017421722412d) * 1000.0d), f, (float) (Math.exp(1.7362676463664735d * dM9456b) * ((double) (this.f31371a * this.f31372b))));
    }

    /* JADX INFO: renamed from: b */
    public final double m9456b(float f) {
        float[] fArr = AbstractC0284hl.f12958a;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.f31371a * this.f31372b)));
    }

    public s00(float f, float f2, float f3, float f4) {
        this.f31371a = f3;
        this.f31372b = f4;
    }
}
