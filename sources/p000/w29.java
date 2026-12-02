package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w29 {

    /* JADX INFO: renamed from: a */
    public final boolean f38055a;

    /* JADX INFO: renamed from: b */
    public final long f38056b;

    /* JADX INFO: renamed from: c */
    public final boolean f38057c;

    public w29(boolean z, long j, boolean z2) {
        this.f38055a = z;
        this.f38056b = j;
        this.f38057c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w29)) {
            return false;
        }
        w29 w29Var = (w29) obj;
        return this.f38055a == w29Var.f38055a && this.f38056b == w29Var.f38056b && this.f38057c == w29Var.f38057c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f38057c) + tc5.m10161d(Boolean.hashCode(this.f38055a) * 31, 31, this.f38056b);
    }

    public final String toString() {
        return "PendingLike(originalLiked=" + this.f38055a + ", originalCount=" + this.f38056b + ", liked=" + this.f38057c + ")";
    }
}
