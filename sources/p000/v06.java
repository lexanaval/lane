package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v06 {

    /* JADX INFO: renamed from: a */
    public final ep3 f36366a;

    /* JADX INFO: renamed from: b */
    public final r19 f36367b;

    public v06(ep3 ep3Var, r19 r19Var) {
        this.f36366a = ep3Var;
        this.f36367b = r19Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v06) {
            v06 v06Var = (v06) obj;
            if (this.f36366a == v06Var.f36366a && this.f36367b.equals(v06Var.f36367b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36367b.hashCode() + (this.f36366a.hashCode() * 31);
    }

    public final String toString() {
        return "PendingCommentReturn(navigation=" + this.f36366a + ", comments=" + this.f36367b + ")";
    }
}
