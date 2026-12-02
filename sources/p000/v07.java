package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v07 {

    /* JADX INFO: renamed from: a */
    public final String f36368a;

    /* JADX INFO: renamed from: b */
    public final Boolean f36369b;

    public v07(String str, Boolean bool) {
        this.f36368a = str;
        this.f36369b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v07)) {
            return false;
        }
        v07 v07Var = (v07) obj;
        return z14.m12812k(this.f36368a, v07Var.f36368a) && z14.m12812k(this.f36369b, v07Var.f36369b);
    }

    public final int hashCode() {
        String str = this.f36368a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.f36369b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "PresenceConnectionInfo(connectionQuality=" + this.f36368a + ", isVpn=" + this.f36369b + ")";
    }
}
