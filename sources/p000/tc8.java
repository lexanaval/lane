package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class tc8 implements cd8 {
    public static final sc8 Companion = new sc8();

    /* JADX INFO: renamed from: a */
    public final wa4 f33725a;

    static {
        va4 va4Var = wa4.Companion;
    }

    public /* synthetic */ tc8(int i, wa4 wa4Var) {
        if (1 == (i & 1)) {
            this.f33725a = wa4Var;
        } else {
            s85.m9651F(i, 1, rc8.f30299a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tc8) && z14.m12812k(this.f33725a, ((tc8) obj).f33725a);
    }

    public final int hashCode() {
        return this.f33725a.hashCode();
    }

    public final String toString() {
        return "AlbumItem(album=" + this.f33725a + ")";
    }

    public tc8(wa4 wa4Var) {
        wa4Var.getClass();
        this.f33725a = wa4Var;
    }
}
