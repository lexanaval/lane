package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class zr6 {
    public static final yr6 Companion = new yr6();

    /* JADX INFO: renamed from: a */
    public final String f43813a;

    /* JADX INFO: renamed from: b */
    public final String f43814b;

    /* JADX INFO: renamed from: c */
    public final long f43815c;

    /* JADX INFO: renamed from: d */
    public final int f43816d;

    /* JADX INFO: renamed from: e */
    public final int f43817e;

    public /* synthetic */ zr6(int i, String str, String str2, long j, int i2, int i3) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, xr6.f40807a.mo24e());
            throw null;
        }
        this.f43813a = str;
        this.f43814b = str2;
        this.f43815c = j;
        this.f43816d = i2;
        this.f43817e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zr6)) {
            return false;
        }
        zr6 zr6Var = (zr6) obj;
        return z14.m12812k(this.f43813a, zr6Var.f43813a) && z14.m12812k(this.f43814b, zr6Var.f43814b) && this.f43815c == zr6Var.f43815c && this.f43816d == zr6Var.f43816d && this.f43817e == zr6Var.f43817e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f43817e) + tc5.m10160c(this.f43816d, tc5.m10161d(wv8.m11684c(this.f43813a.hashCode() * 31, this.f43814b, 31), 31, this.f43815c), 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaylistTrackEditsResponse(playlistId=", this.f43813a, ", requestId=", this.f43814b, ", version=");
        sbM7228p.append(this.f43815c);
        sbM7228p.append(", appliedOperations=");
        sbM7228p.append(this.f43816d);
        sbM7228p.append(", tracksCount=");
        sbM7228p.append(this.f43817e);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
