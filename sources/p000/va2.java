package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class va2 {
    public static final ua2 Companion = new ua2();

    /* JADX INFO: renamed from: a */
    public final boolean f36804a;

    public /* synthetic */ va2(int i, boolean z) {
        if ((i & 1) == 0) {
            this.f36804a = false;
        } else {
            this.f36804a = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof va2) && this.f36804a == ((va2) obj).f36804a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f36804a);
    }

    public final String toString() {
        return "DownloadMembershipProof(downloadMembershipCovered=" + this.f36804a + ")";
    }

    public va2(boolean z) {
        this.f36804a = z;
    }
}
