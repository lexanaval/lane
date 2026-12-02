package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class lh2 {
    public static final kh2 Companion = new kh2();

    /* JADX INFO: renamed from: a */
    public final String f19757a;

    /* JADX INFO: renamed from: b */
    public final fh2 f19758b;

    public /* synthetic */ lh2(int i, String str, fh2 fh2Var) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, jh2.f16234a.mo24e());
            throw null;
        }
        this.f19757a = str;
        if ((i & 2) == 0) {
            this.f19758b = null;
        } else {
            this.f19758b = fh2Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lh2)) {
            return false;
        }
        lh2 lh2Var = (lh2) obj;
        return z14.m12812k(this.f19757a, lh2Var.f19757a) && z14.m12812k(this.f19758b, lh2Var.f19758b);
    }

    public final int hashCode() {
        int iHashCode = this.f19757a.hashCode() * 31;
        fh2 fh2Var = this.f19758b;
        return iHashCode + (fh2Var == null ? 0 : fh2Var.hashCode());
    }

    public final String toString() {
        return "EchoResponse(status=" + this.f19757a + ", report=" + this.f19758b + ")";
    }
}
