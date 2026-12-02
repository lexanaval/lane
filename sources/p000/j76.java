package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j76 {

    /* JADX INFO: renamed from: a */
    public final String f15858a;

    /* JADX INFO: renamed from: b */
    public final C0563p5 f15859b;

    /* JADX INFO: renamed from: c */
    public final String f15860c;

    /* JADX INFO: renamed from: d */
    public final s96 f15861d;

    /* JADX INFO: renamed from: e */
    public final String f15862e;

    /* JADX INFO: renamed from: f */
    public final Integer f15863f;

    public j76(String str, C0563p5 c0563p5, String str2, s96 s96Var, String str3, Integer num) {
        c0563p5.getClass();
        this.f15858a = str;
        this.f15859b = c0563p5;
        this.f15860c = str2;
        this.f15861d = s96Var;
        this.f15862e = str3;
        this.f15863f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j76)) {
            return false;
        }
        j76 j76Var = (j76) obj;
        return z14.m12812k(this.f15858a, j76Var.f15858a) && z14.m12812k(this.f15859b, j76Var.f15859b) && z14.m12812k(this.f15860c, j76Var.f15860c) && z14.m12812k(this.f15861d, j76Var.f15861d) && z14.m12812k(this.f15862e, j76Var.f15862e) && z14.m12812k(this.f15863f, j76Var.f15863f);
    }

    public final int hashCode() {
        String str = this.f15858a;
        int iHashCode = (this.f15859b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.f15860c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        s96 s96Var = this.f15861d;
        int iHashCode3 = (iHashCode2 + (s96Var == null ? 0 : s96Var.hashCode())) * 31;
        String str3 = this.f15862e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f15863f;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "QueueTrackContext(refId=" + this.f15858a + ", activityContext=" + this.f15859b + ", trackingToken=" + this.f15860c + ", queueSource=" + this.f15861d + ", batchCursor=" + this.f15862e + ", trackingPosition=" + this.f15863f + ")";
    }
}
