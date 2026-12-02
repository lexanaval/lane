package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h96 {

    /* JADX INFO: renamed from: a */
    public final List f12404a;

    /* JADX INFO: renamed from: b */
    public final g96 f12405b;

    public h96(List list, g96 g96Var) {
        this.f12404a = list;
        this.f12405b = g96Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h96)) {
            return false;
        }
        h96 h96Var = (h96) obj;
        return this.f12404a.equals(h96Var.f12404a) && z14.m12812k(this.f12405b, h96Var.f12405b);
    }

    public final int hashCode() {
        int iHashCode = this.f12404a.hashCode() * 31;
        g96 g96Var = this.f12405b;
        return iHashCode + (g96Var == null ? 0 : g96Var.hashCode());
    }

    public final String toString() {
        return "PlaybackQueuePage(tracks=" + this.f12404a + ", next=" + this.f12405b + ")";
    }
}
