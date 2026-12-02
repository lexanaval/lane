package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s39 {

    /* JADX INFO: renamed from: a */
    public final String f31526a;

    /* JADX INFO: renamed from: b */
    public final String f31527b;

    public s39(String str, String str2) {
        str2.getClass();
        this.f31526a = str;
        this.f31527b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s39)) {
            return false;
        }
        s39 s39Var = (s39) obj;
        return this.f31526a.equals(s39Var.f31526a) && z14.m12812k(this.f31527b, s39Var.f31527b);
    }

    public final int hashCode() {
        return this.f31527b.hashCode() + (this.f31526a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("TrackDownloadKey(platform=", this.f31526a, ", songId=", this.f31527b, ")");
    }
}
