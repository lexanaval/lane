package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ic6 {

    /* JADX INFO: renamed from: a */
    public final jc6 f14290a;

    /* JADX INFO: renamed from: b */
    public final List f14291b;

    /* JADX INFO: renamed from: c */
    public final List f14292c;

    public ic6(jc6 jc6Var, List list, List list2) {
        this.f14290a = jc6Var;
        this.f14291b = list;
        this.f14292c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ic6)) {
            return false;
        }
        ic6 ic6Var = (ic6) obj;
        return this.f14290a.equals(ic6Var.f14290a) && this.f14291b.equals(ic6Var.f14291b) && this.f14292c.equals(ic6Var.f14292c);
    }

    public final int hashCode() {
        return this.f14292c.hashCode() + wv8.m11682a(this.f14290a.hashCode() * 31, 31, this.f14291b);
    }

    public final String toString() {
        return "PlayerArtworkHeldCenter(track=" + this.f14290a + ", excludedPainters=" + this.f14291b + ", paints=" + this.f14292c + ")";
    }
}
