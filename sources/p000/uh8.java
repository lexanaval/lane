package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uh8 {

    /* JADX INFO: renamed from: a */
    public final String f35677a;

    /* JADX INFO: renamed from: b */
    public final long f35678b;

    public uh8(long j, String str) {
        this.f35677a = str;
        this.f35678b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh8)) {
            return false;
        }
        uh8 uh8Var = (uh8) obj;
        return this.f35677a.equals(uh8Var.f35677a) && this.f35678b == uh8Var.f35678b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f35678b) + (this.f35677a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f35678b, "Session(key=", this.f35677a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
