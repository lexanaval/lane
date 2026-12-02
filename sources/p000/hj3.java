package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hj3 {

    /* JADX INFO: renamed from: p */
    public static final byte f12893p;

    /* JADX INFO: renamed from: a */
    public final oe9 f12894a;

    /* JADX INFO: renamed from: b */
    public final String f12895b;

    /* JADX INFO: renamed from: c */
    public final String f12896c;

    /* JADX INFO: renamed from: d */
    public final gh3 f12897d;

    /* JADX INFO: renamed from: e */
    public final List f12898e;

    /* JADX INFO: renamed from: f */
    public final List f12899f;

    /* JADX INFO: renamed from: g */
    public final boolean f12900g;

    /* JADX INFO: renamed from: h */
    public final boolean f12901h;

    /* JADX INFO: renamed from: i */
    public final boolean f12902i;

    /* JADX INFO: renamed from: j */
    public final boolean f12903j;

    /* JADX INFO: renamed from: k */
    public final boolean f12904k;

    /* JADX INFO: renamed from: l */
    public final String f12905l;

    /* JADX INFO: renamed from: m */
    public final String f12906m;

    /* JADX INFO: renamed from: n */
    public final String f12907n;

    /* JADX INFO: renamed from: o */
    public final String f12908o;

    static {
        ne9 ne9Var = oe9.Companion;
        f12893p = (byte) 8;
    }

    public /* synthetic */ hj3(String str, String str2, boolean z, String str3, int i) {
        String str4 = (i & 2) != 0 ? null : str;
        String str5 = (i & 4) != 0 ? null : str2;
        gh3 gh3Var = new gh3(0, 0);
        boolean z2 = (i & 64) != 0 ? true : z;
        String str6 = (i & 2048) != 0 ? null : str3;
        wn2 wn2Var = wn2.f38991i;
        this(null, str4, str5, gh3Var, wn2Var, wn2Var, z2, false, false, false, false, str6, null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static hj3 m4570a(hj3 hj3Var, oe9 oe9Var, gh3 gh3Var, List list, List list2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, String str3, String str4, int i) {
        oe9 oe9Var2 = (i & 1) != 0 ? hj3Var.f12894a : oe9Var;
        String str5 = hj3Var.f12895b;
        String str6 = hj3Var.f12896c;
        gh3 gh3Var2 = (i & 8) != 0 ? hj3Var.f12897d : gh3Var;
        List list3 = (i & 16) != 0 ? hj3Var.f12898e : list;
        List list4 = (i & 32) != 0 ? hj3Var.f12899f : list2;
        boolean z6 = (i & 64) != 0 ? hj3Var.f12900g : z;
        boolean z7 = (i & 128) != 0 ? hj3Var.f12901h : z2;
        boolean z8 = (i & 256) != 0 ? hj3Var.f12902i : z3;
        boolean z9 = (i & 512) != 0 ? hj3Var.f12903j : z4;
        boolean z10 = (i & 1024) != 0 ? hj3Var.f12904k : z5;
        String str7 = (i & 2048) != 0 ? hj3Var.f12905l : str;
        String str8 = (i & 4096) != 0 ? hj3Var.f12906m : str2;
        String str9 = (i & 8192) != 0 ? hj3Var.f12907n : str3;
        String str10 = (i & 16384) != 0 ? hj3Var.f12908o : str4;
        hj3Var.getClass();
        gh3Var2.getClass();
        list3.getClass();
        list4.getClass();
        return new hj3(oe9Var2, str5, str6, gh3Var2, list3, list4, z6, z7, z8, z9, z10, str7, str8, str9, str10);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4571b() {
        oe9 oe9Var = this.f12894a;
        return z14.m12812k(oe9Var != null ? oe9Var.f25267f : null, "preparing");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hj3)) {
            return false;
        }
        hj3 hj3Var = (hj3) obj;
        return z14.m12812k(this.f12894a, hj3Var.f12894a) && z14.m12812k(this.f12895b, hj3Var.f12895b) && z14.m12812k(this.f12896c, hj3Var.f12896c) && z14.m12812k(this.f12897d, hj3Var.f12897d) && z14.m12812k(this.f12898e, hj3Var.f12898e) && z14.m12812k(this.f12899f, hj3Var.f12899f) && this.f12900g == hj3Var.f12900g && this.f12901h == hj3Var.f12901h && this.f12902i == hj3Var.f12902i && this.f12903j == hj3Var.f12903j && this.f12904k == hj3Var.f12904k && z14.m12812k(this.f12905l, hj3Var.f12905l) && z14.m12812k(this.f12906m, hj3Var.f12906m) && z14.m12812k(this.f12907n, hj3Var.f12907n) && z14.m12812k(this.f12908o, hj3Var.f12908o);
    }

    public final int hashCode() {
        oe9 oe9Var = this.f12894a;
        int iHashCode = (oe9Var == null ? 0 : oe9Var.hashCode()) * 31;
        String str = this.f12895b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f12896c;
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11682a(wv8.m11682a((this.f12897d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f12898e), 31, this.f12899f), 31, this.f12900g), 31, this.f12901h), 31, this.f12902i), 31, this.f12903j), 31, this.f12904k);
        String str3 = this.f12905l;
        int iHashCode3 = (iM11683b + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f12906m;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f12907n;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f12908o;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeUiState(feed=");
        sb.append(this.f12894a);
        sb.append(", feedOwnerKey=");
        sb.append(this.f12895b);
        sb.append(", cacheScopeKey=");
        sb.append(this.f12896c);
        sb.append(", scrollPosition=");
        sb.append(this.f12897d);
        sb.append(", sections=");
        sb.append(this.f12898e);
        sb.append(", recent=");
        sb.append(this.f12899f);
        sb.append(", isLoading=");
        tc5.m10157B(sb, this.f12900g, ", isRefreshing=", this.f12901h, ", isPullRefreshing=");
        tc5.m10157B(sb, this.f12902i, ", isRecentLoading=", this.f12903j, ", isLoadingMore=");
        tc5.m10156A(sb, this.f12904k, ", errorMessage=", this.f12905l, ", recentError=");
        ml1.m7235w(sb, this.f12906m, ", loadMoreError=", this.f12907n, ", actionError=");
        return ov6.m8187o(sb, this.f12908o, ")");
    }

    public hj3(oe9 oe9Var, String str, String str2, gh3 gh3Var, List list, List list2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str3, String str4, String str5, String str6) {
        this.f12894a = oe9Var;
        this.f12895b = str;
        this.f12896c = str2;
        this.f12897d = gh3Var;
        this.f12898e = list;
        this.f12899f = list2;
        this.f12900g = z;
        this.f12901h = z2;
        this.f12902i = z3;
        this.f12903j = z4;
        this.f12904k = z5;
        this.f12905l = str3;
        this.f12906m = str4;
        this.f12907n = str5;
        this.f12908o = str6;
    }
}
