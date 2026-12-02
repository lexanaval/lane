package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xc8 implements cd8 {
    public static final wc8 Companion = new wc8();

    /* JADX INFO: renamed from: a */
    public final fb4 f40116a;

    static {
        eb4 eb4Var = fb4.Companion;
    }

    public /* synthetic */ xc8(int i, fb4 fb4Var) {
        if (1 == (i & 1)) {
            this.f40116a = fb4Var;
        } else {
            s85.m9651F(i, 1, vc8.f36865a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xc8) && z14.m12812k(this.f40116a, ((xc8) obj).f40116a);
    }

    public final int hashCode() {
        return this.f40116a.hashCode();
    }

    public final String toString() {
        return "ArtistItem(artist=" + this.f40116a + ")";
    }

    public xc8(fb4 fb4Var) {
        fb4Var.getClass();
        this.f40116a = fb4Var;
    }
}
