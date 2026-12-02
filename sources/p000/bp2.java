package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bp2 {

    /* JADX INFO: renamed from: a */
    public final sw8 f3063a;

    /* JADX INFO: renamed from: b */
    public final sw8 f3064b;

    /* JADX INFO: renamed from: c */
    public final List f3065c;

    /* JADX INFO: renamed from: d */
    public final sw8 f3066d;

    /* JADX INFO: renamed from: e */
    public final sw8 f3067e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f3068f;

    /* JADX INFO: renamed from: g */
    public final String f3069g;

    /* JADX INFO: renamed from: h */
    public final sw8 f3070h;

    /* JADX INFO: renamed from: i */
    public final sw8 f3071i;

    /* JADX INFO: renamed from: j */
    public final sw8 f3072j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f3073k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f3074l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f3075m;

    /* JADX INFO: renamed from: n */
    public final ArrayList f3076n;

    /* JADX INFO: renamed from: o */
    public final sw8 f3077o;

    /* JADX INFO: renamed from: p */
    public final sw8 f3078p;

    /* JADX INFO: renamed from: q */
    public final sw8 f3079q;

    /* JADX INFO: renamed from: r */
    public final ArrayList f3080r;

    /* JADX INFO: renamed from: s */
    public final ArrayList f3081s;

    /* JADX INFO: renamed from: t */
    public final ArrayList f3082t;

    public bp2(sw8 sw8Var, sw8 sw8Var2, List list, sw8 sw8Var3, sw8 sw8Var4, ArrayList arrayList, String str, sw8 sw8Var5, sw8 sw8Var6, sw8 sw8Var7, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, sw8 sw8Var8, sw8 sw8Var9, sw8 sw8Var10, ArrayList arrayList6, ArrayList arrayList7, ArrayList arrayList8) {
        this.f3063a = sw8Var;
        this.f3064b = sw8Var2;
        this.f3065c = list;
        this.f3066d = sw8Var3;
        this.f3067e = sw8Var4;
        this.f3068f = arrayList;
        this.f3069g = str;
        this.f3070h = sw8Var5;
        this.f3071i = sw8Var6;
        this.f3072j = sw8Var7;
        this.f3073k = arrayList2;
        this.f3074l = arrayList3;
        this.f3075m = arrayList4;
        this.f3076n = arrayList5;
        this.f3077o = sw8Var8;
        this.f3078p = sw8Var9;
        this.f3079q = sw8Var10;
        this.f3080r = arrayList6;
        this.f3081s = arrayList7;
        this.f3082t = arrayList8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp2)) {
            return false;
        }
        bp2 bp2Var = (bp2) obj;
        return this.f3063a.equals(bp2Var.f3063a) && this.f3064b.equals(bp2Var.f3064b) && this.f3065c.equals(bp2Var.f3065c) && this.f3066d.equals(bp2Var.f3066d) && z14.m12812k(this.f3067e, bp2Var.f3067e) && this.f3068f.equals(bp2Var.f3068f) && this.f3069g.equals(bp2Var.f3069g) && this.f3070h.equals(bp2Var.f3070h) && this.f3071i.equals(bp2Var.f3071i) && this.f3072j.equals(bp2Var.f3072j) && this.f3073k.equals(bp2Var.f3073k) && this.f3074l.equals(bp2Var.f3074l) && this.f3075m.equals(bp2Var.f3075m) && this.f3076n.equals(bp2Var.f3076n) && this.f3077o.equals(bp2Var.f3077o) && this.f3078p.equals(bp2Var.f3078p) && this.f3079q.equals(bp2Var.f3079q) && this.f3080r.equals(bp2Var.f3080r) && this.f3081s.equals(bp2Var.f3081s) && this.f3082t.equals(bp2Var.f3082t);
    }

    public final int hashCode() {
        int iHashCode = (this.f3066d.hashCode() + wv8.m11682a((this.f3064b.hashCode() + (this.f3063a.hashCode() * 31)) * 31, 31, this.f3065c)) * 31;
        sw8 sw8Var = this.f3067e;
        return this.f3082t.hashCode() + ((this.f3081s.hashCode() + ((this.f3080r.hashCode() + ((this.f3079q.hashCode() + ((this.f3078p.hashCode() + ((this.f3077o.hashCode() + ((this.f3076n.hashCode() + ((this.f3075m.hashCode() + ((this.f3074l.hashCode() + ((this.f3073k.hashCode() + ((this.f3072j.hashCode() + ((this.f3071i.hashCode() + ((this.f3070h.hashCode() + wv8.m11684c((this.f3068f.hashCode() + ((iHashCode + (sw8Var == null ? 0 : sw8Var.hashCode())) * 31)) * 31, this.f3069g, 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "EnsembleText(year=" + this.f3063a + ", prompt=" + this.f3064b + ", words=" + this.f3065c + ", minutes=" + this.f3066d + ", estimate=" + this.f3067e + ", digits=" + this.f3068f + ", number=" + this.f3069g + ", albumCategory=" + this.f3070h + ", albumTitle=" + this.f3071i + ", albumFact=" + this.f3072j + ", categories=" + this.f3073k + ", titles=" + this.f3074l + ", artists=" + this.f3075m + ", facts=" + this.f3076n + ", brand=" + this.f3077o + ", fallback=" + this.f3078p + ", ranking=" + this.f3079q + ", rowTitles=" + this.f3080r + ", rowArtists=" + this.f3081s + ", ranks=" + this.f3082t + ")";
    }
}
