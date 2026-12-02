package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u27 {

    /* JADX INFO: renamed from: a */
    public final String f35020a;

    /* JADX INFO: renamed from: b */
    public final boolean f35021b;

    /* JADX INFO: renamed from: c */
    public final boolean f35022c;

    /* JADX INFO: renamed from: d */
    public final Boolean f35023d;

    public u27(String str, boolean z, boolean z2, Boolean bool) {
        this.f35020a = str;
        this.f35021b = z;
        this.f35022c = z2;
        this.f35023d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u27)) {
            return false;
        }
        u27 u27Var = (u27) obj;
        return z14.m12812k(this.f35020a, u27Var.f35020a) && this.f35021b == u27Var.f35021b && this.f35022c == u27Var.f35022c && z14.m12812k(this.f35023d, u27Var.f35023d);
    }

    public final int hashCode() {
        String str = this.f35020a;
        int iM11683b = wv8.m11683b(wv8.m11683b((str == null ? 0 : str.hashCode()) * 31, 31, this.f35021b), 31, this.f35022c);
        Boolean bool = this.f35023d;
        return iM11683b + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "PresenceSessionState(sessionId=" + this.f35020a + ", authorizationBlocked=" + this.f35021b + ", isPolling=" + this.f35022c + ", ownSessionOnline=" + this.f35023d + ")";
    }

    public /* synthetic */ u27() {
        this(null, false, false, null);
    }
}
