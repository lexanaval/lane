package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class fh2 {
    public static final eh2 Companion = new eh2();

    /* JADX INFO: renamed from: a */
    public final sh2 f9421a;

    /* JADX INFO: renamed from: b */
    public final ak2 f9422b;

    /* JADX INFO: renamed from: c */
    public final ih2 f9423c;

    public /* synthetic */ fh2(int i, sh2 sh2Var, ak2 ak2Var, ih2 ih2Var) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, dh2.f6156a.mo24e());
            throw null;
        }
        this.f9421a = sh2Var;
        this.f9422b = ak2Var;
        if ((i & 4) == 0) {
            this.f9423c = null;
        } else {
            this.f9423c = ih2Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fh2)) {
            return false;
        }
        fh2 fh2Var = (fh2) obj;
        return z14.m12812k(this.f9421a, fh2Var.f9421a) && z14.m12812k(this.f9422b, fh2Var.f9422b) && z14.m12812k(this.f9423c, fh2Var.f9423c);
    }

    public final int hashCode() {
        int iHashCode = (this.f9422b.hashCode() + (this.f9421a.hashCode() * 31)) * 31;
        ih2 ih2Var = this.f9423c;
        return iHashCode + (ih2Var == null ? 0 : ih2Var.hashCode());
    }

    public final String toString() {
        return "EchoReport(snapshot=" + this.f9421a + ", summary=" + this.f9422b + ", soundtrackCandidates=" + this.f9423c + ")";
    }

    public fh2(sh2 sh2Var, ak2 ak2Var, ih2 ih2Var) {
        ak2Var.getClass();
        this.f9421a = sh2Var;
        this.f9422b = ak2Var;
        this.f9423c = ih2Var;
    }
}
