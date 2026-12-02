package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rq6 {

    /* JADX INFO: renamed from: a */
    public final boolean f31008a;

    /* JADX INFO: renamed from: b */
    public final Set f31009b;

    /* JADX INFO: renamed from: c */
    public final boolean f31010c;

    /* JADX INFO: renamed from: d */
    public final boolean f31011d;

    /* JADX INFO: renamed from: e */
    public final boolean f31012e;

    /* JADX INFO: renamed from: f */
    public final String f31013f;

    public /* synthetic */ rq6(Set set, int i) {
        this((i & 1) == 0, (i & 2) != 0 ? co2.f4694i : set, false, false, false, null);
    }

    /* JADX INFO: renamed from: a */
    public static rq6 m9409a(rq6 rq6Var, Set set, boolean z, String str, int i) {
        boolean z2 = rq6Var.f31008a;
        if ((i & 2) != 0) {
            set = rq6Var.f31009b;
        }
        Set set2 = set;
        if ((i & 4) != 0) {
            z = rq6Var.f31010c;
        }
        boolean z3 = z;
        boolean z4 = (i & 8) != 0 ? rq6Var.f31011d : true;
        boolean z5 = (i & 16) != 0 ? rq6Var.f31012e : true;
        if ((i & 32) != 0) {
            str = rq6Var.f31013f;
        }
        set2.getClass();
        return new rq6(z2, set2, z3, z4, z5, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rq6)) {
            return false;
        }
        rq6 rq6Var = (rq6) obj;
        return this.f31008a == rq6Var.f31008a && z14.m12812k(this.f31009b, rq6Var.f31009b) && this.f31010c == rq6Var.f31010c && this.f31011d == rq6Var.f31011d && this.f31012e == rq6Var.f31012e && z14.m12812k(this.f31013f, rq6Var.f31013f);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(ov6.m8175c(this.f31009b, Boolean.hashCode(this.f31008a) * 31, 31), 31, this.f31010c), 31, this.f31011d), 31, this.f31012e);
        String str = this.f31013f;
        return iM11683b + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaylistSelectionState(active=");
        sb.append(this.f31008a);
        sb.append(", selectedIds=");
        sb.append(this.f31009b);
        sb.append(", allSelected=");
        tc5.m10157B(sb, this.f31010c, ", isSelectingAll=", this.f31011d, ", isRemoving=");
        sb.append(this.f31012e);
        sb.append(", error=");
        sb.append(this.f31013f);
        sb.append(")");
        return sb.toString();
    }

    public rq6(boolean z, Set set, boolean z2, boolean z3, boolean z4, String str) {
        this.f31008a = z;
        this.f31009b = set;
        this.f31010c = z2;
        this.f31011d = z3;
        this.f31012e = z4;
        this.f31013f = str;
    }
}
