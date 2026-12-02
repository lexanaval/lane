package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t48 {

    /* JADX INFO: renamed from: a */
    public final String f33358a;

    /* JADX INFO: renamed from: b */
    public final boolean f33359b;

    /* JADX INFO: renamed from: c */
    public final boolean f33360c;

    /* JADX INFO: renamed from: d */
    public final Boolean f33361d;

    public t48(String str, boolean z, boolean z2, Boolean bool) {
        this.f33358a = str;
        this.f33359b = z;
        this.f33360c = z2;
        this.f33361d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t48)) {
            return false;
        }
        t48 t48Var = (t48) obj;
        return z14.m12812k(this.f33358a, t48Var.f33358a) && this.f33359b == t48Var.f33359b && this.f33360c == t48Var.f33360c && z14.m12812k(this.f33361d, t48Var.f33361d);
    }

    public final int hashCode() {
        String str = this.f33358a;
        int iM11683b = wv8.m11683b(wv8.m11683b((str == null ? 0 : str.hashCode()) * 31, 31, this.f33359b), 31, this.f33360c);
        Boolean bool = this.f33361d;
        return iM11683b + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "ServerEventsConnection(sessionId=" + this.f33358a + ", isPolling=" + this.f33359b + ", authorizationBlocked=" + this.f33360c + ", ownSessionOnline=" + this.f33361d + ")";
    }

    public /* synthetic */ t48() {
        this(null, false, false, null);
    }
}
