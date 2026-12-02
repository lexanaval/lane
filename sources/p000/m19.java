package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m19 {

    /* JADX INFO: renamed from: a */
    public final String f20684a;

    /* JADX INFO: renamed from: b */
    public final String f20685b;

    /* JADX INFO: renamed from: c */
    public final String f20686c;

    /* JADX INFO: renamed from: d */
    public final String f20687d;

    public m19(String str, String str2, String str3, String str4) {
        tc5.m10180w(str, str2, str3);
        this.f20684a = str;
        this.f20685b = str2;
        this.f20686c = str3;
        this.f20687d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m19)) {
            return false;
        }
        m19 m19Var = (m19) obj;
        return z14.m12812k(this.f20684a, m19Var.f20684a) && z14.m12812k(this.f20685b, m19Var.f20685b) && z14.m12812k(this.f20686c, m19Var.f20686c) && z14.m12812k(this.f20687d, m19Var.f20687d);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(this.f20684a.hashCode() * 31, this.f20685b, 31), this.f20686c, 31);
        String str = this.f20687d;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return ml1.m7225m(ml1.m7228p("TrackCommentReplyTarget(parentId=", this.f20684a, ", userId=", this.f20685b, ", userName="), this.f20686c, ", commentId=", this.f20687d, ")");
    }
}
