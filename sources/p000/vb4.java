package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class vb4 extends wb4 {
    public static final ub4 Companion = new ub4();

    /* JADX INFO: renamed from: b */
    public final j39 f36830b;

    static {
        i39 i39Var = j39.Companion;
    }

    public /* synthetic */ vb4(int i, j39 j39Var) {
        if (1 == (i & 1)) {
            this.f36830b = j39Var;
        } else {
            s85.m9651F(i, 1, tb4.f33642a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vb4) && z14.m12812k(this.f36830b, ((vb4) obj).f36830b);
    }

    public final int hashCode() {
        return this.f36830b.hashCode();
    }

    public final String toString() {
        return "TrackItem(data=" + this.f36830b + ")";
    }

    public vb4(j39 j39Var) {
        j39Var.getClass();
        this.f36830b = j39Var;
    }
}
