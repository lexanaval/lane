package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ko5 {

    /* JADX INFO: renamed from: a */
    public final String f18373a;

    /* JADX INFO: renamed from: b */
    public final boolean f18374b;

    public ko5(String str, boolean z) {
        this.f18373a = str;
        this.f18374b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ko5)) {
            return false;
        }
        ko5 ko5Var = (ko5) obj;
        return this.f18373a.equals(ko5Var.f18373a) && this.f18374b == ko5Var.f18374b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18374b) + (this.f18373a.hashCode() * 31);
    }

    public final String toString() {
        return "NowPlayingPill(coverUrl=" + this.f18373a + ", above=" + this.f18374b + ")";
    }
}
