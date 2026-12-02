package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pz1 {

    /* JADX INFO: renamed from: a */
    public final C0765ul f28144a;

    /* JADX INFO: renamed from: b */
    public final b70 f28145b;

    static {
        a70 a70Var = b70.Companion;
    }

    public pz1(C0765ul c0765ul, b70 b70Var) {
        this.f28144a = c0765ul;
        this.f28145b = b70Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz1)) {
            return false;
        }
        pz1 pz1Var = (pz1) obj;
        return this.f28144a == pz1Var.f28144a && this.f28145b == pz1Var.f28145b;
    }

    public final int hashCode() {
        return this.f28145b.hashCode() + (this.f28144a.hashCode() * 31);
    }

    public final String toString() {
        return "DecodedEchoArtwork(image=" + this.f28144a + ", palette=" + this.f28145b + ")";
    }
}
