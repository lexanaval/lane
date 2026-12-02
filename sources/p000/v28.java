package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v28 {

    /* JADX INFO: renamed from: a */
    public final ce3 f36462a;

    /* JADX INFO: renamed from: b */
    public final long f36463b;

    /* JADX INFO: renamed from: c */
    public final u28 f36464c;

    /* JADX INFO: renamed from: d */
    public final boolean f36465d;

    public v28(ce3 ce3Var, long j, u28 u28Var, boolean z) {
        this.f36462a = ce3Var;
        this.f36463b = j;
        this.f36464c = u28Var;
        this.f36465d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v28)) {
            return false;
        }
        v28 v28Var = (v28) obj;
        return this.f36462a == v28Var.f36462a && nq5.m7691c(this.f36463b, v28Var.f36463b) && this.f36464c == v28Var.f36464c && this.f36465d == v28Var.f36465d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f36465d) + ((this.f36464c.hashCode() + tc5.m10161d(this.f36462a.hashCode() * 31, 31, this.f36463b)) * 31);
    }

    public final String toString() {
        return "SelectionHandleInfo(handle=" + this.f36462a + ", position=" + nq5.m7697i(this.f36463b) + ", anchor=" + this.f36464c + ", visible=" + this.f36465d + ")";
    }
}
