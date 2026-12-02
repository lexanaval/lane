package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f72 implements i72 {

    /* JADX INFO: renamed from: a */
    public final ff1 f8928a;

    public f72(ff1 ff1Var) {
        this.f8928a = ff1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f72) && this.f8928a == ((f72) obj).f8928a;
    }

    public final int hashCode() {
        return this.f8928a.hashCode();
    }

    public final String toString() {
        return "Barrier(completed=" + this.f8928a + ")";
    }
}
