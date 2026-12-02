package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qf6 {

    /* JADX INFO: renamed from: a */
    public final int f28710a;

    /* JADX INFO: renamed from: b */
    public final qe6 f28711b;

    public qf6(int i, qe6 qe6Var) {
        this.f28710a = i;
        this.f28711b = qe6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qf6)) {
            return false;
        }
        qf6 qf6Var = (qf6) obj;
        return this.f28710a == qf6Var.f28710a && z14.m12812k(this.f28711b, qf6Var.f28711b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f28710a) * 31;
        qe6 qe6Var = this.f28711b;
        return iHashCode + (qe6Var == null ? 0 : qe6Var.hashCode());
    }

    public final String toString() {
        return "PlayerLyricsRow(lineIndex=" + this.f28710a + ", interlude=" + this.f28711b + ")";
    }
}
