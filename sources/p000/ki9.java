package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ki9 extends ii9 {

    /* JADX INFO: renamed from: i */
    public final String f17938i;

    /* JADX INFO: renamed from: j */
    public final List f17939j;

    /* JADX INFO: renamed from: k */
    public final boolean f17940k;

    /* JADX INFO: renamed from: l */
    public final o01 f17941l;

    /* JADX INFO: renamed from: m */
    public final float f17942m;

    /* JADX INFO: renamed from: n */
    public final o01 f17943n;

    /* JADX INFO: renamed from: o */
    public final float f17944o;

    /* JADX INFO: renamed from: p */
    public final float f17945p;

    /* JADX INFO: renamed from: q */
    public final byte f17946q;

    /* JADX INFO: renamed from: r */
    public final byte f17947r;

    /* JADX INFO: renamed from: s */
    public final float f17948s;

    /* JADX INFO: renamed from: t */
    public final float f17949t;

    /* JADX INFO: renamed from: u */
    public final float f17950u;

    /* JADX INFO: renamed from: v */
    public final float f17951v;

    /* JADX WARN: Multi-variable type inference failed */
    public ki9(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, int i2, int i3, o01 o01Var, o01 o01Var2, String str, List list) {
        this.f17938i = str;
        this.f17939j = list;
        this.f17940k = i;
        this.f17941l = o01Var;
        this.f17942m = f;
        this.f17943n = o01Var2;
        this.f17944o = f2;
        this.f17945p = f3;
        this.f17946q = i2;
        this.f17947r = i3;
        this.f17948s = f4;
        this.f17949t = f5;
        this.f17950u = f6;
        this.f17951v = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ki9.class != obj.getClass()) {
            return false;
        }
        ki9 ki9Var = (ki9) obj;
        return this.f17938i.equals(ki9Var.f17938i) && z14.m12812k(this.f17941l, ki9Var.f17941l) && this.f17942m == ki9Var.f17942m && z14.m12812k(this.f17943n, ki9Var.f17943n) && this.f17944o == ki9Var.f17944o && this.f17945p == ki9Var.f17945p && this.f17946q == ki9Var.f17946q && this.f17947r == ki9Var.f17947r && this.f17948s == ki9Var.f17948s && this.f17949t == ki9Var.f17949t && this.f17950u == ki9Var.f17950u && this.f17951v == ki9Var.f17951v && this.f17940k == ki9Var.f17940k && z14.m12812k(this.f17939j, ki9Var.f17939j);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(this.f17938i.hashCode() * 31, 31, this.f17939j);
        o01 o01Var = this.f17941l;
        int iM7213a = ml1.m7213a(this.f17942m, (iM11682a + (o01Var != null ? o01Var.hashCode() : 0)) * 31, 31);
        o01 o01Var2 = this.f17943n;
        return Integer.hashCode(this.f17940k ? 1 : 0) + ml1.m7213a(this.f17951v, ml1.m7213a(this.f17950u, ml1.m7213a(this.f17949t, ml1.m7213a(this.f17948s, tc5.m10160c(this.f17947r, tc5.m10160c(this.f17946q, ml1.m7213a(this.f17945p, ml1.m7213a(this.f17944o, (iM7213a + (o01Var2 != null ? o01Var2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
