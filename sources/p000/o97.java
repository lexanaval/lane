package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o97 {

    /* JADX INFO: renamed from: e */
    public static final byte f25025e = j39.f15649n;

    /* JADX INFO: renamed from: a */
    public final String f25026a;

    /* JADX INFO: renamed from: b */
    public final String f25027b;

    /* JADX INFO: renamed from: c */
    public final String f25028c;

    /* JADX INFO: renamed from: d */
    public final j39 f25029d;

    public o97(j39 j39Var, String str, String str2, String str3) {
        tc5.m10180w(str, str2, str3);
        this.f25026a = str;
        this.f25027b = str2;
        this.f25028c = str3;
        this.f25029d = j39Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o97)) {
            return false;
        }
        o97 o97Var = (o97) obj;
        return z14.m12812k(this.f25026a, o97Var.f25026a) && z14.m12812k(this.f25027b, o97Var.f25027b) && z14.m12812k(this.f25028c, o97Var.f25028c) && z14.m12812k(this.f25029d, o97Var.f25029d);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(this.f25026a.hashCode() * 31, this.f25027b, 31), this.f25028c, 31);
        j39 j39Var = this.f25029d;
        return iM11684c + (j39Var == null ? 0 : j39Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ProfileTrack(title=", this.f25026a, ", artist=", this.f25027b, ", artworkUrl=");
        sbM7228p.append(this.f25028c);
        sbM7228p.append(", track=");
        sbM7228p.append(this.f25029d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
