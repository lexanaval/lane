package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class as0 {

    /* JADX INFO: renamed from: a */
    public final String f1582a;

    /* JADX INFO: renamed from: b */
    public final List f1583b;

    /* JADX INFO: renamed from: c */
    public final Integer f1584c;

    /* JADX INFO: renamed from: d */
    public final boolean f1585d;

    /* JADX INFO: renamed from: e */
    public final boolean f1586e;

    /* JADX INFO: renamed from: f */
    public final boolean f1587f;

    /* JADX INFO: renamed from: g */
    public final String f1588g;

    public as0(String str, List list, Integer num, boolean z, boolean z2, boolean z3, String str2) {
        str.getClass();
        this.f1582a = str;
        this.f1583b = list;
        this.f1584c = num;
        this.f1585d = z;
        this.f1586e = z2;
        this.f1587f = z3;
        this.f1588g = str2;
    }

    /* JADX INFO: renamed from: a */
    public static as0 m579a(as0 as0Var, ArrayList arrayList, Integer num, boolean z, boolean z2, boolean z3, String str, int i) {
        List list = arrayList;
        String str2 = as0Var.f1582a;
        if ((i & 2) != 0) {
            list = as0Var.f1583b;
        }
        if ((i & 4) != 0) {
            num = as0Var.f1584c;
        }
        if ((i & 16) != 0) {
            z2 = as0Var.f1586e;
        }
        if ((i & 32) != 0) {
            z3 = as0Var.f1587f;
        }
        if ((i & 64) != 0) {
            str = as0Var.f1588g;
        }
        String str3 = str;
        as0Var.getClass();
        str2.getClass();
        list.getClass();
        Integer num2 = num;
        return new as0(str2, list, num2, z, z2, z3, str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as0)) {
            return false;
        }
        as0 as0Var = (as0) obj;
        return z14.m12812k(this.f1582a, as0Var.f1582a) && z14.m12812k(this.f1583b, as0Var.f1583b) && z14.m12812k(this.f1584c, as0Var.f1584c) && this.f1585d == as0Var.f1585d && this.f1586e == as0Var.f1586e && this.f1587f == as0Var.f1587f && z14.m12812k(this.f1588g, as0Var.f1588g);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(this.f1582a.hashCode() * 31, 31, this.f1583b);
        Integer num = this.f1584c;
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b((iM11682a + (num == null ? 0 : num.hashCode())) * 31, 31, this.f1585d), 31, this.f1586e), 31, this.f1587f);
        String str = this.f1588g;
        return iM11683b + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BadgeOwnersUiState(query=");
        sb.append(this.f1582a);
        sb.append(", items=");
        sb.append(this.f1583b);
        sb.append(", totalCount=");
        sb.append(this.f1584c);
        sb.append(", isLoading=");
        sb.append(this.f1585d);
        sb.append(", isLoadingMore=");
        tc5.m10157B(sb, this.f1586e, ", hasMore=", this.f1587f, ", error=");
        return ov6.m8187o(sb, this.f1588g, ")");
    }

    public /* synthetic */ as0(int i, String str) {
        this((i & 1) != 0 ? "" : str, wn2.f38991i, null, true, false, false, null);
    }
}
