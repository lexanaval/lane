package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y41 {

    /* JADX INFO: renamed from: b */
    public static final y41 f41272b = new y41();

    /* JADX INFO: renamed from: a */
    public final dl5 f41273a;

    public y41() {
        this.f41273a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y41) {
            return z14.m12812k(this.f41273a, ((y41) obj).f41273a);
        }
        return false;
    }

    public final int hashCode() {
        dl5 dl5Var = this.f41273a;
        if (dl5Var != null) {
            return dl5Var.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "WriteResult(response=" + this.f41273a + ")";
    }

    public y41(dl5 dl5Var) {
        this.f41273a = dl5Var;
    }
}
