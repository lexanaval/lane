package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t52 {

    /* JADX INFO: renamed from: a */
    public final String f33389a;

    /* JADX INFO: renamed from: b */
    public final long f33390b;

    public t52(long j, String str) {
        this.f33389a = str;
        this.f33390b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t52)) {
            return false;
        }
        t52 t52Var = (t52) obj;
        return z14.m12812k(this.f33389a, t52Var.f33389a) && this.f33390b == t52Var.f33390b;
    }

    public final int hashCode() {
        String str = this.f33389a;
        return Long.hashCode(this.f33390b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f33390b, "Session(key=", this.f33389a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
