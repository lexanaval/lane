package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class es1 {

    /* JADX INFO: renamed from: a */
    public final long f8327a;

    /* JADX INFO: renamed from: b */
    public final C0765ul f8328b;

    public es1(long j, C0765ul c0765ul) {
        this.f8327a = j;
        this.f8328b = c0765ul;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof es1)) {
            return false;
        }
        es1 es1Var = (es1) obj;
        return ib8.m4952a(this.f8327a, es1Var.f8327a) && z14.m12812k(this.f8328b, es1Var.f8328b);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f8327a) * 31;
        C0765ul c0765ul = this.f8328b;
        return iHashCode + (c0765ul == null ? 0 : c0765ul.hashCode());
    }

    public final String toString() {
        return "CropImagePreview(imageSize=" + ib8.m4958g(this.f8327a) + ", bitmap=" + this.f8328b + ")";
    }
}
