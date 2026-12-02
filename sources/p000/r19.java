package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r19 {

    /* JADX INFO: renamed from: a */
    public final String f29783a;

    /* JADX INFO: renamed from: b */
    public final String f29784b;

    /* JADX INFO: renamed from: c */
    public final boolean f29785c;

    /* JADX INFO: renamed from: d */
    public final Long f29786d;

    /* JADX INFO: renamed from: e */
    public final String f29787e;

    /* JADX INFO: renamed from: f */
    public final w73 f29788f;

    /* JADX INFO: renamed from: g */
    public final String f29789g;

    public r19(String str, String str2, boolean z, Long l, String str3, w73 w73Var, String str4) {
        str.getClass();
        w73Var.getClass();
        this.f29783a = str;
        this.f29784b = str2;
        this.f29785c = z;
        this.f29786d = l;
        this.f29787e = str3;
        this.f29788f = w73Var;
        this.f29789g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r19)) {
            return false;
        }
        r19 r19Var = (r19) obj;
        return z14.m12812k(this.f29783a, r19Var.f29783a) && z14.m12812k(this.f29784b, r19Var.f29784b) && this.f29785c == r19Var.f29785c && z14.m12812k(this.f29786d, r19Var.f29786d) && z14.m12812k(this.f29787e, r19Var.f29787e) && z14.m12812k(this.f29788f, r19Var.f29788f) && z14.m12812k(this.f29789g, r19Var.f29789g);
    }

    public final int hashCode() {
        int iHashCode = this.f29783a.hashCode() * 31;
        String str = this.f29784b;
        int iM11683b = wv8.m11683b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f29785c);
        Long l = this.f29786d;
        int iHashCode2 = (iM11683b + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.f29787e;
        int iHashCode3 = (this.f29788f.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.f29789g;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("TrackCommentsPresentation(trackId=", this.f29783a, ", commentId=", this.f29784b, ", expandReplies=");
        sbM7228p.append(this.f29785c);
        sbM7228p.append(", initialCount=");
        sbM7228p.append(this.f29786d);
        sbM7228p.append(", playerPlatform=");
        sbM7228p.append(this.f29787e);
        sbM7228p.append(", onCommentsChanged=");
        sbM7228p.append(this.f29788f);
        sbM7228p.append(", entryId=");
        return ov6.m8187o(sbM7228p, this.f29789g, ")");
    }
}
