package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class z33 extends r48 {
    public static final y33 Companion = new y33();

    /* JADX INFO: renamed from: a */
    public final String f42786a;

    /* JADX INFO: renamed from: b */
    public final boolean f42787b;

    /* JADX INFO: renamed from: c */
    public final long f42788c;

    /* JADX INFO: renamed from: d */
    public final ue9 f42789d;

    public z33(int i, String str, boolean z, long j, ue9 ue9Var) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, x33.f39668a.mo24e());
            throw null;
        }
        this.f42786a = str;
        if ((i & 2) == 0) {
            this.f42787b = false;
        } else {
            this.f42787b = z;
        }
        if ((i & 4) == 0) {
            this.f42788c = 0L;
        } else {
            this.f42788c = j;
        }
        if ((i & 8) == 0) {
            this.f42789d = null;
        } else {
            this.f42789d = ue9Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z33)) {
            return false;
        }
        z33 z33Var = (z33) obj;
        return z14.m12812k(this.f42786a, z33Var.f42786a) && this.f42787b == z33Var.f42787b && this.f42788c == z33Var.f42788c && z14.m12812k(this.f42789d, z33Var.f42789d);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(wv8.m11683b(this.f42786a.hashCode() * 31, 31, this.f42787b), 31, this.f42788c);
        ue9 ue9Var = this.f42789d;
        return iM10161d + (ue9Var == null ? 0 : ue9Var.hashCode());
    }

    public final String toString() {
        return "FriendOnlineStatusEvent(laneId=" + this.f42786a + ", isOnline=" + this.f42787b + ", lastSeen=" + this.f42788c + ", presence=" + this.f42789d + ")";
    }
}
