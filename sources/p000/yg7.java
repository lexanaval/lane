package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yg7 {

    /* JADX INFO: renamed from: a */
    public final nh7 f41862a;

    public yg7(nh7 nh7Var) {
        this.f41862a = nh7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yg7) && this.f41862a == ((yg7) obj).f41862a;
    }

    public final int hashCode() {
        nh7 nh7Var = this.f41862a;
        if (nh7Var == null) {
            return 0;
        }
        return nh7Var.hashCode();
    }

    public final String toString() {
        return "KnownFeedback(value=" + this.f41862a + ")";
    }
}
