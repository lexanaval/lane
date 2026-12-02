package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v29 {

    /* JADX INFO: renamed from: a */
    public final String f36466a;

    /* JADX INFO: renamed from: b */
    public final long f36467b;

    public v29(long j, String str) {
        this.f36466a = str;
        this.f36467b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v29)) {
            return false;
        }
        v29 v29Var = (v29) obj;
        return z14.m12812k(this.f36466a, v29Var.f36466a) && this.f36467b == v29Var.f36467b;
    }

    public final int hashCode() {
        String str = this.f36466a;
        return Long.hashCode(this.f36467b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f36467b, "Owner(key=", this.f36466a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
