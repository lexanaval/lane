package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zk6 {

    /* JADX INFO: renamed from: a */
    public final String f43510a;

    /* JADX INFO: renamed from: b */
    public final long f43511b;

    public zk6(long j, String str) {
        this.f43510a = str;
        this.f43511b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zk6)) {
            return false;
        }
        zk6 zk6Var = (zk6) obj;
        return this.f43510a.equals(zk6Var.f43510a) && this.f43511b == zk6Var.f43511b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f43511b) + (this.f43510a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f43511b, "Session(key=", this.f43510a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
