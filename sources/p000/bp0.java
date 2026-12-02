package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bp0 {

    /* JADX INFO: renamed from: a */
    public final dl8 f3058a;

    /* JADX INFO: renamed from: b */
    public final dl8 f3059b;

    /* JADX INFO: renamed from: c */
    public final List f3060c;

    /* JADX INFO: renamed from: d */
    public final List f3061d;

    /* JADX INFO: renamed from: e */
    public final sp0 f3062e;

    public bp0(dl8 dl8Var, dl8 dl8Var2, List list, List list2, sp0 sp0Var) {
        dl8Var.getClass();
        dl8Var2.getClass();
        this.f3058a = dl8Var;
        this.f3059b = dl8Var2;
        this.f3060c = list;
        this.f3061d = list2;
        this.f3062e = sp0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp0)) {
            return false;
        }
        bp0 bp0Var = (bp0) obj;
        return z14.m12812k(this.f3058a, bp0Var.f3058a) && z14.m12812k(this.f3059b, bp0Var.f3059b) && this.f3060c.equals(bp0Var.f3060c) && this.f3061d.equals(bp0Var.f3061d) && this.f3062e == bp0Var.f3062e;
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(wv8.m11682a(wv8.m11684c(this.f3058a.f6458a.hashCode() * 31, this.f3059b.f6458a, 31), 31, this.f3060c), 31, this.f3061d);
        sp0 sp0Var = this.f3062e;
        return iM11682a + (sp0Var == null ? 0 : sp0Var.hashCode());
    }

    public final String toString() {
        return "BadgeGuideArticle(title=" + this.f3058a + ", shortTitle=" + this.f3059b + ", intro=" + this.f3060c + ", sections=" + this.f3061d + ", nextTopic=" + this.f3062e + ")";
    }
}
