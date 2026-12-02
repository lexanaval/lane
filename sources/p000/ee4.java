package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ee4 {

    /* JADX INFO: renamed from: a */
    public final int f7588a;

    /* JADX INFO: renamed from: b */
    public final int f7589b;

    /* JADX INFO: renamed from: c */
    public final boolean f7590c;

    public ee4(int i, int i2, boolean z) {
        this.f7588a = i;
        this.f7589b = i2;
        this.f7590c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ee4)) {
            return false;
        }
        ee4 ee4Var = (ee4) obj;
        return this.f7588a == ee4Var.f7588a && this.f7589b == ee4Var.f7589b && this.f7590c == ee4Var.f7590c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f7590c) + tc5.m10160c(this.f7589b, Integer.hashCode(this.f7588a) * 31, 31);
    }

    public final String toString() {
        return tc5.m10174q(tc5.m10178u("BidiRun(start=", this.f7588a, ", end=", this.f7589b, ", isRtl="), this.f7590c, ")");
    }
}
