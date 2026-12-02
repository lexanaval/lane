package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iv4 {

    /* JADX INFO: renamed from: a */
    public final wf6 f15264a;

    /* JADX INFO: renamed from: b */
    public final bp4 f15265b;

    /* JADX INFO: renamed from: c */
    public final float f15266c;

    /* JADX INFO: renamed from: d */
    public final zp9 f15267d;

    /* JADX INFO: renamed from: e */
    public final float f15268e;

    public iv4(wf6 wf6Var, bp4 bp4Var, float f, zp9 zp9Var) {
        bp4Var.getClass();
        this.f15264a = wf6Var;
        this.f15265b = bp4Var;
        this.f15266c = f;
        this.f15267d = zp9Var;
        if (zp9Var != null) {
            f = ov6.m8198z(bp4Var.mo526a() - 1, zp9Var.f43740d, 1.4f, zp9Var.f43737a);
        }
        this.f15268e = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iv4)) {
            return false;
        }
        iv4 iv4Var = (iv4) obj;
        return this.f15264a.equals(iv4Var.f15264a) && this.f15265b.equals(iv4Var.f15265b) && Float.compare(this.f15266c, iv4Var.f15266c) == 0 && z14.m12812k(this.f15267d, iv4Var.f15267d);
    }

    public final int hashCode() {
        int iM7213a = ml1.m7213a(this.f15266c, (this.f15265b.hashCode() + (this.f15264a.hashCode() * 31)) * 31, 31);
        zp9 zp9Var = this.f15267d;
        return iM7213a + (zp9Var == null ? 0 : zp9Var.hashCode());
    }

    public final String toString() {
        return "LyricsWordLayout(timed=" + this.f15264a + ", letters=" + this.f15265b + ", riseDuration=" + this.f15266c + ", emphasis=" + this.f15267d + ")";
    }
}
