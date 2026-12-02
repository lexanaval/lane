package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bz6 {

    /* JADX INFO: renamed from: a */
    public final cz6 f3472a;

    /* JADX INFO: renamed from: b */
    public final String f3473b;

    public bz6(cz6 cz6Var, String str) {
        this.f3472a = cz6Var;
        this.f3473b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bz6)) {
            return false;
        }
        bz6 bz6Var = (bz6) obj;
        return this.f3472a.equals(bz6Var.f3472a) && this.f3473b.equals(bz6Var.f3473b);
    }

    public final int hashCode() {
        return this.f3473b.hashCode() + (this.f3472a.hashCode() * 31);
    }

    public final String toString() {
        return "GiftAttempt(payload=" + this.f3472a + ", requestId=" + this.f3473b + ")";
    }
}
