package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fr4 {

    /* JADX INFO: renamed from: a */
    public final List f9846a;

    /* JADX INFO: renamed from: b */
    public final boolean f9847b;

    /* JADX INFO: renamed from: c */
    public final boolean f9848c;

    /* JADX INFO: renamed from: d */
    public final boolean f9849d;

    /* JADX INFO: renamed from: e */
    public final boolean f9850e;

    /* JADX INFO: renamed from: f */
    public final String f9851f;

    /* JADX INFO: renamed from: g */
    public final uk5 f9852g;

    /* JADX INFO: renamed from: h */
    public final uk5 f9853h;

    /* JADX INFO: renamed from: i */
    public final long f9854i;

    public /* synthetic */ fr4(ArrayList arrayList, boolean z, String str, uk5 uk5Var, long j, int i) {
        this((i & 1) != 0 ? wn2.f38991i : arrayList, false, false, false, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : str, (i & 64) != 0 ? null : uk5Var, null, j);
    }

    /* JADX INFO: renamed from: a */
    public static fr4 m3620a(fr4 fr4Var, ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, String str, uk5 uk5Var, uk5 uk5Var2, long j, int i) {
        List list = arrayList;
        if ((i & 1) != 0) {
            list = fr4Var.f9846a;
        }
        List list2 = list;
        if ((i & 2) != 0) {
            z = fr4Var.f9847b;
        }
        boolean z5 = z;
        if ((i & 4) != 0) {
            z2 = fr4Var.f9848c;
        }
        boolean z6 = z2;
        boolean z7 = (i & 8) != 0 ? fr4Var.f9849d : z3;
        boolean z8 = (i & 16) != 0 ? fr4Var.f9850e : z4;
        String str2 = (i & 32) != 0 ? fr4Var.f9851f : str;
        uk5 uk5Var3 = (i & 64) != 0 ? fr4Var.f9852g : uk5Var;
        uk5 uk5Var4 = (i & 128) != 0 ? fr4Var.f9853h : uk5Var2;
        long j2 = (i & 256) != 0 ? fr4Var.f9854i : j;
        fr4Var.getClass();
        list2.getClass();
        return new fr4(list2, z5, z6, z7, z8, str2, uk5Var3, uk5Var4, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fr4)) {
            return false;
        }
        fr4 fr4Var = (fr4) obj;
        return z14.m12812k(this.f9846a, fr4Var.f9846a) && this.f9847b == fr4Var.f9847b && this.f9848c == fr4Var.f9848c && this.f9849d == fr4Var.f9849d && this.f9850e == fr4Var.f9850e && z14.m12812k(this.f9851f, fr4Var.f9851f) && z14.m12812k(this.f9852g, fr4Var.f9852g) && z14.m12812k(this.f9853h, fr4Var.f9853h) && this.f9854i == fr4Var.f9854i;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(this.f9846a.hashCode() * 31, 31, this.f9847b), 31, this.f9848c), 31, this.f9849d), 31, this.f9850e);
        String str = this.f9851f;
        int iHashCode = (iM11683b + (str == null ? 0 : str.hashCode())) * 31;
        uk5 uk5Var = this.f9852g;
        int iHashCode2 = (iHashCode + (uk5Var == null ? 0 : uk5Var.hashCode())) * 31;
        uk5 uk5Var2 = this.f9853h;
        return Long.hashCode(this.f9854i) + ((iHashCode2 + (uk5Var2 != null ? uk5Var2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListeningHistoryUiState(items=");
        sb.append(this.f9846a);
        sb.append(", isLoading=");
        sb.append(this.f9847b);
        sb.append(", isRefreshing=");
        tc5.m10157B(sb, this.f9848c, ", isLoadingMore=", this.f9849d, ", hasMore=");
        tc5.m10156A(sb, this.f9850e, ", nextCursor=", this.f9851f, ", error=");
        sb.append(this.f9852g);
        sb.append(", loadMoreError=");
        sb.append(this.f9853h);
        sb.append(", sessionRevision=");
        return ml1.m7223k(this.f9854i, ")", sb);
    }

    public fr4(List list, boolean z, boolean z2, boolean z3, boolean z4, String str, uk5 uk5Var, uk5 uk5Var2, long j) {
        this.f9846a = list;
        this.f9847b = z;
        this.f9848c = z2;
        this.f9849d = z3;
        this.f9850e = z4;
        this.f9851f = str;
        this.f9852g = uk5Var;
        this.f9853h = uk5Var2;
        this.f9854i = j;
    }
}
