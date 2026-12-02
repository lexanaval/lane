package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bh5 {

    /* JADX INFO: renamed from: a */
    public final String f2662a;

    /* JADX INFO: renamed from: b */
    public final int f2663b;

    /* JADX INFO: renamed from: c */
    public final String f2664c;

    /* JADX INFO: renamed from: d */
    public final String f2665d;

    /* JADX INFO: renamed from: e */
    public final ox5 f2666e;

    /* JADX INFO: renamed from: f */
    public final long f2667f;

    /* JADX INFO: renamed from: g */
    public final long f2668g;

    public bh5(String str, int i, String str2, String str3, ox5 ox5Var, long j, long j2) {
        str.getClass();
        str3.getClass();
        this.f2662a = str;
        this.f2663b = i;
        this.f2664c = str2;
        this.f2665d = str3;
        this.f2666e = ox5Var;
        this.f2667f = j;
        this.f2668g = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bh5)) {
            return false;
        }
        bh5 bh5Var = (bh5) obj;
        return z14.m12812k(this.f2662a, bh5Var.f2662a) && this.f2663b == bh5Var.f2663b && this.f2664c.equals(bh5Var.f2664c) && z14.m12812k(this.f2665d, bh5Var.f2665d) && z14.m12812k(this.f2666e, bh5Var.f2666e) && this.f2667f == bh5Var.f2667f && this.f2668g == bh5Var.f2668g;
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(tc5.m10160c(this.f2663b, this.f2662a.hashCode() * 31, 31), this.f2664c, 31), this.f2665d, 31);
        ox5 ox5Var = this.f2666e;
        return Long.hashCode(this.f2668g) + tc5.m10161d((iM11684c + (ox5Var == null ? 0 : ox5Var.hashCode())) * 31, 31, this.f2667f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Source(url=");
        sb.append(this.f2662a);
        sb.append(", deliveryVersion=");
        sb.append(this.f2663b);
        sb.append(", deliveryData=");
        ml1.m7235w(sb, this.f2664c, ", fallbackUrl=", this.f2665d, ", onlineTrack=");
        sb.append(this.f2666e);
        sb.append(", excerptStartMs=");
        sb.append(this.f2667f);
        sb.append(", requiredPlaybackMs=");
        sb.append(this.f2668g);
        sb.append(")");
        return sb.toString();
    }
}
