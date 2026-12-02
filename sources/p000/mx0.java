package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mx0 implements InterfaceC0648rf {

    /* JADX INFO: renamed from: a */
    public final float f22920a;

    /* JADX INFO: renamed from: b */
    public final float f22921b;

    public mx0(float f, float f2) {
        this.f22920a = f;
        this.f22921b = f2;
    }

    @Override // p000.InterfaceC0648rf
    /* JADX INFO: renamed from: a */
    public final long mo5889a(long j, long j2, ce4 ce4Var) {
        float f = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f2 = (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        ce4 ce4Var2 = ce4.f4130i;
        float f3 = this.f22920a;
        if (ce4Var != ce4Var2) {
            f3 *= -1.0f;
        }
        return (((long) Math.round((f3 + 1.0f) * f)) << 32) | (((long) Math.round((1.0f + this.f22921b) * f2)) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mx0)) {
            return false;
        }
        mx0 mx0Var = (mx0) obj;
        return Float.compare(this.f22920a, mx0Var.f22920a) == 0 && Float.compare(this.f22921b, mx0Var.f22921b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f22921b) + (Float.hashCode(this.f22920a) * 31);
    }

    public final String toString() {
        return "BiasAlignment(horizontalBias=" + this.f22920a + ", verticalBias=" + this.f22921b + ")";
    }
}
