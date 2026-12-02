package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gh3 {

    /* JADX INFO: renamed from: a */
    public final int f11103a;

    /* JADX INFO: renamed from: b */
    public final int f11104b;

    public gh3(int i, int i2) {
        this.f11103a = i;
        this.f11104b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh3)) {
            return false;
        }
        gh3 gh3Var = (gh3) obj;
        return this.f11103a == gh3Var.f11103a && this.f11104b == gh3Var.f11104b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11104b) + (Integer.hashCode(this.f11103a) * 31);
    }

    public final String toString() {
        return tc5.m10169l("HomeFeedScrollPosition(index=", this.f11103a, ", offset=", this.f11104b, ")");
    }
}
