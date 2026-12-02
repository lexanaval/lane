package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kb8 {

    /* JADX INFO: renamed from: a */
    public final C0585pr f17572a;

    /* JADX INFO: renamed from: b */
    public long f17573b;

    public kb8(C0585pr c0585pr, long j) {
        this.f17572a = c0585pr;
        this.f17573b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kb8) {
            kb8 kb8Var = (kb8) obj;
            if (this.f17572a == kb8Var.f17572a && x04.m11749a(this.f17573b, kb8Var.f17573b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f17573b) + (this.f17572a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimData(anim=" + this.f17572a + ", startSize=" + x04.m11750b(this.f17573b) + ")";
    }
}
