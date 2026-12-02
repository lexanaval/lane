package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cs6 {

    /* JADX INFO: renamed from: a */
    public final String f5040a;

    /* JADX INFO: renamed from: b */
    public final List f5041b;

    /* JADX INFO: renamed from: c */
    public final boolean f5042c;

    /* JADX INFO: renamed from: d */
    public final boolean f5043d;

    /* JADX INFO: renamed from: e */
    public final boolean f5044e;

    /* JADX INFO: renamed from: f */
    public final boolean f5045f;

    /* JADX INFO: renamed from: g */
    public final String f5046g;

    public /* synthetic */ cs6(int i, String str, boolean z) {
        this((i & 1) != 0 ? "" : str, wn2.f38991i, (i & 4) != 0 ? false : z, false, false, false, null);
    }

    /* JADX INFO: renamed from: a */
    public static cs6 m2101a(cs6 cs6Var, String str, ArrayList arrayList, boolean z, boolean z2, boolean z3, String str2, int i) {
        if ((i & 1) != 0) {
            str = cs6Var.f5040a;
        }
        String str3 = str;
        List list = arrayList;
        if ((i & 2) != 0) {
            list = cs6Var.f5041b;
        }
        List list2 = list;
        boolean z4 = (i & 4) != 0 ? cs6Var.f5042c : false;
        if ((i & 8) != 0) {
            z = cs6Var.f5043d;
        }
        boolean z5 = z;
        if ((i & 16) != 0) {
            z2 = cs6Var.f5044e;
        }
        boolean z6 = z2;
        if ((i & 32) != 0) {
            z3 = cs6Var.f5045f;
        }
        boolean z7 = z3;
        if ((i & 64) != 0) {
            str2 = cs6Var.f5046g;
        }
        cs6Var.getClass();
        str3.getClass();
        list2.getClass();
        return new cs6(str3, list2, z4, z5, z6, z7, str2);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2102b() {
        return !nl8.m7654p0(this.f5040a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cs6)) {
            return false;
        }
        cs6 cs6Var = (cs6) obj;
        return z14.m12812k(this.f5040a, cs6Var.f5040a) && z14.m12812k(this.f5041b, cs6Var.f5041b) && this.f5042c == cs6Var.f5042c && this.f5043d == cs6Var.f5043d && this.f5044e == cs6Var.f5044e && this.f5045f == cs6Var.f5045f && z14.m12812k(this.f5046g, cs6Var.f5046g);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11682a(this.f5040a.hashCode() * 31, 31, this.f5041b), 31, this.f5042c), 31, this.f5043d), 31, this.f5044e), 31, this.f5045f);
        String str = this.f5046g;
        return iM11683b + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaylistTrackSearchState(query=");
        sb.append(this.f5040a);
        sb.append(", tracks=");
        sb.append(this.f5041b);
        sb.append(", isLoading=");
        tc5.m10157B(sb, this.f5042c, ", isLoadingMore=", this.f5043d, ", hasMoreTracks=");
        tc5.m10157B(sb, this.f5044e, ", loadMoreError=", this.f5045f, ", errorMessage=");
        return ov6.m8187o(sb, this.f5046g, ")");
    }

    public cs6(String str, List list, boolean z, boolean z2, boolean z3, boolean z4, String str2) {
        str.getClass();
        this.f5040a = str;
        this.f5041b = list;
        this.f5042c = z;
        this.f5043d = z2;
        this.f5044e = z3;
        this.f5045f = z4;
        this.f5046g = str2;
    }
}
