package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fj3 {

    /* JADX INFO: renamed from: a */
    public final j39 f9504a;

    /* JADX INFO: renamed from: b */
    public final C0563p5 f9505b;

    /* JADX INFO: renamed from: c */
    public final String f9506c;

    static {
        C0526o5 c0526o5 = C0563p5.Companion;
        i39 i39Var = j39.Companion;
    }

    public fj3(j39 j39Var, C0563p5 c0563p5, String str) {
        j39Var.getClass();
        this.f9504a = j39Var;
        this.f9505b = c0563p5;
        this.f9506c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fj3)) {
            return false;
        }
        fj3 fj3Var = (fj3) obj;
        return z14.m12812k(this.f9504a, fj3Var.f9504a) && this.f9505b.equals(fj3Var.f9505b) && z14.m12812k(this.f9506c, fj3Var.f9506c);
    }

    public final int hashCode() {
        int iHashCode = (this.f9505b.hashCode() + (this.f9504a.hashCode() * 31)) * 31;
        String str = this.f9506c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeTrackPlayback(track=");
        sb.append(this.f9504a);
        sb.append(", context=");
        sb.append(this.f9505b);
        sb.append(", trackingToken=");
        return ov6.m8187o(sb, this.f9506c, ")");
    }
}
