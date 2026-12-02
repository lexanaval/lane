package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rc7 {

    /* JADX INFO: renamed from: a */
    public final String f30296a;

    /* JADX INFO: renamed from: b */
    public final String f30297b;

    /* JADX INFO: renamed from: c */
    public final boolean f30298c;

    public rc7(String str, String str2, boolean z) {
        this.f30296a = str;
        this.f30297b = str2;
        this.f30298c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rc7)) {
            return false;
        }
        rc7 rc7Var = (rc7) obj;
        return this.f30296a.equals(rc7Var.f30296a) && this.f30297b.equals(rc7Var.f30297b) && this.f30298c == rc7Var.f30298c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f30298c) + wv8.m11684c(this.f30296a.hashCode() * 31, this.f30297b, 31);
    }

    public final String toString() {
        return tc5.m10174q(ml1.m7228p("Comment(trackId=", this.f30296a, ", commentId=", this.f30297b, ", expandReplies="), this.f30298c, ")");
    }
}
