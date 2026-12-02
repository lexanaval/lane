package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ao5 {

    /* JADX INFO: renamed from: a */
    public final String f1399a;

    /* JADX INFO: renamed from: b */
    public final long f1400b;

    public ao5(long j, String str) {
        this.f1399a = str;
        this.f1400b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ao5)) {
            return false;
        }
        ao5 ao5Var = (ao5) obj;
        return this.f1399a.equals(ao5Var.f1399a) && this.f1400b == ao5Var.f1400b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1400b) + (this.f1399a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f1400b, "Session(key=", this.f1399a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
