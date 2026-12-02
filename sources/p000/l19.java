package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l19 {

    /* JADX INFO: renamed from: a */
    public final boolean f18944a;

    /* JADX INFO: renamed from: b */
    public final List f18945b;

    /* JADX INFO: renamed from: c */
    public final boolean f18946c;

    /* JADX INFO: renamed from: d */
    public final boolean f18947d;

    /* JADX INFO: renamed from: e */
    public final String f18948e;

    /* JADX INFO: renamed from: f */
    public final boolean f18949f;

    public /* synthetic */ l19(int i) {
        this((i & 1) == 0, wn2.f38991i, false, false, null, false);
    }

    /* JADX INFO: renamed from: a */
    public static l19 m6488a(l19 l19Var, boolean z, List list, boolean z2, boolean z3, String str, boolean z4, int i) {
        if ((i & 1) != 0) {
            z = l19Var.f18944a;
        }
        boolean z5 = z;
        if ((i & 2) != 0) {
            list = l19Var.f18945b;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            z2 = l19Var.f18946c;
        }
        boolean z6 = z2;
        if ((i & 8) != 0) {
            z3 = l19Var.f18947d;
        }
        boolean z7 = z3;
        if ((i & 16) != 0) {
            str = l19Var.f18948e;
        }
        String str2 = str;
        if ((i & 32) != 0) {
            z4 = l19Var.f18949f;
        }
        list2.getClass();
        return new l19(z5, list2, z6, z7, str2, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l19)) {
            return false;
        }
        l19 l19Var = (l19) obj;
        return this.f18944a == l19Var.f18944a && z14.m12812k(this.f18945b, l19Var.f18945b) && this.f18946c == l19Var.f18946c && this.f18947d == l19Var.f18947d && z14.m12812k(this.f18948e, l19Var.f18948e) && this.f18949f == l19Var.f18949f;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11682a(Boolean.hashCode(this.f18944a) * 31, 31, this.f18945b), 31, this.f18946c), 31, this.f18947d);
        String str = this.f18948e;
        return Boolean.hashCode(this.f18949f) + ((iM11683b + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackCommentRepliesUiState(expanded=");
        sb.append(this.f18944a);
        sb.append(", items=");
        sb.append(this.f18945b);
        sb.append(", isLoading=");
        tc5.m10157B(sb, this.f18946c, ", isLoadingMore=", this.f18947d, ", error=");
        sb.append(this.f18948e);
        sb.append(", hasMore=");
        sb.append(this.f18949f);
        sb.append(")");
        return sb.toString();
    }

    public l19(boolean z, List list, boolean z2, boolean z3, String str, boolean z4) {
        this.f18944a = z;
        this.f18945b = list;
        this.f18946c = z2;
        this.f18947d = z3;
        this.f18948e = str;
        this.f18949f = z4;
    }
}
