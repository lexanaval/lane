package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g53 {

    /* JADX INFO: renamed from: a */
    public final boolean f10512a;

    /* JADX INFO: renamed from: b */
    public final boolean f10513b;

    /* JADX INFO: renamed from: c */
    public final boolean f10514c;

    /* JADX INFO: renamed from: d */
    public final boolean f10515d;

    /* JADX INFO: renamed from: e */
    public final boolean f10516e;

    /* JADX INFO: renamed from: f */
    public final boolean f10517f;

    /* JADX INFO: renamed from: g */
    public final t96 f10518g;

    /* JADX INFO: renamed from: h */
    public final String f10519h;

    /* JADX INFO: renamed from: i */
    public final boolean f10520i;

    public g53(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, t96 t96Var, String str, boolean z7) {
        t96Var.getClass();
        this.f10512a = z;
        this.f10513b = z2;
        this.f10514c = z3;
        this.f10515d = z4;
        this.f10516e = z5;
        this.f10517f = z6;
        this.f10518g = t96Var;
        this.f10519h = str;
        this.f10520i = z7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g53)) {
            return false;
        }
        g53 g53Var = (g53) obj;
        return this.f10512a == g53Var.f10512a && this.f10513b == g53Var.f10513b && this.f10514c == g53Var.f10514c && this.f10515d == g53Var.f10515d && this.f10516e == g53Var.f10516e && this.f10517f == g53Var.f10517f && this.f10518g == g53Var.f10518g && z14.m12812k(this.f10519h, g53Var.f10519h) && this.f10520i == g53Var.f10520i;
    }

    public final int hashCode() {
        int iHashCode = (this.f10518g.hashCode() + wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(Boolean.hashCode(this.f10512a) * 31, 31, this.f10513b), 31, this.f10514c), 31, this.f10515d), 31, this.f10516e), 31, this.f10517f)) * 31;
        String str = this.f10519h;
        return Boolean.hashCode(this.f10520i) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FullPlayerControls(playing=");
        sb.append(this.f10512a);
        sb.append(", loading=");
        sb.append(this.f10513b);
        sb.append(", buffering=");
        tc5.m10157B(sb, this.f10514c, ", canSkipNext=", this.f10515d, ", canSkipPrevious=");
        tc5.m10157B(sb, this.f10516e, ", shuffle=", this.f10517f, ", repeat=");
        sb.append(this.f10518g);
        sb.append(", error=");
        sb.append(this.f10519h);
        sb.append(", effectPaywallRequested=");
        return tc5.m10174q(sb, this.f10520i, ")");
    }
}
