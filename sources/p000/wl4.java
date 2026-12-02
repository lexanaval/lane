package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wl4 {

    /* JADX INFO: renamed from: a */
    public final zl4 f38933a;

    /* JADX INFO: renamed from: b */
    public final am4 f38934b;

    static {
        yl4 yl4Var = zl4.Companion;
    }

    public wl4(zl4 zl4Var, am4 am4Var) {
        zl4Var.getClass();
        this.f38933a = zl4Var;
        this.f38934b = am4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wl4)) {
            return false;
        }
        wl4 wl4Var = (wl4) obj;
        return z14.m12812k(this.f38933a, wl4Var.f38933a) && this.f38934b == wl4Var.f38934b;
    }

    public final int hashCode() {
        return this.f38934b.hashCode() + (this.f38933a.hashCode() * 31);
    }

    public final String toString() {
        return "LibraryOverviewLoad(overview=" + this.f38933a + ", source=" + this.f38934b + ")";
    }
}
