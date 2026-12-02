package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oy0 {

    /* JADX INFO: renamed from: a */
    public C0765ul f26477a = null;

    /* JADX INFO: renamed from: b */
    public C0725ti f26478b = null;

    /* JADX INFO: renamed from: c */
    public a71 f26479c = null;

    /* JADX INFO: renamed from: d */
    public C0951zm f26480d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oy0)) {
            return false;
        }
        oy0 oy0Var = (oy0) obj;
        return z14.m12812k(this.f26477a, oy0Var.f26477a) && z14.m12812k(this.f26478b, oy0Var.f26478b) && z14.m12812k(this.f26479c, oy0Var.f26479c) && z14.m12812k(this.f26480d, oy0Var.f26480d);
    }

    public final int hashCode() {
        C0765ul c0765ul = this.f26477a;
        int iHashCode = (c0765ul == null ? 0 : c0765ul.hashCode()) * 31;
        C0725ti c0725ti = this.f26478b;
        int iHashCode2 = (iHashCode + (c0725ti == null ? 0 : c0725ti.hashCode())) * 31;
        a71 a71Var = this.f26479c;
        int iHashCode3 = (iHashCode2 + (a71Var == null ? 0 : a71Var.hashCode())) * 31;
        C0951zm c0951zm = this.f26480d;
        return iHashCode3 + (c0951zm != null ? c0951zm.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f26477a + ", canvas=" + this.f26478b + ", canvasDrawScope=" + this.f26479c + ", borderPath=" + this.f26480d + ")";
    }
}
