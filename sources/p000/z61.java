package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z61 {

    /* JADX INFO: renamed from: a */
    public e42 f42957a;

    /* JADX INFO: renamed from: b */
    public ce4 f42958b;

    /* JADX INFO: renamed from: c */
    public x61 f42959c;

    /* JADX INFO: renamed from: d */
    public long f42960d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z61)) {
            return false;
        }
        z61 z61Var = (z61) obj;
        return z14.m12812k(this.f42957a, z61Var.f42957a) && this.f42958b == z61Var.f42958b && z14.m12812k(this.f42959c, z61Var.f42959c) && ib8.m4952a(this.f42960d, z61Var.f42960d);
    }

    public final int hashCode() {
        return Long.hashCode(this.f42960d) + ((this.f42959c.hashCode() + ((this.f42958b.hashCode() + (this.f42957a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f42957a + ", layoutDirection=" + this.f42958b + ", canvas=" + this.f42959c + ", size=" + ib8.m4958g(this.f42960d) + ")";
    }
}
