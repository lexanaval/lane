package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ug7 implements vg7 {

    /* JADX INFO: renamed from: a */
    public final nh7 f35651a;

    public ug7(nh7 nh7Var) {
        this.f35651a = nh7Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ug7) && this.f35651a == ((ug7) obj).f35651a;
        }
        return true;
    }

    public final int hashCode() {
        return this.f35651a.hashCode();
    }

    public final String toString() {
        return "Set(value=" + this.f35651a + ")";
    }
}
