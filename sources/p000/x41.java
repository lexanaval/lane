package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x41 {

    /* JADX INFO: renamed from: a */
    public final dl5 f39704a;

    public x41(dl5 dl5Var) {
        this.f39704a = dl5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x41) && z14.m12812k(this.f39704a, ((x41) obj).f39704a);
    }

    public final int hashCode() {
        dl5 dl5Var = this.f39704a;
        if (dl5Var != null) {
            return dl5Var.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "ReadResult(request=null, response=" + this.f39704a + ")";
    }
}
