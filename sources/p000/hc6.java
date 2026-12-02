package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hc6 {

    /* JADX INFO: renamed from: a */
    public final ox5 f12534a;

    /* JADX INFO: renamed from: b */
    public final int f12535b;

    /* JADX INFO: renamed from: c */
    public final List f12536c;

    /* JADX INFO: renamed from: d */
    public final float f12537d;

    public hc6(ox5 ox5Var, int i, List list, float f) {
        ox5Var.getClass();
        list.getClass();
        this.f12534a = ox5Var;
        this.f12535b = i;
        this.f12536c = list;
        this.f12537d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hc6)) {
            return false;
        }
        hc6 hc6Var = (hc6) obj;
        return z14.m12812k(this.f12534a, hc6Var.f12534a) && this.f12535b == hc6Var.f12535b && z14.m12812k(this.f12536c, hc6Var.f12536c) && Float.compare(this.f12537d, hc6Var.f12537d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f12537d) + wv8.m11682a(tc5.m10160c(this.f12535b, this.f12534a.hashCode() * 31, 31), 31, this.f12536c);
    }

    public final String toString() {
        return "PlayerArtworkCarriedCard(identity=" + this.f12534a + ", queueIndex=" + this.f12535b + ", paints=" + this.f12536c + ", offset=" + this.f12537d + ")";
    }
}
