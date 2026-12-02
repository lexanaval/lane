package p000;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xm7 {

    /* JADX INFO: renamed from: n */
    public static final int f40609n;

    /* JADX INFO: renamed from: a */
    public final jk4 f40610a;

    /* JADX INFO: renamed from: b */
    public final List f40611b;

    /* JADX INFO: renamed from: c */
    public final List f40612c;

    /* JADX INFO: renamed from: d */
    public final Map f40613d;

    /* JADX INFO: renamed from: e */
    public final boolean f40614e;

    /* JADX INFO: renamed from: f */
    public final boolean f40615f;

    /* JADX INFO: renamed from: g */
    public final boolean f40616g;

    /* JADX INFO: renamed from: h */
    public final boolean f40617h;

    /* JADX INFO: renamed from: i */
    public final boolean f40618i;

    /* JADX INFO: renamed from: j */
    public final boolean f40619j;

    /* JADX INFO: renamed from: k */
    public final boolean f40620k;

    /* JADX INFO: renamed from: l */
    public final String f40621l;

    /* JADX INFO: renamed from: m */
    public final ul6 f40622m;

    static {
        tl6 tl6Var = ul6.Companion;
        ik4 ik4Var = jk4.Companion;
        f40609n = 8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ xm7(jk4 jk4Var, LinkedHashMap linkedHashMap, boolean z, boolean z2, String str, int i) {
        jk4 jk4Var2 = (i & 1) != 0 ? null : jk4Var;
        Map map = (i & 8) != 0 ? xn2.f40641i : linkedHashMap;
        boolean z3 = (i & 16) != 0 ? true : z;
        boolean z4 = (i & 1024) != 0 ? false : z2;
        String str2 = (i & 2048) != 0 ? null : str;
        wn2 wn2Var = wn2.f38991i;
        this(jk4Var2, wn2Var, wn2Var, map, z3, false, false, false, false, false, z4, str2, null);
    }

    /* JADX INFO: renamed from: a */
    public static xm7 m12240a(xm7 xm7Var, jk4 jk4Var, List list, List list2, LinkedHashMap linkedHashMap, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, ul6 ul6Var, int i) {
        if ((i & 1) != 0) {
            jk4Var = xm7Var.f40610a;
        }
        jk4 jk4Var2 = jk4Var;
        List list3 = (i & 2) != 0 ? xm7Var.f40611b : list;
        List list4 = (i & 4) != 0 ? xm7Var.f40612c : list2;
        Map map = (i & 8) != 0 ? xm7Var.f40613d : linkedHashMap;
        boolean z7 = (i & 16) != 0 ? xm7Var.f40614e : z;
        boolean z8 = (i & 32) != 0 ? xm7Var.f40615f : z2;
        boolean z9 = (i & 64) != 0 ? xm7Var.f40616g : z3;
        boolean z10 = (i & 128) != 0 ? xm7Var.f40617h : z4;
        boolean z11 = (i & 256) != 0 ? xm7Var.f40618i : z5;
        boolean z12 = (i & 512) != 0 ? xm7Var.f40619j : true;
        boolean z13 = (i & 1024) != 0 ? xm7Var.f40620k : z6;
        String str2 = (i & 2048) != 0 ? xm7Var.f40621l : str;
        ul6 ul6Var2 = (i & 4096) != 0 ? xm7Var.f40622m : ul6Var;
        xm7Var.getClass();
        list3.getClass();
        list4.getClass();
        map.getClass();
        return new xm7(jk4Var2, list3, list4, map, z7, z8, z9, z10, z11, z12, z13, str2, ul6Var2);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12241b() {
        jk4 jk4Var = this.f40610a;
        return (jk4Var == null || !yb4.m12591u(jk4Var) || this.f40614e || this.f40617h || this.f40618i || this.f40620k || this.f40622m != null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12242c() {
        jk4 jk4Var;
        if (this.f40614e || this.f40617h || this.f40620k || this.f40622m != null || (jk4Var = this.f40610a) == null || !yb4.m12591u(jk4Var)) {
            return false;
        }
        return !z14.m12812k(this.f40612c, this.f40611b) || this.f40618i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xm7)) {
            return false;
        }
        xm7 xm7Var = (xm7) obj;
        return z14.m12812k(this.f40610a, xm7Var.f40610a) && z14.m12812k(this.f40611b, xm7Var.f40611b) && z14.m12812k(this.f40612c, xm7Var.f40612c) && z14.m12812k(this.f40613d, xm7Var.f40613d) && this.f40614e == xm7Var.f40614e && this.f40615f == xm7Var.f40615f && this.f40616g == xm7Var.f40616g && this.f40617h == xm7Var.f40617h && this.f40618i == xm7Var.f40618i && this.f40619j == xm7Var.f40619j && this.f40620k == xm7Var.f40620k && z14.m12812k(this.f40621l, xm7Var.f40621l) && z14.m12812k(this.f40622m, xm7Var.f40622m);
    }

    public final int hashCode() {
        jk4 jk4Var = this.f40610a;
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(tc5.m10162e(this.f40613d, wv8.m11682a(wv8.m11682a((jk4Var == null ? 0 : jk4Var.hashCode()) * 31, 31, this.f40611b), 31, this.f40612c), 31), 31, this.f40614e), 31, this.f40615f), 31, this.f40616g), 31, this.f40617h), 31, this.f40618i), 31, this.f40619j), 31, this.f40620k);
        String str = this.f40621l;
        int iHashCode = (iM11683b + (str == null ? 0 : str.hashCode())) * 31;
        ul6 ul6Var = this.f40622m;
        return iHashCode + (ul6Var != null ? ul6Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReorderPlaylistUiState(collection=");
        sb.append(this.f40610a);
        sb.append(", confirmedTrackIds=");
        sb.append(this.f40611b);
        sb.append(", trackIds=");
        sb.append(this.f40612c);
        sb.append(", tracksById=");
        sb.append(this.f40613d);
        sb.append(", isLoading=");
        tc5.m10157B(sb, this.f40614e, ", isLoadingMore=", this.f40615f, ", hasMoreMetadata=");
        tc5.m10157B(sb, this.f40616g, ", isSaving=", this.f40617h, ", retryPending=");
        tc5.m10157B(sb, this.f40618i, ", refreshOnClose=", this.f40619j, ", accessRevoked=");
        tc5.m10156A(sb, this.f40620k, ", errorMessage=", this.f40621l, ", savedOrder=");
        sb.append(this.f40622m);
        sb.append(")");
        return sb.toString();
    }

    public xm7(jk4 jk4Var, List list, List list2, Map map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str, ul6 ul6Var) {
        this.f40610a = jk4Var;
        this.f40611b = list;
        this.f40612c = list2;
        this.f40613d = map;
        this.f40614e = z;
        this.f40615f = z2;
        this.f40616g = z3;
        this.f40617h = z4;
        this.f40618i = z5;
        this.f40619j = z6;
        this.f40620k = z7;
        this.f40621l = str;
        this.f40622m = ul6Var;
    }
}
