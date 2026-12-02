package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ob4 extends wb4 {
    public static final nb4 Companion = new nb4();

    /* JADX INFO: renamed from: b */
    public final wa4 f25141b;

    static {
        va4 va4Var = wa4.Companion;
    }

    public /* synthetic */ ob4(int i, wa4 wa4Var) {
        if (1 == (i & 1)) {
            this.f25141b = wa4Var;
        } else {
            s85.m9651F(i, 1, mb4.f21151a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ob4) && z14.m12812k(this.f25141b, ((ob4) obj).f25141b);
    }

    public final int hashCode() {
        return this.f25141b.hashCode();
    }

    public final String toString() {
        return "AlbumItem(data=" + this.f25141b + ")";
    }

    public ob4(wa4 wa4Var) {
        wa4Var.getClass();
        this.f25141b = wa4Var;
    }
}
