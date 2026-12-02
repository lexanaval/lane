package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o07 {

    /* JADX INFO: renamed from: a */
    public final iz7 f24624a;

    /* JADX INFO: renamed from: b */
    public final String f24625b;

    /* JADX INFO: renamed from: c */
    public final long f24626c;

    /* JADX INFO: renamed from: d */
    public final String f24627d;

    /* JADX INFO: renamed from: e */
    public final C0785v4 f24628e;

    public o07(iz7 iz7Var, String str, long j, String str2, C0785v4 c0785v4) {
        this.f24624a = iz7Var;
        this.f24625b = str;
        this.f24626c = j;
        this.f24627d = str2;
        this.f24628e = c0785v4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o07)) {
            return false;
        }
        o07 o07Var = (o07) obj;
        return this.f24624a.equals(o07Var.f24624a) && this.f24625b.equals(o07Var.f24625b) && this.f24626c == o07Var.f24626c && this.f24627d.equals(o07Var.f24627d) && z14.m12812k(this.f24628e, o07Var.f24628e);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(tc5.m10161d(wv8.m11684c(this.f24624a.hashCode() * 31, this.f24625b, 31), 31, this.f24626c), this.f24627d, 31);
        C0785v4 c0785v4 = this.f24628e;
        return iM11684c + (c0785v4 == null ? 0 : c0785v4.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PreparedSearchClick(event=");
        sb.append(this.f24624a);
        sb.append(", ownerKey=");
        sb.append(this.f24625b);
        sb.append(", sessionRevision=");
        tc5.m10181x(sb, this.f24626c, ", authorization=", this.f24627d);
        sb.append(", admissionIdentity=");
        sb.append(this.f24628e);
        sb.append(")");
        return sb.toString();
    }
}
