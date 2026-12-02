package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x07 implements b17 {

    /* JADX INFO: renamed from: i */
    public final int f39516i;

    /* JADX INFO: renamed from: j */
    public final String f39517j;

    /* JADX INFO: renamed from: k */
    public final String f39518k;

    /* JADX INFO: renamed from: l */
    public final Long f39519l;

    public x07(int i, Long l, String str, String str2) {
        str2.getClass();
        this.f39516i = i;
        this.f39517j = str;
        this.f39518k = str2;
        this.f39519l = l;
    }

    @Override // p000.b17
    /* JADX INFO: renamed from: c */
    public final boolean mo825c() {
        int i = this.f39516i;
        if (i == 408 || i == 429 || i >= 500) {
            return true;
        }
        if (i != 401) {
            return false;
        }
        String str = this.f39517j;
        return z14.m12812k(str, "TIMESTAMP_EXPIRED") || z14.m12812k(str, "REPLAY_ATTACK_DETECTED");
    }

    @Override // p000.b17
    /* JADX INFO: renamed from: d */
    public final Long mo826d() {
        return this.f39519l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x07)) {
            return false;
        }
        x07 x07Var = (x07) obj;
        return this.f39516i == x07Var.f39516i && z14.m12812k(this.f39517j, x07Var.f39517j) && z14.m12812k(this.f39518k, x07Var.f39518k) && z14.m12812k(this.f39519l, x07Var.f39519l);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f39516i) * 31;
        String str = this.f39517j;
        int iM11684c = wv8.m11684c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, this.f39518k, 31);
        Long l = this.f39519l;
        return iM11684c + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f39516i, "Http(status=", ", code=", this.f39517j, ", message=");
        sbM7226n.append(this.f39518k);
        sbM7226n.append(", retryAfterMillis=");
        sbM7226n.append(this.f39519l);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }
}
