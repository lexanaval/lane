package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zj6 implements ak6 {

    /* JADX INFO: renamed from: a */
    public final String f43464a;

    /* JADX INFO: renamed from: b */
    public final List f43465b;

    /* JADX INFO: renamed from: c */
    public final int f43466c;

    /* JADX INFO: renamed from: d */
    public final int f43467d;

    /* JADX INFO: renamed from: e */
    public final int f43468e;

    /* JADX INFO: renamed from: f */
    public final boolean f43469f;

    /* JADX INFO: renamed from: g */
    public final String f43470g;

    /* JADX INFO: renamed from: h */
    public final boolean f43471h;

    /* JADX INFO: renamed from: i */
    public final es6 f43472i;

    /* JADX INFO: renamed from: j */
    public final Long f43473j;

    public zj6(String str, List list, int i, int i2, int i3, boolean z, String str2, boolean z2, es6 es6Var, Long l) {
        str.getClass();
        es6Var.getClass();
        this.f43464a = str;
        this.f43465b = list;
        this.f43466c = i;
        this.f43467d = i2;
        this.f43468e = i3;
        this.f43469f = z;
        this.f43470g = str2;
        this.f43471h = z2;
        this.f43472i = es6Var;
        this.f43473j = l;
    }

    /* JADX INFO: renamed from: a */
    public static zj6 m12985a(zj6 zj6Var, List list, int i) {
        String str = zj6Var.f43464a;
        int i2 = zj6Var.f43466c;
        int i3 = (i & 8) != 0 ? zj6Var.f43467d : 1;
        int i4 = (i & 16) != 0 ? zj6Var.f43468e : 0;
        boolean z = zj6Var.f43469f;
        String str2 = zj6Var.f43470g;
        boolean z2 = zj6Var.f43471h;
        es6 es6Var = zj6Var.f43472i;
        Long l = zj6Var.f43473j;
        str.getClass();
        es6Var.getClass();
        return new zj6(str, list, i2, i3, i4, z, str2, z2, es6Var, l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj6)) {
            return false;
        }
        zj6 zj6Var = (zj6) obj;
        return z14.m12812k(this.f43464a, zj6Var.f43464a) && this.f43465b.equals(zj6Var.f43465b) && this.f43466c == zj6Var.f43466c && this.f43467d == zj6Var.f43467d && this.f43468e == zj6Var.f43468e && this.f43469f == zj6Var.f43469f && z14.m12812k(this.f43470g, zj6Var.f43470g) && this.f43471h == zj6Var.f43471h && this.f43472i == zj6Var.f43472i && z14.m12812k(this.f43473j, zj6Var.f43473j);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(tc5.m10160c(this.f43468e, tc5.m10160c(this.f43467d, tc5.m10160c(this.f43466c, wv8.m11682a(this.f43464a.hashCode() * 31, 31, this.f43465b), 31), 31), 31), 31, this.f43469f);
        String str = this.f43470g;
        int iHashCode = (this.f43472i.hashCode() + wv8.m11683b((iM11683b + (str == null ? 0 : str.hashCode())) * 31, 31, this.f43471h)) * 31;
        Long l = this.f43473j;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayQueue(playlistId=");
        sb.append(this.f43464a);
        sb.append(", tracks=");
        sb.append(this.f43465b);
        sb.append(", startIndex=");
        sb.append(this.f43466c);
        sb.append(", nextPage=");
        sb.append(this.f43467d);
        sb.append(", totalPages=");
        sb.append(this.f43468e);
        sb.append(", shuffle=");
        sb.append(this.f43469f);
        sb.append(", platform=");
        tc5.m10183z(sb, this.f43470g, ", isOffline=", this.f43471h, ", sort=");
        sb.append(this.f43472i);
        sb.append(", playbackCommandRevision=");
        sb.append(this.f43473j);
        sb.append(")");
        return sb.toString();
    }
}
