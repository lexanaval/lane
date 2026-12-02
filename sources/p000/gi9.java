package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gi9 extends ii9 implements Iterable, s64 {

    /* JADX INFO: renamed from: i */
    public final String f11188i;

    /* JADX INFO: renamed from: j */
    public final float f11189j;

    /* JADX INFO: renamed from: k */
    public final float f11190k;

    /* JADX INFO: renamed from: l */
    public final float f11191l;

    /* JADX INFO: renamed from: m */
    public final float f11192m;

    /* JADX INFO: renamed from: n */
    public final float f11193n;

    /* JADX INFO: renamed from: o */
    public final float f11194o;

    /* JADX INFO: renamed from: p */
    public final float f11195p;

    /* JADX INFO: renamed from: q */
    public final List f11196q;

    /* JADX INFO: renamed from: r */
    public final ArrayList f11197r;

    public gi9(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, ArrayList arrayList) {
        this.f11188i = str;
        this.f11189j = f;
        this.f11190k = f2;
        this.f11191l = f3;
        this.f11192m = f4;
        this.f11193n = f5;
        this.f11194o = f6;
        this.f11195p = f7;
        this.f11196q = list;
        this.f11197r = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof gi9)) {
            return false;
        }
        gi9 gi9Var = (gi9) obj;
        return z14.m12812k(this.f11188i, gi9Var.f11188i) && this.f11189j == gi9Var.f11189j && this.f11190k == gi9Var.f11190k && this.f11191l == gi9Var.f11191l && this.f11192m == gi9Var.f11192m && this.f11193n == gi9Var.f11193n && this.f11194o == gi9Var.f11194o && this.f11195p == gi9Var.f11195p && z14.m12812k(this.f11196q, gi9Var.f11196q) && this.f11197r.equals(gi9Var.f11197r);
    }

    public final int hashCode() {
        return this.f11197r.hashCode() + wv8.m11682a(ml1.m7213a(this.f11195p, ml1.m7213a(this.f11194o, ml1.m7213a(this.f11193n, ml1.m7213a(this.f11192m, ml1.m7213a(this.f11191l, ml1.m7213a(this.f11190k, ml1.m7213a(this.f11189j, this.f11188i.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.f11196q);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new t16(this);
    }
}
