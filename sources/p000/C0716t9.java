package p000;

/* JADX INFO: renamed from: t9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0716t9 {

    /* JADX INFO: renamed from: a */
    public final String f33562a;

    /* JADX INFO: renamed from: b */
    public final String f33563b;

    /* JADX INFO: renamed from: c */
    public final String f33564c;

    /* JADX INFO: renamed from: d */
    public final boolean f33565d;

    /* JADX INFO: renamed from: e */
    public final boolean f33566e;

    /* JADX INFO: renamed from: f */
    public final boolean f33567f;

    public C0716t9(String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        tc5.m10180w(str, str2, str3);
        this.f33562a = str;
        this.f33563b = str2;
        this.f33564c = str3;
        this.f33565d = z;
        this.f33566e = z2;
        this.f33567f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0716t9)) {
            return false;
        }
        C0716t9 c0716t9 = (C0716t9) obj;
        return z14.m12812k(this.f33562a, c0716t9.f33562a) && z14.m12812k(this.f33563b, c0716t9.f33563b) && z14.m12812k(this.f33564c, c0716t9.f33564c) && this.f33565d == c0716t9.f33565d && this.f33566e == c0716t9.f33566e && this.f33567f == c0716t9.f33567f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f33567f) + wv8.m11683b(wv8.m11683b(wv8.m11684c(wv8.m11684c(this.f33562a.hashCode() * 31, this.f33563b, 31), this.f33564c, 31), 31, this.f33565d), 31, this.f33566e);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("AddTrackPlaylistRow(id=", this.f33562a, ", title=", this.f33563b, ", imageUrl=");
        tc5.m10183z(sbM7228p, this.f33564c, ", isLikedTracks=", this.f33565d, ", checked=");
        sbM7228p.append(this.f33566e);
        sbM7228p.append(", enabled=");
        sbM7228p.append(this.f33567f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
