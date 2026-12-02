package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xt7 {

    /* JADX INFO: renamed from: a */
    public final String f40879a;

    /* JADX INFO: renamed from: b */
    public final long f40880b;

    /* JADX INFO: renamed from: c */
    public final long f40881c;

    /* JADX INFO: renamed from: d */
    public final long f40882d;

    public xt7(String str, long j, long j2, long j3) {
        str.getClass();
        this.f40879a = str;
        this.f40880b = j;
        this.f40881c = j2;
        this.f40882d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xt7)) {
            return false;
        }
        xt7 xt7Var = (xt7) obj;
        return z14.m12812k(this.f40879a, xt7Var.f40879a) && this.f40880b == xt7Var.f40880b && this.f40881c == xt7Var.f40881c && this.f40882d == xt7Var.f40882d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f40882d) + tc5.m10161d(tc5.m10161d(this.f40879a.hashCode() * 31, 31, this.f40880b), 31, this.f40881c);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f40880b, "RoutedRequest(origin=", this.f40879a, ", generation=");
        tc5.m10182y(sbM10177t, ", validationRevision=", this.f40881c, ", authorizationRevision=");
        return ml1.m7223k(this.f40882d, ")", sbM10177t);
    }
}
