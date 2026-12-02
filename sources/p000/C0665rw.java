package p000;

/* JADX INFO: renamed from: rw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0665rw {

    /* JADX INFO: renamed from: a */
    public final Boolean f31227a;

    /* JADX INFO: renamed from: b */
    public final String f31228b;

    /* JADX INFO: renamed from: c */
    public final boolean f31229c;

    public C0665rw(Boolean bool, String str, boolean z) {
        this.f31227a = bool;
        this.f31228b = str;
        this.f31229c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0665rw)) {
            return false;
        }
        C0665rw c0665rw = (C0665rw) obj;
        return z14.m12812k(this.f31227a, c0665rw.f31227a) && this.f31228b.equals(c0665rw.f31228b) && this.f31229c == c0665rw.f31229c;
    }

    public final int hashCode() {
        Boolean bool = this.f31227a;
        return Boolean.hashCode(this.f31229c) + wv8.m11684c((bool == null ? 0 : bool.hashCode()) * 31, this.f31228b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApiNetworkObservation(online=");
        sb.append(this.f31227a);
        sb.append(", pathKey=");
        sb.append(this.f31228b);
        sb.append(", isWifi=");
        return tc5.m10174q(sb, this.f31229c, ")");
    }
}
