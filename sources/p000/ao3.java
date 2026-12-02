package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ao3 {

    /* JADX INFO: renamed from: d */
    public static final ao3 f1388d = new ao3(3, "HTTP", 0);

    /* JADX INFO: renamed from: e */
    public static final ao3 f1389e = new ao3(2, "HTTP", 0);

    /* JADX INFO: renamed from: f */
    public static final ao3 f1390f = new ao3(1, "HTTP", 1);

    /* JADX INFO: renamed from: g */
    public static final ao3 f1391g = new ao3(1, "HTTP", 0);

    /* JADX INFO: renamed from: h */
    public static final ao3 f1392h = new ao3(3, "SPDY", 0);

    /* JADX INFO: renamed from: i */
    public static final ao3 f1393i = new ao3(1, "QUIC", 0);

    /* JADX INFO: renamed from: a */
    public final String f1394a;

    /* JADX INFO: renamed from: b */
    public final byte f1395b;

    /* JADX INFO: renamed from: c */
    public final boolean f1396c;

    /* JADX WARN: Multi-variable type inference failed */
    public ao3(int i, String str, int i2) {
        this.f1394a = str;
        this.f1395b = i;
        this.f1396c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ao3)) {
            return false;
        }
        ao3 ao3Var = (ao3) obj;
        return this.f1394a.equals(ao3Var.f1394a) && this.f1395b == ao3Var.f1395b && this.f1396c == ao3Var.f1396c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1396c ? 1 : 0) + tc5.m10160c(this.f1395b, this.f1394a.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.f1394a + '/' + ((int) this.f1395b) + '.' + (this.f1396c ? 1 : 0);
    }
}
