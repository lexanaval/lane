package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class n70 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final float f23375i;

    public n70(float f) {
        this.f23375i = f;
        if (f > 0.0f) {
            return;
        }
        qy3.m9032a("aspectRatio " + f + " must be > 0");
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        o70 o70Var = new o70();
        o70Var.f24896w = this.f23375i;
        return o70Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((o70) nb5Var).f24896w = this.f23375i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        n70 n70Var = obj instanceof n70 ? (n70) obj : null;
        if (n70Var == null || this.f23375i != n70Var.f23375i) {
            return false;
        }
        ((n70) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return (Float.hashCode(this.f23375i) * 31) + 1237;
    }
}
