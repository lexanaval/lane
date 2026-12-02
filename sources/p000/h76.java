package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h76 {

    /* JADX INFO: renamed from: a */
    public final String f12328a;

    /* JADX INFO: renamed from: b */
    public final String f12329b;

    public h76(String str, String str2) {
        str.getClass();
        this.f12328a = str;
        this.f12329b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h76)) {
            return false;
        }
        h76 h76Var = (h76) obj;
        return z14.m12812k(this.f12328a, h76Var.f12328a) && z14.m12812k(this.f12329b, h76Var.f12329b);
    }

    public final int hashCode() {
        int iHashCode = this.f12328a.hashCode() * 31;
        String str = this.f12329b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tc5.m10170m("PreloadItem(trackId=", this.f12328a, ", refId=", this.f12329b, ")");
    }
}
