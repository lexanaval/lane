package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zk4 {

    /* JADX INFO: renamed from: a */
    public final String f43501a;

    /* JADX INFO: renamed from: b */
    public final long f43502b;

    public zk4(long j, String str) {
        this.f43501a = str;
        this.f43502b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zk4)) {
            return false;
        }
        zk4 zk4Var = (zk4) obj;
        return z14.m12812k(this.f43501a, zk4Var.f43501a) && this.f43502b == zk4Var.f43502b;
    }

    public final int hashCode() {
        String str = this.f43501a;
        return Long.hashCode(this.f43502b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f43502b, "Session(key=", this.f43501a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
