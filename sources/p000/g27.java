package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g27 implements i27 {

    /* JADX INFO: renamed from: a */
    public final sa6 f10396a;

    static {
        int i = sa6.f32006v;
    }

    public g27(sa6 sa6Var) {
        sa6Var.getClass();
        this.f10396a = sa6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g27) && z14.m12812k(this.f10396a, ((g27) obj).f10396a);
    }

    public final int hashCode() {
        return this.f10396a.hashCode();
    }

    public final String toString() {
        return "Seek(value=" + this.f10396a + ")";
    }
}
