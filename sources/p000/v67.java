package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v67 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f36662i = 0;

    /* JADX INFO: renamed from: a */
    public final List f36663a;

    /* JADX INFO: renamed from: b */
    public final boolean f36664b;

    /* JADX INFO: renamed from: c */
    public final boolean f36665c;

    /* JADX INFO: renamed from: d */
    public final boolean f36666d;

    /* JADX INFO: renamed from: e */
    public final boolean f36667e;

    /* JADX INFO: renamed from: f */
    public final String f36668f;

    /* JADX INFO: renamed from: g */
    public final p67 f36669g;

    /* JADX INFO: renamed from: h */
    public final Map f36670h;

    static {
        ej0 ej0Var = fj0.Companion;
    }

    public v67(List list, boolean z, boolean z2, boolean z3, boolean z4, String str, p67 p67Var, Map map) {
        this.f36663a = list;
        this.f36664b = z;
        this.f36665c = z2;
        this.f36666d = z3;
        this.f36667e = z4;
        this.f36668f = str;
        this.f36669g = p67Var;
        this.f36670h = map;
    }

    /* JADX INFO: renamed from: a */
    public static v67 m10959a(v67 v67Var, ArrayList arrayList, boolean z, boolean z2, boolean z3, String str, p67 p67Var, Map map, int i) {
        List list = arrayList;
        if ((i & 1) != 0) {
            list = v67Var.f36663a;
        }
        List list2 = list;
        boolean z4 = v67Var.f36664b;
        if ((i & 4) != 0) {
            z = v67Var.f36665c;
        }
        boolean z5 = z;
        if ((i & 8) != 0) {
            z2 = v67Var.f36666d;
        }
        boolean z6 = z2;
        if ((i & 16) != 0) {
            z3 = v67Var.f36667e;
        }
        boolean z7 = z3;
        if ((i & 32) != 0) {
            str = v67Var.f36668f;
        }
        String str2 = str;
        if ((i & 64) != 0) {
            p67Var = v67Var.f36669g;
        }
        p67 p67Var2 = p67Var;
        Map map2 = (i & 128) != 0 ? v67Var.f36670h : map;
        v67Var.getClass();
        list2.getClass();
        map2.getClass();
        return new v67(list2, z4, z5, z6, z7, str2, p67Var2, map2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v67)) {
            return false;
        }
        v67 v67Var = (v67) obj;
        return z14.m12812k(this.f36663a, v67Var.f36663a) && this.f36664b == v67Var.f36664b && this.f36665c == v67Var.f36665c && this.f36666d == v67Var.f36666d && this.f36667e == v67Var.f36667e && z14.m12812k(this.f36668f, v67Var.f36668f) && z14.m12812k(this.f36669g, v67Var.f36669g) && z14.m12812k(this.f36670h, v67Var.f36670h);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(this.f36663a.hashCode() * 31, 31, this.f36664b), 31, this.f36665c), 31, this.f36666d), 31, this.f36667e);
        String str = this.f36668f;
        int iHashCode = (iM11683b + (str == null ? 0 : str.hashCode())) * 31;
        p67 p67Var = this.f36669g;
        return this.f36670h.hashCode() + ((iHashCode + (p67Var != null ? p67Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfileBadgeUiState(items=");
        sb.append(this.f36663a);
        sb.append(", isSelf=");
        sb.append(this.f36664b);
        sb.append(", isLoading=");
        tc5.m10157B(sb, this.f36665c, ", isLoadingMore=", this.f36666d, ", hasMore=");
        tc5.m10156A(sb, this.f36667e, ", error=", this.f36668f, ", detail=");
        sb.append(this.f36669g);
        sb.append(", collectionTitles=");
        sb.append(this.f36670h);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ v67(int i, boolean z) {
        z = (i & 2) != 0 ? false : z;
        this(wn2.f38991i, z, false, false, false, null, null, xn2.f40641i);
    }
}
