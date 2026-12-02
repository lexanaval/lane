package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rp0 {

    /* JADX INFO: renamed from: a */
    public final dl8 f30907a;

    /* JADX INFO: renamed from: b */
    public final List f30908b;

    /* JADX INFO: renamed from: c */
    public final List f30909c;

    /* JADX INFO: renamed from: d */
    public final fu0 f30910d;

    /* JADX INFO: renamed from: e */
    public final List f30911e;

    public rp0(dl8 dl8Var, List list, List list2, fu0 fu0Var, List list3, int i) {
        int i2 = i & 4;
        wn2 wn2Var = wn2.f38991i;
        list2 = i2 != 0 ? wn2Var : list2;
        fu0Var = (i & 8) != 0 ? null : fu0Var;
        list3 = (i & 16) != 0 ? wn2Var : list3;
        dl8Var.getClass();
        this.f30907a = dl8Var;
        this.f30908b = list;
        this.f30909c = list2;
        this.f30910d = fu0Var;
        this.f30911e = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rp0)) {
            return false;
        }
        rp0 rp0Var = (rp0) obj;
        return z14.m12812k(this.f30907a, rp0Var.f30907a) && this.f30908b.equals(rp0Var.f30908b) && this.f30909c.equals(rp0Var.f30909c) && this.f30910d == rp0Var.f30910d && this.f30911e.equals(rp0Var.f30911e);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(wv8.m11682a(this.f30907a.f6458a.hashCode() * 31, 31, this.f30908b), 31, this.f30909c);
        fu0 fu0Var = this.f30910d;
        return this.f30911e.hashCode() + ((iM11682a + (fu0Var == null ? 0 : fu0Var.hashCode())) * 31);
    }

    public final String toString() {
        return "BadgeGuideSection(title=" + this.f30907a + ", paragraphs=" + this.f30908b + ", bullets=" + this.f30909c + ", signal=" + this.f30910d + ", trailingParagraphs=" + this.f30911e + ")";
    }
}
