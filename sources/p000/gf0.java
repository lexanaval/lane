package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gf0 extends vf1 {

    /* JADX INFO: renamed from: a */
    public final nf0 f10992a;

    public gf0(nf0 nf0Var) {
        uf1 uf1Var = uf1.f35592i;
        this.f10992a = nf0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vf1)) {
            return false;
        }
        if (!this.f10992a.equals(((gf0) ((vf1) obj)).f10992a)) {
            return false;
        }
        Object obj2 = uf1.f35592i;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.f10992a.hashCode() ^ 1000003) * 1000003) ^ uf1.f35592i.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f10992a + ", productIdOrigin=" + uf1.f35592i + "}";
    }
}
