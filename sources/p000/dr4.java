package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dr4 {

    /* JADX INFO: renamed from: a */
    public final String f6562a;

    /* JADX INFO: renamed from: b */
    public final long f6563b;

    public dr4(long j, String str) {
        this.f6562a = str;
        this.f6563b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dr4)) {
            return false;
        }
        dr4 dr4Var = (dr4) obj;
        return this.f6562a.equals(dr4Var.f6562a) && this.f6563b == dr4Var.f6563b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6563b) + (this.f6562a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f6563b, "Session(key=", this.f6562a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
