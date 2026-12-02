package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gm6 {

    /* JADX INFO: renamed from: a */
    public final lh6 f11485a;

    /* JADX INFO: renamed from: b */
    public final j39 f11486b;

    public gm6(lh6 lh6Var, j39 j39Var) {
        this.f11485a = lh6Var;
        this.f11486b = j39Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gm6)) {
            return false;
        }
        gm6 gm6Var = (gm6) obj;
        return z14.m12812k(this.f11485a, gm6Var.f11485a) && z14.m12812k(this.f11486b, gm6Var.f11486b);
    }

    public final int hashCode() {
        lh6 lh6Var = this.f11485a;
        int iHashCode = (lh6Var == null ? 0 : lh6Var.hashCode()) * 31;
        j39 j39Var = this.f11486b;
        return iHashCode + (j39Var != null ? j39Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlaylistPlaybackTrack(identity=" + this.f11485a + ", queuedTrack=" + this.f11486b + ")";
    }
}
