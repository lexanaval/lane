package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j52 implements k52 {

    /* JADX INFO: renamed from: a */
    public final String f15715a;

    public j52(String str) {
        this.f15715a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof j52) && this.f15715a.equals(((j52) obj).f15715a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f15715a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Single(sessionId=", this.f15715a, ")");
    }
}
