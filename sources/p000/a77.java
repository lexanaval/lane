package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class a77 {
    public static final z67 Companion = new z67();

    /* JADX INFO: renamed from: a */
    public final String f313a;

    /* JADX INFO: renamed from: b */
    public final boolean f314b;

    public /* synthetic */ a77(int i, String str, boolean z) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, y67.f41420a.mo24e());
            throw null;
        }
        this.f313a = str;
        this.f314b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a77)) {
            return false;
        }
        a77 a77Var = (a77) obj;
        return z14.m12812k(this.f313a, a77Var.f313a) && this.f314b == a77Var.f314b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f314b) + (this.f313a.hashCode() * 31);
    }

    public final String toString() {
        return "ProfileConnectionsRoute(laneId=" + this.f313a + ", followers=" + this.f314b + ")";
    }

    public a77(String str, boolean z) {
        this.f313a = str;
        this.f314b = z;
    }
}
