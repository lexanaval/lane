package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class og2 {

    /* JADX INFO: renamed from: a */
    public final pg2 f25339a;

    /* JADX INFO: renamed from: b */
    public final pg2 f25340b;

    /* JADX INFO: renamed from: c */
    public final boolean f25341c;

    /* JADX INFO: renamed from: d */
    public final boolean f25342d;

    public og2(pg2 pg2Var, pg2 pg2Var2, boolean z, boolean z2) {
        this.f25339a = pg2Var;
        this.f25340b = pg2Var2;
        this.f25341c = z;
        this.f25342d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof og2)) {
            return false;
        }
        og2 og2Var = (og2) obj;
        return z14.m12812k(this.f25339a, og2Var.f25339a) && z14.m12812k(this.f25340b, og2Var.f25340b) && this.f25341c == og2Var.f25341c && this.f25342d == og2Var.f25342d;
    }

    public final int hashCode() {
        pg2 pg2Var = this.f25339a;
        int iHashCode = (pg2Var == null ? 0 : pg2Var.hashCode()) * 31;
        pg2 pg2Var2 = this.f25340b;
        return Boolean.hashCode(this.f25342d) + wv8.m11683b((iHashCode + (pg2Var2 != null ? pg2Var2.hashCode() : 0)) * 31, 31, this.f25341c);
    }

    public final String toString() {
        return "Progress(latest=" + this.f25339a + ", blocker=" + this.f25340b + ", awaitingAudio=" + this.f25341c + ", awaitingArtwork=" + this.f25342d + ")";
    }
}
