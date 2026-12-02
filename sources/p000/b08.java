package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b08 {

    /* JADX INFO: renamed from: a */
    public final bp4 f1937a;

    /* JADX INFO: renamed from: b */
    public final int f1938b;

    public b08(bp4 bp4Var, int i) {
        bp4Var.getClass();
        this.f1937a = bp4Var;
        this.f1938b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b08)) {
            return false;
        }
        b08 b08Var = (b08) obj;
        return this.f1937a.equals(b08Var.f1937a) && this.f1938b == b08Var.f1938b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1938b) + (this.f1937a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchHistoryPlaybackQueue(tracks=" + this.f1937a + ", startIndex=" + this.f1938b + ")";
    }
}
