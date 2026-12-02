package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zg7 {

    /* JADX INFO: renamed from: a */
    public final String f43369a;

    /* JADX INFO: renamed from: b */
    public final long f43370b;

    public zg7(long j, String str) {
        this.f43369a = str;
        this.f43370b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zg7)) {
            return false;
        }
        zg7 zg7Var = (zg7) obj;
        return this.f43369a.equals(zg7Var.f43369a) && this.f43370b == zg7Var.f43370b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f43370b) + (this.f43369a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f43370b, "Session(key=", this.f43369a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
