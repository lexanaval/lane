package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v77 {

    /* JADX INFO: renamed from: a */
    public final String f36731a;

    /* JADX INFO: renamed from: b */
    public final long f36732b;

    public v77(long j, String str) {
        this.f36731a = str;
        this.f36732b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v77)) {
            return false;
        }
        v77 v77Var = (v77) obj;
        return z14.m12812k(this.f36731a, v77Var.f36731a) && this.f36732b == v77Var.f36732b;
    }

    public final int hashCode() {
        String str = this.f36731a;
        return Long.hashCode(this.f36732b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f36732b, "Owner(key=", this.f36731a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
