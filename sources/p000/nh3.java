package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nh3 {

    /* JADX INFO: renamed from: a */
    public final int f23814a;

    /* JADX INFO: renamed from: b */
    public final int f23815b;

    /* JADX INFO: renamed from: c */
    public final boolean f23816c;

    /* JADX INFO: renamed from: d */
    public final int f23817d;

    /* JADX INFO: renamed from: e */
    public final boolean f23818e;

    /* JADX INFO: renamed from: f */
    public final String f23819f;

    /* JADX INFO: renamed from: g */
    public final String f23820g;

    /* JADX INFO: renamed from: h */
    public final boolean f23821h;

    /* JADX INFO: renamed from: i */
    public final boolean f23822i;

    public nh3(int i, int i2, boolean z, int i3, boolean z2, String str, String str2, boolean z3, boolean z4) {
        this.f23814a = i;
        this.f23815b = i2;
        this.f23816c = z;
        this.f23817d = i3;
        this.f23818e = z2;
        this.f23819f = str;
        this.f23820g = str2;
        this.f23821h = z3;
        this.f23822i = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nh3)) {
            return false;
        }
        nh3 nh3Var = (nh3) obj;
        return this.f23814a == nh3Var.f23814a && this.f23815b == nh3Var.f23815b && this.f23816c == nh3Var.f23816c && this.f23817d == nh3Var.f23817d && this.f23818e == nh3Var.f23818e && this.f23819f.equals(nh3Var.f23819f) && z14.m12812k(this.f23820g, nh3Var.f23820g) && this.f23821h == nh3Var.f23821h && this.f23822i == nh3Var.f23822i;
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11683b(tc5.m10160c(this.f23817d, wv8.m11683b(tc5.m10160c(this.f23815b, Integer.hashCode(this.f23814a) * 31, 31), 31, this.f23816c), 31), 31, this.f23818e), this.f23819f, 31);
        String str = this.f23820g;
        return Boolean.hashCode(this.f23822i) + wv8.m11683b((iM11684c + (str == null ? 0 : str.hashCode())) * 31, 31, this.f23821h);
    }

    public final String toString() {
        StringBuilder sbM10178u = tc5.m10178u("HomePaginationViewport(index=", this.f23814a, ", offset=", this.f23815b, ", isScrolling=");
        sbM10178u.append(this.f23816c);
        sbM10178u.append(", remainingSections=");
        sbM10178u.append(this.f23817d);
        sbM10178u.append(", canLoad=");
        tc5.m10156A(sbM10178u, this.f23818e, ", snapshotId=", this.f23819f, ", cursor=");
        tc5.m10183z(sbM10178u, this.f23820g, ", layoutMatchesPage=", this.f23821h, ", reset=");
        return tc5.m10174q(sbM10178u, this.f23822i, ")");
    }
}
