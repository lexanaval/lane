package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vt7 {

    /* JADX INFO: renamed from: a */
    public final wt7 f37560a;

    /* JADX INFO: renamed from: b */
    public final ck1 f37561b;

    /* JADX INFO: renamed from: c */
    public final Throwable f37562c;

    public vt7(wt7 wt7Var, ck1 ck1Var, Throwable th) {
        this.f37560a = wt7Var;
        this.f37561b = ck1Var;
        this.f37562c = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vt7)) {
            return false;
        }
        vt7 vt7Var = (vt7) obj;
        return z14.m12812k(this.f37560a, vt7Var.f37560a) && z14.m12812k(this.f37561b, vt7Var.f37561b) && z14.m12812k(this.f37562c, vt7Var.f37562c);
    }

    public final int hashCode() {
        int iHashCode = this.f37560a.hashCode() * 31;
        ck1 ck1Var = this.f37561b;
        int iHashCode2 = (iHashCode + (ck1Var == null ? 0 : ck1Var.hashCode())) * 31;
        Throwable th = this.f37562c;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "ConnectResult(plan=" + this.f37560a + ", nextPlan=" + this.f37561b + ", throwable=" + this.f37562c + ')';
    }

    public /* synthetic */ vt7(wt7 wt7Var, Throwable th, int i) {
        this(wt7Var, (ck1) null, (i & 4) != 0 ? null : th);
    }
}
