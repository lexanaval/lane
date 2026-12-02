package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rl4 {

    /* JADX INFO: renamed from: a */
    public final String f30699a;

    /* JADX INFO: renamed from: b */
    public final long f30700b;

    public rl4(long j, String str) {
        str.getClass();
        this.f30699a = str;
        this.f30700b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rl4)) {
            return false;
        }
        rl4 rl4Var = (rl4) obj;
        return z14.m12812k(this.f30699a, rl4Var.f30699a) && this.f30700b == rl4Var.f30700b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f30700b) + (this.f30699a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f30700b, "LibraryOverviewEntity(owner=", this.f30699a, ", likedTracksCount=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
