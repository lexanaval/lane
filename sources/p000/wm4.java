package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wm4 {

    /* JADX INFO: renamed from: a */
    public final String f38962a;

    /* JADX INFO: renamed from: b */
    public final long f38963b;

    public wm4(long j, String str) {
        this.f38962a = str;
        this.f38963b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wm4)) {
            return false;
        }
        wm4 wm4Var = (wm4) obj;
        return z14.m12812k(this.f38962a, wm4Var.f38962a) && this.f38963b == wm4Var.f38963b;
    }

    public final int hashCode() {
        String str = this.f38962a;
        return Long.hashCode(this.f38963b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f38963b, "LibrarySession(key=", this.f38962a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
