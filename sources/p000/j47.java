package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j47 {

    /* JADX INFO: renamed from: a */
    public final String f15698a;

    /* JADX INFO: renamed from: b */
    public final long f15699b;

    public j47(long j, String str) {
        this.f15698a = str;
        this.f15699b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j47)) {
            return false;
        }
        j47 j47Var = (j47) obj;
        return this.f15698a.equals(j47Var.f15698a) && this.f15699b == j47Var.f15699b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f15699b) + (this.f15698a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f15699b, "Session(key=", this.f15698a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
