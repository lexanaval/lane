package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tj3 {

    /* JADX INFO: renamed from: d */
    public static final tj3 f34045d = new tj3(wn2.f38991i, zl5.m13005E(new bc1(jo7.m5801h(4289967027L)), new bc1(jo7.m5801h(4290624957L))), new oa1((byte) 11));

    /* JADX INFO: renamed from: a */
    public final List f34046a;

    /* JADX INFO: renamed from: b */
    public final List f34047b;

    /* JADX INFO: renamed from: c */
    public final oa1 f34048c;

    public tj3(List list, List list2, oa1 oa1Var) {
        this.f34046a = list;
        this.f34047b = list2;
        this.f34048c = oa1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tj3) {
            tj3 tj3Var = (tj3) obj;
            return this.f34046a.equals(tj3Var.f34046a) && this.f34047b.equals(tj3Var.f34047b) && this.f34048c == tj3Var.f34048c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f34048c.hashCode() + wv8.m11682a(this.f34046a.hashCode() * 31, 31, this.f34047b);
    }

    public final String toString() {
        return "HomeWavePalette(artworks=" + this.f34046a + ", accentColors=" + this.f34047b + ", extractor=" + this.f34048c + ")";
    }
}
