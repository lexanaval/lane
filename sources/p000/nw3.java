package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nw3 {

    /* JADX INFO: renamed from: a */
    public final String f24481a;

    /* JADX INFO: renamed from: b */
    public final long f24482b;

    public nw3(long j, String str) {
        this.f24481a = str;
        this.f24482b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nw3)) {
            return false;
        }
        nw3 nw3Var = (nw3) obj;
        return z14.m12812k(this.f24481a, nw3Var.f24481a) && this.f24482b == nw3Var.f24482b;
    }

    public final int hashCode() {
        String str = this.f24481a;
        return Long.hashCode(this.f24482b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f24482b, "Session(key=", this.f24481a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
