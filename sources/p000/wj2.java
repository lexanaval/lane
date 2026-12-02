package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wj2 {

    /* JADX INFO: renamed from: a */
    public final String f38836a;

    /* JADX INFO: renamed from: b */
    public final String f38837b;

    /* JADX INFO: renamed from: c */
    public final String f38838c;

    /* JADX INFO: renamed from: d */
    public final int f38839d;

    /* JADX INFO: renamed from: e */
    public final Long f38840e;

    /* JADX INFO: renamed from: f */
    public final String f38841f;

    public wj2(int i, Long l, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.f38836a = str;
        this.f38837b = str2;
        this.f38838c = str3;
        this.f38839d = i;
        this.f38840e = l;
        this.f38841f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wj2)) {
            return false;
        }
        wj2 wj2Var = (wj2) obj;
        return z14.m12812k(this.f38836a, wj2Var.f38836a) && z14.m12812k(this.f38837b, wj2Var.f38837b) && this.f38838c.equals(wj2Var.f38838c) && this.f38839d == wj2Var.f38839d && z14.m12812k(this.f38840e, wj2Var.f38840e) && z14.m12812k(this.f38841f, wj2Var.f38841f);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f38839d, wv8.m11684c(wv8.m11684c(this.f38836a.hashCode() * 31, this.f38837b, 31), this.f38838c, 31), 31);
        Long l = this.f38840e;
        int iHashCode = (iM10160c + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.f38841f;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("EchoStoryTrack(id=", this.f38836a, ", title=", this.f38837b, ", artist=");
        sbM7228p.append(this.f38838c);
        sbM7228p.append(", rank=");
        sbM7228p.append(this.f38839d);
        sbM7228p.append(", plays=");
        sbM7228p.append(this.f38840e);
        sbM7228p.append(", artworkKey=");
        sbM7228p.append(this.f38841f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
