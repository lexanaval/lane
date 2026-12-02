package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class p51 {
    public static final o51 Companion = new o51();

    /* JADX INFO: renamed from: a */
    public final fp7 f26824a;

    /* JADX INFO: renamed from: b */
    public final String f26825b;

    static {
        ep7 ep7Var = fp7.Companion;
    }

    public /* synthetic */ p51(int i, fp7 fp7Var, String str) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, n51.f23251a.mo24e());
            throw null;
        }
        this.f26824a = fp7Var;
        this.f26825b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p51)) {
            return false;
        }
        p51 p51Var = (p51) obj;
        return z14.m12812k(this.f26824a, p51Var.f26824a) && z14.m12812k(this.f26825b, p51Var.f26825b);
    }

    public final int hashCode() {
        fp7 fp7Var = this.f26824a;
        int iHashCode = (fp7Var == null ? 0 : fp7Var.hashCode()) * 31;
        String str = this.f26825b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "CachedResourcePreloadManifest(manifest=" + this.f26824a + ", etag=" + this.f26825b + ")";
    }

    public p51(fp7 fp7Var, String str) {
        this.f26824a = fp7Var;
        this.f26825b = str;
    }
}
