package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class rb4 extends wb4 {
    public static final qb4 Companion = new qb4();

    /* JADX INFO: renamed from: b */
    public final fb4 f30268b;

    static {
        eb4 eb4Var = fb4.Companion;
    }

    public /* synthetic */ rb4(int i, fb4 fb4Var) {
        if (1 == (i & 1)) {
            this.f30268b = fb4Var;
        } else {
            s85.m9651F(i, 1, pb4.f27075a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rb4) && z14.m12812k(this.f30268b, ((rb4) obj).f30268b);
    }

    public final int hashCode() {
        return this.f30268b.hashCode();
    }

    public final String toString() {
        return "ArtistItem(data=" + this.f30268b + ")";
    }

    public rb4(fb4 fb4Var) {
        fb4Var.getClass();
        this.f30268b = fb4Var;
    }
}
