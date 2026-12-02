package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j77 {

    /* JADX INFO: renamed from: a */
    public final x67 f15864a;

    /* JADX INFO: renamed from: b */
    public final List f15865b;

    /* JADX INFO: renamed from: c */
    public final boolean f15866c;

    /* JADX INFO: renamed from: d */
    public final boolean f15867d;

    /* JADX INFO: renamed from: e */
    public final boolean f15868e;

    /* JADX INFO: renamed from: f */
    public final uk5 f15869f;

    /* JADX INFO: renamed from: g */
    public final uk5 f15870g;

    public /* synthetic */ j77(x67 x67Var, boolean z, uk5 uk5Var, int i) {
        this((i & 1) != 0 ? x67.Followers : x67Var, wn2.f38991i, (i & 4) != 0 ? true : z, false, false, (i & 32) != 0 ? null : uk5Var, null);
    }

    /* JADX INFO: renamed from: a */
    public static j77 m5523a(j77 j77Var, List list, boolean z, boolean z2, boolean z3, uk5 uk5Var, uk5 uk5Var2, int i) {
        List list2 = list;
        x67 x67Var = j77Var.f15864a;
        if ((i & 2) != 0) {
            list2 = j77Var.f15865b;
        }
        if ((i & 4) != 0) {
            z = j77Var.f15866c;
        }
        if ((i & 8) != 0) {
            z2 = j77Var.f15867d;
        }
        if ((i & 16) != 0) {
            z3 = j77Var.f15868e;
        }
        if ((i & 32) != 0) {
            uk5Var = j77Var.f15869f;
        }
        if ((i & 64) != 0) {
            uk5Var2 = j77Var.f15870g;
        }
        uk5 uk5Var3 = uk5Var2;
        j77Var.getClass();
        x67Var.getClass();
        list2.getClass();
        uk5 uk5Var4 = uk5Var;
        boolean z4 = z3;
        boolean z5 = z2;
        return new j77(x67Var, list2, z, z5, z4, uk5Var4, uk5Var3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j77)) {
            return false;
        }
        j77 j77Var = (j77) obj;
        return this.f15864a == j77Var.f15864a && z14.m12812k(this.f15865b, j77Var.f15865b) && this.f15866c == j77Var.f15866c && this.f15867d == j77Var.f15867d && this.f15868e == j77Var.f15868e && z14.m12812k(this.f15869f, j77Var.f15869f) && z14.m12812k(this.f15870g, j77Var.f15870g);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11682a(this.f15864a.hashCode() * 31, 31, this.f15865b), 31, this.f15866c), 31, this.f15867d), 31, this.f15868e);
        uk5 uk5Var = this.f15869f;
        int iHashCode = (iM11683b + (uk5Var == null ? 0 : uk5Var.hashCode())) * 31;
        uk5 uk5Var2 = this.f15870g;
        return iHashCode + (uk5Var2 != null ? uk5Var2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfileConnectionsUiState(kind=");
        sb.append(this.f15864a);
        sb.append(", items=");
        sb.append(this.f15865b);
        sb.append(", isLoading=");
        tc5.m10157B(sb, this.f15866c, ", isLoadingMore=", this.f15867d, ", hasMore=");
        sb.append(this.f15868e);
        sb.append(", error=");
        sb.append(this.f15869f);
        sb.append(", loadMoreError=");
        sb.append(this.f15870g);
        sb.append(")");
        return sb.toString();
    }

    public j77(x67 x67Var, List list, boolean z, boolean z2, boolean z3, uk5 uk5Var, uk5 uk5Var2) {
        x67Var.getClass();
        this.f15864a = x67Var;
        this.f15865b = list;
        this.f15866c = z;
        this.f15867d = z2;
        this.f15868e = z3;
        this.f15869f = uk5Var;
        this.f15870g = uk5Var2;
    }
}
