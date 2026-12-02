package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wg7 {

    /* JADX INFO: renamed from: a */
    public final String f38716a;

    /* JADX INFO: renamed from: b */
    public final long f38717b;

    /* JADX INFO: renamed from: c */
    public final kh7 f38718c;

    public wg7(String str, long j, kh7 kh7Var) {
        this.f38716a = str;
        this.f38717b = j;
        this.f38718c = kh7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wg7)) {
            return false;
        }
        wg7 wg7Var = (wg7) obj;
        return this.f38716a.equals(wg7Var.f38716a) && this.f38717b == wg7Var.f38717b && this.f38718c.equals(wg7Var.f38718c);
    }

    public final int hashCode() {
        return this.f38718c.hashCode() + tc5.m10161d(this.f38716a.hashCode() * 31, 31, this.f38717b);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f38717b, "Context(session=", this.f38716a, ", revision=");
        sbM10177t.append(", target=");
        sbM10177t.append(this.f38718c);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
