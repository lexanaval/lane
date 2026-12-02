package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lh6 {

    /* JADX INFO: renamed from: a */
    public final String f19767a;

    /* JADX INFO: renamed from: b */
    public final String f19768b;

    public lh6(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f19767a = str;
        this.f19768b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6821a(j39 j39Var) {
        j39Var.getClass();
        return z14.m12812k(this.f19767a, j39Var.f15651a) && z14.m12812k(this.f19768b, j39Var.f15652b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lh6)) {
            return false;
        }
        lh6 lh6Var = (lh6) obj;
        return z14.m12812k(this.f19767a, lh6Var.f19767a) && z14.m12812k(this.f19768b, lh6Var.f19768b);
    }

    public final int hashCode() {
        return this.f19768b.hashCode() + (this.f19767a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("PlayingTrack(songId=", this.f19767a, ", platform=", this.f19768b, ")");
    }
}
