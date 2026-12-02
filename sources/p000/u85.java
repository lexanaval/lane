package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u85 {

    /* JADX INFO: renamed from: b */
    public static final u85 f35276b = new u85("text/*");

    /* JADX INFO: renamed from: c */
    public static final u85 f35277c = new u85("*/*");

    /* JADX INFO: renamed from: a */
    public final String f35278a;

    public u85(String str) {
        this.f35278a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u85)) {
            return false;
        }
        return this.f35278a.equals(((u85) obj).f35278a);
    }

    public final int hashCode() {
        return this.f35278a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("MediaType(representation='", this.f35278a, "')");
    }
}
