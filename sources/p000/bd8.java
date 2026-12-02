package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class bd8 implements cd8 {
    public static final ad8 Companion = new ad8();

    /* JADX INFO: renamed from: a */
    public final j39 f2533a;

    static {
        i39 i39Var = j39.Companion;
    }

    public /* synthetic */ bd8(int i, j39 j39Var) {
        if (1 == (i & 1)) {
            this.f2533a = j39Var;
        } else {
            s85.m9651F(i, 1, zc8.f43160a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bd8) && z14.m12812k(this.f2533a, ((bd8) obj).f2533a);
    }

    public final int hashCode() {
        return this.f2533a.hashCode();
    }

    public final String toString() {
        return "TrackItem(track=" + this.f2533a + ")";
    }

    public bd8(j39 j39Var) {
        j39Var.getClass();
        this.f2533a = j39Var;
    }
}
