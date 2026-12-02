package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fo5 {

    /* JADX INFO: renamed from: a */
    public final kn5 f9709a;

    /* JADX INFO: renamed from: b */
    public final List f9710b;

    /* JADX INFO: renamed from: c */
    public final boolean f9711c;

    /* JADX INFO: renamed from: d */
    public final boolean f9712d;

    /* JADX INFO: renamed from: e */
    public final boolean f9713e;

    /* JADX INFO: renamed from: f */
    public final uk5 f9714f;

    /* JADX INFO: renamed from: g */
    public final uk5 f9715g;

    /* JADX INFO: renamed from: h */
    public final boolean f9716h;

    /* JADX INFO: renamed from: i */
    public final uk5 f9717i;

    /* JADX INFO: renamed from: j */
    public final ok6 f9718j;

    public /* synthetic */ fo5(kn5 kn5Var, List list, boolean z, uk5 uk5Var, int i) {
        this((i & 1) != 0 ? kn5.All : kn5Var, (i & 2) != 0 ? wn2.f38991i : list, (i & 4) != 0 ? true : z, false, false, (i & 32) != 0 ? null : uk5Var, null, false, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static fo5 m3597a(fo5 fo5Var, kn5 kn5Var, List list, boolean z, boolean z2, boolean z3, uk5 uk5Var, uk5 uk5Var2, boolean z4, uk5 uk5Var3, ok6 ok6Var, int i) {
        if ((i & 1) != 0) {
            kn5Var = fo5Var.f9709a;
        }
        kn5 kn5Var2 = kn5Var;
        if ((i & 2) != 0) {
            list = fo5Var.f9710b;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            z = fo5Var.f9711c;
        }
        boolean z5 = z;
        if ((i & 8) != 0) {
            z2 = fo5Var.f9712d;
        }
        boolean z6 = z2;
        boolean z7 = (i & 16) != 0 ? fo5Var.f9713e : z3;
        uk5 uk5Var4 = (i & 32) != 0 ? fo5Var.f9714f : uk5Var;
        uk5 uk5Var5 = (i & 64) != 0 ? fo5Var.f9715g : uk5Var2;
        boolean z8 = (i & 128) != 0 ? fo5Var.f9716h : z4;
        uk5 uk5Var6 = (i & 256) != 0 ? fo5Var.f9717i : uk5Var3;
        ok6 ok6Var2 = (i & 512) != 0 ? fo5Var.f9718j : ok6Var;
        fo5Var.getClass();
        kn5Var2.getClass();
        list2.getClass();
        return new fo5(kn5Var2, list2, z5, z6, z7, uk5Var4, uk5Var5, z8, uk5Var6, ok6Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fo5)) {
            return false;
        }
        fo5 fo5Var = (fo5) obj;
        return this.f9709a == fo5Var.f9709a && z14.m12812k(this.f9710b, fo5Var.f9710b) && this.f9711c == fo5Var.f9711c && this.f9712d == fo5Var.f9712d && this.f9713e == fo5Var.f9713e && z14.m12812k(this.f9714f, fo5Var.f9714f) && z14.m12812k(this.f9715g, fo5Var.f9715g) && this.f9716h == fo5Var.f9716h && z14.m12812k(this.f9717i, fo5Var.f9717i) && z14.m12812k(this.f9718j, fo5Var.f9718j);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11682a(this.f9709a.hashCode() * 31, 31, this.f9710b), 31, this.f9711c), 31, this.f9712d), 31, this.f9713e);
        uk5 uk5Var = this.f9714f;
        int iHashCode = (iM11683b + (uk5Var == null ? 0 : uk5Var.hashCode())) * 31;
        uk5 uk5Var2 = this.f9715g;
        int iM11683b2 = wv8.m11683b((iHashCode + (uk5Var2 == null ? 0 : uk5Var2.hashCode())) * 31, 31, this.f9716h);
        uk5 uk5Var3 = this.f9717i;
        int iHashCode2 = (iM11683b2 + (uk5Var3 == null ? 0 : uk5Var3.hashCode())) * 31;
        ok6 ok6Var = this.f9718j;
        return iHashCode2 + (ok6Var != null ? ok6Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotificationsUiState(filter=");
        sb.append(this.f9709a);
        sb.append(", items=");
        sb.append(this.f9710b);
        sb.append(", isLoading=");
        tc5.m10157B(sb, this.f9711c, ", isLoadingMore=", this.f9712d, ", hasMore=");
        sb.append(this.f9713e);
        sb.append(", error=");
        sb.append(this.f9714f);
        sb.append(", loadMoreError=");
        sb.append(this.f9715g);
        sb.append(", isMarkingAllRead=");
        sb.append(this.f9716h);
        sb.append(", markAllReadError=");
        sb.append(this.f9717i);
        sb.append(", invitation=");
        sb.append(this.f9718j);
        sb.append(")");
        return sb.toString();
    }

    public fo5(kn5 kn5Var, List list, boolean z, boolean z2, boolean z3, uk5 uk5Var, uk5 uk5Var2, boolean z4, uk5 uk5Var3, ok6 ok6Var) {
        kn5Var.getClass();
        this.f9709a = kn5Var;
        this.f9710b = list;
        this.f9711c = z;
        this.f9712d = z2;
        this.f9713e = z3;
        this.f9714f = uk5Var;
        this.f9715g = uk5Var2;
        this.f9716h = z4;
        this.f9717i = uk5Var3;
        this.f9718j = ok6Var;
    }
}
