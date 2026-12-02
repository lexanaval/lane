package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rn0 {

    /* JADX INFO: renamed from: q */
    public static final byte f30776q = cm0.f4635i;

    /* JADX INFO: renamed from: a */
    public final String f30777a;

    /* JADX INFO: renamed from: b */
    public final long f30778b;

    /* JADX INFO: renamed from: c */
    public final kl0 f30779c;

    /* JADX INFO: renamed from: d */
    public final List f30780d;

    /* JADX INFO: renamed from: e */
    public final List f30781e;

    /* JADX INFO: renamed from: f */
    public final String f30782f;

    /* JADX INFO: renamed from: g */
    public final fu0 f30783g;

    /* JADX INFO: renamed from: h */
    public final hn0 f30784h;

    /* JADX INFO: renamed from: i */
    public final boolean f30785i;

    /* JADX INFO: renamed from: j */
    public final boolean f30786j;

    /* JADX INFO: renamed from: k */
    public final boolean f30787k;

    /* JADX INFO: renamed from: l */
    public final boolean f30788l;

    /* JADX INFO: renamed from: m */
    public final String f30789m;

    /* JADX INFO: renamed from: n */
    public final Map f30790n;

    /* JADX INFO: renamed from: o */
    public final Map f30791o;

    /* JADX INFO: renamed from: p */
    public final cm0 f30792p;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ rn0(long j, int i, String str) {
        String str2 = (i & 1) != 0 ? null : str;
        long j2 = (i & 2) != 0 ? 0L : j;
        wn2 wn2Var = wn2.f38991i;
        hn0 hn0Var = hn0.f13047i;
        xn2 xn2Var = xn2.f40641i;
        this(str2, j2, null, wn2Var, wn2Var, "", null, hn0Var, true, false, false, false, null, xn2Var, xn2Var, null);
    }

    /* JADX INFO: renamed from: a */
    public static rn0 m9332a(rn0 rn0Var, long j, kl0 kl0Var, ArrayList arrayList, List list, String str, fu0 fu0Var, hn0 hn0Var, boolean z, boolean z2, boolean z3, boolean z4, String str2, Map map, Map map2, cm0 cm0Var, int i) {
        String str3 = rn0Var.f30777a;
        long j2 = (i & 2) != 0 ? rn0Var.f30778b : j;
        kl0 kl0Var2 = (i & 4) != 0 ? rn0Var.f30779c : kl0Var;
        List list2 = (i & 8) != 0 ? rn0Var.f30780d : arrayList;
        List list3 = (i & 16) != 0 ? rn0Var.f30781e : list;
        String str4 = (i & 32) != 0 ? rn0Var.f30782f : str;
        fu0 fu0Var2 = (i & 64) != 0 ? rn0Var.f30783g : fu0Var;
        hn0 hn0Var2 = (i & 128) != 0 ? rn0Var.f30784h : hn0Var;
        boolean z5 = (i & 256) != 0 ? rn0Var.f30785i : z;
        boolean z6 = (i & 512) != 0 ? rn0Var.f30786j : z2;
        boolean z7 = (i & 1024) != 0 ? rn0Var.f30787k : z3;
        boolean z8 = (i & 2048) != 0 ? rn0Var.f30788l : z4;
        String str5 = (i & 4096) != 0 ? rn0Var.f30789m : str2;
        Map map3 = (i & 8192) != 0 ? rn0Var.f30790n : map;
        Map map4 = (i & 16384) != 0 ? rn0Var.f30791o : map2;
        cm0 cm0Var2 = (i & 32768) != 0 ? rn0Var.f30792p : cm0Var;
        rn0Var.getClass();
        list2.getClass();
        list3.getClass();
        str4.getClass();
        hn0Var2.getClass();
        map3.getClass();
        map4.getClass();
        return new rn0(str3, j2, kl0Var2, list2, list3, str4, fu0Var2, hn0Var2, z5, z6, z7, z8, str5, map3, map4, cm0Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rn0)) {
            return false;
        }
        rn0 rn0Var = (rn0) obj;
        return z14.m12812k(this.f30777a, rn0Var.f30777a) && this.f30778b == rn0Var.f30778b && z14.m12812k(this.f30779c, rn0Var.f30779c) && z14.m12812k(this.f30780d, rn0Var.f30780d) && z14.m12812k(this.f30781e, rn0Var.f30781e) && z14.m12812k(this.f30782f, rn0Var.f30782f) && this.f30783g == rn0Var.f30783g && this.f30784h == rn0Var.f30784h && this.f30785i == rn0Var.f30785i && this.f30786j == rn0Var.f30786j && this.f30787k == rn0Var.f30787k && this.f30788l == rn0Var.f30788l && z14.m12812k(this.f30789m, rn0Var.f30789m) && z14.m12812k(this.f30790n, rn0Var.f30790n) && z14.m12812k(this.f30791o, rn0Var.f30791o) && z14.m12812k(this.f30792p, rn0Var.f30792p);
    }

    public final int hashCode() {
        String str = this.f30777a;
        int iM10161d = tc5.m10161d((str == null ? 0 : str.hashCode()) * 31, 31, this.f30778b);
        kl0 kl0Var = this.f30779c;
        int iM11684c = wv8.m11684c(wv8.m11682a(wv8.m11682a((iM10161d + (kl0Var == null ? 0 : kl0Var.hashCode())) * 31, 31, this.f30780d), 31, this.f30781e), this.f30782f, 31);
        fu0 fu0Var = this.f30783g;
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b((this.f30784h.hashCode() + ((iM11684c + (fu0Var == null ? 0 : fu0Var.hashCode())) * 31)) * 31, 31, this.f30785i), 31, this.f30786j), 31, this.f30787k), 31, this.f30788l);
        String str2 = this.f30789m;
        int iM10162e = tc5.m10162e(this.f30791o, tc5.m10162e(this.f30790n, (iM11683b + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        cm0 cm0Var = this.f30792p;
        return iM10162e + (cm0Var != null ? cm0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f30778b, "BadgeCatalogUiState(collectionId=", this.f30777a, ", modelPreparationGeneration=");
        sbM10177t.append(", collection=");
        sbM10177t.append(this.f30779c);
        sbM10177t.append(", collections=");
        sbM10177t.append(this.f30780d);
        sbM10177t.append(", drops=");
        sbM10177t.append(this.f30781e);
        sbM10177t.append(", query=");
        sbM10177t.append(this.f30782f);
        sbM10177t.append(", signal=");
        sbM10177t.append(this.f30783g);
        sbM10177t.append(", sort=");
        sbM10177t.append(this.f30784h);
        sbM10177t.append(", isLoading=");
        sbM10177t.append(this.f30785i);
        sbM10177t.append(", isLoadingMore=");
        sbM10177t.append(this.f30786j);
        sbM10177t.append(", hasMoreCollections=");
        sbM10177t.append(this.f30787k);
        sbM10177t.append(", hasMoreDrops=");
        sbM10177t.append(this.f30788l);
        sbM10177t.append(", error=");
        sbM10177t.append(this.f30789m);
        sbM10177t.append(", posters=");
        sbM10177t.append(this.f30790n);
        sbM10177t.append(", collectionPreviewUrlsById=");
        sbM10177t.append(this.f30791o);
        sbM10177t.append(", detail=");
        sbM10177t.append(this.f30792p);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }

    public rn0(String str, long j, kl0 kl0Var, List list, List list2, String str2, fu0 fu0Var, hn0 hn0Var, boolean z, boolean z2, boolean z3, boolean z4, String str3, Map map, Map map2, cm0 cm0Var) {
        this.f30777a = str;
        this.f30778b = j;
        this.f30779c = kl0Var;
        this.f30780d = list;
        this.f30781e = list2;
        this.f30782f = str2;
        this.f30783g = fu0Var;
        this.f30784h = hn0Var;
        this.f30785i = z;
        this.f30786j = z2;
        this.f30787k = z3;
        this.f30788l = z4;
        this.f30789m = str3;
        this.f30790n = map;
        this.f30791o = map2;
        this.f30792p = cm0Var;
    }
}
