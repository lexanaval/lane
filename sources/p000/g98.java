package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g98 {

    /* JADX INFO: renamed from: a */
    public final float f10737a;

    /* JADX INFO: renamed from: c */
    public uj7 f10739c;

    /* JADX INFO: renamed from: e */
    public float f10741e;

    /* JADX INFO: renamed from: g */
    public uj7 f10743g;

    /* JADX INFO: renamed from: h */
    public uj7 f10744h;

    /* JADX INFO: renamed from: b */
    public final float f10738b = (((-Math.abs(-75.0f)) + 90.0f) / 180.0f) * 3.1415927f;

    /* JADX INFO: renamed from: d */
    public long f10740d = 0;

    /* JADX INFO: renamed from: f */
    public long f10742f = 9205357640488583168L;

    public g98(float f) {
        this.f10737a = f;
        uj7 uj7Var = uj7.f35798e;
        this.f10743g = uj7Var;
        this.f10744h = uj7Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m3983a() {
        if (this.f10744h.m10736j()) {
            return;
        }
        uj7 uj7Var = this.f10739c;
        if (uj7Var == null) {
            uj7Var = this.f10744h;
        }
        this.f10743g = uj7Var;
        this.f10742f = nq5.m7695g(this.f10744h.m10734h() ^ (-9223372034707292160L), this.f10743g.m10732f());
        long jM10733g = this.f10743g.m10733g();
        if (ib8.m4952a(this.f10740d, jM10733g)) {
            return;
        }
        this.f10740d = jM10733g;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM10733g >> 32)) / 2.0f;
        float fSqrt = (float) Math.sqrt(((float) Math.pow(fIntBitsToFloat, 2.0d)) + ((float) Math.pow(Float.intBitsToFloat((int) (this.f10740d & 4294967295L)) / 2.0f, 2.0d)));
        this.f10741e = (((float) Math.cos(((float) Math.acos(fIntBitsToFloat / fSqrt)) - this.f10738b)) * fSqrt * 2.0f) + this.f10737a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g98.class == obj.getClass()) {
            g98 g98Var = (g98) obj;
            if (this.f10737a == g98Var.f10737a && this.f10738b == g98Var.f10738b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f10738b) + (Float.hashCode(this.f10737a) * 31);
    }
}
