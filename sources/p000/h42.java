package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h42 implements e42 {

    /* JADX INFO: renamed from: i */
    public final float f12136i;

    /* JADX INFO: renamed from: j */
    public final float f12137j;

    public h42(float f, float f2) {
        this.f12136i = f;
        this.f12137j = f2;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f12136i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h42)) {
            return false;
        }
        h42 h42Var = (h42) obj;
        return Float.compare(this.f12136i, h42Var.f12136i) == 0 && Float.compare(this.f12137j, h42Var.f12137j) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f12137j) + (Float.hashCode(this.f12136i) * 31);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f12137j;
    }

    public final String toString() {
        return "DensityImpl(density=" + this.f12136i + ", fontScale=" + this.f12137j + ")";
    }
}
