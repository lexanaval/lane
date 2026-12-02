package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n59 {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f23302e = 0;

    /* JADX INFO: renamed from: a */
    public final j39 f23303a;

    /* JADX INFO: renamed from: b */
    public final List f23304b;

    /* JADX INFO: renamed from: c */
    public final t07 f23305c;

    /* JADX INFO: renamed from: d */
    public final y73 f23306d;

    static {
        i39 i39Var = j39.Companion;
    }

    public n59(j39 j39Var, List list, t07 t07Var, y73 y73Var) {
        t07Var.getClass();
        y73Var.getClass();
        this.f23303a = j39Var;
        this.f23304b = list;
        this.f23305c = t07Var;
        this.f23306d = y73Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n59)) {
            return false;
        }
        n59 n59Var = (n59) obj;
        return this.f23303a.equals(n59Var.f23303a) && this.f23304b.equals(n59Var.f23304b) && z14.m12812k(this.f23305c, n59Var.f23305c) && z14.m12812k(this.f23306d, n59Var.f23306d);
    }

    public final int hashCode() {
        return this.f23306d.hashCode() + ((this.f23305c.hashCode() + wv8.m11682a(this.f23303a.hashCode() * 31, 31, this.f23304b)) * 31);
    }

    public final String toString() {
        return "TrackPlaylistAdded(track=" + this.f23303a + ", destinationNames=" + this.f23304b + ", owner=" + this.f23305c + ", onMembershipChanged=" + this.f23306d + ")";
    }
}
