package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bh6 {

    /* JADX INFO: renamed from: a */
    public final String f2669a;

    /* JADX INFO: renamed from: b */
    public final String f2670b;

    public bh6(String str, String str2) {
        str.getClass();
        this.f2669a = str;
        this.f2670b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bh6)) {
            return false;
        }
        bh6 bh6Var = (bh6) obj;
        return z14.m12812k(this.f2669a, bh6Var.f2669a) && z14.m12812k(this.f2670b, bh6Var.f2670b);
    }

    public final int hashCode() {
        int iHashCode = this.f2669a.hashCode() * 31;
        String str = this.f2670b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tc5.m10170m("PlayerQueueSourceInfo(title=", this.f2669a, ", artworkUrl=", this.f2670b, ")");
    }
}
