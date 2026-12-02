package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kp9 {

    /* JADX INFO: renamed from: q */
    public static final byte f18439q = wo9.f39083f;

    /* JADX INFO: renamed from: a */
    public final List f18440a;

    /* JADX INFO: renamed from: b */
    public final wo9 f18441b;

    /* JADX INFO: renamed from: c */
    public final long f18442c;

    /* JADX INFO: renamed from: d */
    public final ep9 f18443d;

    /* JADX INFO: renamed from: e */
    public final boolean f18444e;

    /* JADX INFO: renamed from: f */
    public final boolean f18445f;

    /* JADX INFO: renamed from: g */
    public final boolean f18446g;

    /* JADX INFO: renamed from: h */
    public final boolean f18447h;

    /* JADX INFO: renamed from: i */
    public final uk5 f18448i;

    /* JADX INFO: renamed from: j */
    public final boolean f18449j;

    /* JADX INFO: renamed from: k */
    public final boolean f18450k;

    /* JADX INFO: renamed from: l */
    public final uk5 f18451l;

    /* JADX INFO: renamed from: m */
    public final no9 f18452m;

    /* JADX INFO: renamed from: n */
    public final boolean f18453n;

    /* JADX INFO: renamed from: o */
    public final uk5 f18454o;

    /* JADX INFO: renamed from: p */
    public final boolean f18455p;

    public kp9(List list, wo9 wo9Var, long j, ep9 ep9Var, boolean z, boolean z2, boolean z3, boolean z4, uk5 uk5Var, boolean z5, boolean z6, uk5 uk5Var2, no9 no9Var, boolean z7, uk5 uk5Var3, boolean z8) {
        this.f18440a = list;
        this.f18441b = wo9Var;
        this.f18442c = j;
        this.f18443d = ep9Var;
        this.f18444e = z;
        this.f18445f = z2;
        this.f18446g = z3;
        this.f18447h = z4;
        this.f18448i = uk5Var;
        this.f18449j = z5;
        this.f18450k = z6;
        this.f18451l = uk5Var2;
        this.f18452m = no9Var;
        this.f18453n = z7;
        this.f18454o = uk5Var3;
        this.f18455p = z8;
    }

    /* JADX INFO: renamed from: a */
    public static kp9 m6375a(kp9 kp9Var, List list, wo9 wo9Var, long j, ep9 ep9Var, boolean z, boolean z2, boolean z3, boolean z4, uk5 uk5Var, boolean z5, boolean z6, uk5 uk5Var2, no9 no9Var, boolean z7, uk5 uk5Var3, int i) {
        List list2 = (i & 1) != 0 ? kp9Var.f18440a : list;
        wo9 wo9Var2 = (i & 2) != 0 ? kp9Var.f18441b : wo9Var;
        long j2 = (i & 4) != 0 ? kp9Var.f18442c : j;
        ep9 ep9Var2 = (i & 8) != 0 ? kp9Var.f18443d : ep9Var;
        boolean z8 = (i & 16) != 0 ? kp9Var.f18444e : z;
        boolean z9 = (i & 32) != 0 ? kp9Var.f18445f : z2;
        boolean z10 = (i & 64) != 0 ? kp9Var.f18446g : z3;
        boolean z11 = (i & 128) != 0 ? kp9Var.f18447h : z4;
        uk5 uk5Var4 = (i & 256) != 0 ? kp9Var.f18448i : uk5Var;
        boolean z12 = (i & 512) != 0 ? kp9Var.f18449j : z5;
        boolean z13 = (i & 1024) != 0 ? kp9Var.f18450k : z6;
        uk5 uk5Var5 = (i & 2048) != 0 ? kp9Var.f18451l : uk5Var2;
        no9 no9Var2 = (i & 4096) != 0 ? kp9Var.f18452m : no9Var;
        List list3 = list2;
        boolean z14 = (i & 8192) != 0 ? kp9Var.f18453n : z7;
        if ((i & 16384) != 0) {
            uk5Var3 = kp9Var.f18454o;
        }
        boolean z15 = kp9Var.f18455p;
        kp9Var.getClass();
        list3.getClass();
        ep9Var2.getClass();
        return new kp9(list3, wo9Var2, j2, ep9Var2, z8, z9, z10, z11, uk5Var4, z12, z13, uk5Var5, no9Var2, z14, uk5Var3, z15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kp9)) {
            return false;
        }
        kp9 kp9Var = (kp9) obj;
        return z14.m12812k(this.f18440a, kp9Var.f18440a) && z14.m12812k(this.f18441b, kp9Var.f18441b) && this.f18442c == kp9Var.f18442c && this.f18443d == kp9Var.f18443d && this.f18444e == kp9Var.f18444e && this.f18445f == kp9Var.f18445f && this.f18446g == kp9Var.f18446g && this.f18447h == kp9Var.f18447h && z14.m12812k(this.f18448i, kp9Var.f18448i) && this.f18449j == kp9Var.f18449j && this.f18450k == kp9Var.f18450k && z14.m12812k(this.f18451l, kp9Var.f18451l) && z14.m12812k(this.f18452m, kp9Var.f18452m) && this.f18453n == kp9Var.f18453n && z14.m12812k(this.f18454o, kp9Var.f18454o) && this.f18455p == kp9Var.f18455p;
    }

    public final int hashCode() {
        int iHashCode = this.f18440a.hashCode() * 31;
        wo9 wo9Var = this.f18441b;
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b((this.f18443d.hashCode() + tc5.m10161d((iHashCode + (wo9Var == null ? 0 : wo9Var.hashCode())) * 31, 31, this.f18442c)) * 31, 31, this.f18444e), 31, this.f18445f), 31, this.f18446g), 31, this.f18447h);
        uk5 uk5Var = this.f18448i;
        int iM11683b2 = wv8.m11683b(wv8.m11683b((iM11683b + (uk5Var == null ? 0 : uk5Var.hashCode())) * 31, 31, this.f18449j), 31, this.f18450k);
        uk5 uk5Var2 = this.f18451l;
        int iHashCode2 = (iM11683b2 + (uk5Var2 == null ? 0 : uk5Var2.hashCode())) * 31;
        no9 no9Var = this.f18452m;
        int iM11683b3 = wv8.m11683b((iHashCode2 + (no9Var == null ? 0 : no9Var.hashCode())) * 31, 31, this.f18453n);
        uk5 uk5Var3 = this.f18454o;
        return Boolean.hashCode(this.f18455p) + ((iM11683b3 + (uk5Var3 != null ? uk5Var3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "WinterWishesUiState(wishes=" + this.f18440a + ", myWish=" + this.f18441b + ", totalWishes=" + this.f18442c + ", sort=" + this.f18443d + ", loaded=" + this.f18444e + ", loading=" + this.f18445f + ", loadingMore=" + this.f18446g + ", hasMore=" + this.f18447h + ", feedError=" + this.f18448i + ", failedLoadMore=" + this.f18449j + ", saving=" + this.f18450k + ", saveError=" + this.f18451l + ", greeting=" + this.f18452m + ", greetingLoading=" + this.f18453n + ", greetingError=" + this.f18454o + ", disabled=" + this.f18455p + ")";
    }

    public /* synthetic */ kp9(boolean z) {
        this(wn2.f38991i, null, 0L, ep9.f8177j, false, false, false, false, null, false, false, null, null, false, null, z);
    }
}
