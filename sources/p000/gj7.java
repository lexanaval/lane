package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class gj7 {
    public static final fj7 Companion = new fj7();

    /* JADX INFO: renamed from: a */
    public final j39 f11215a;

    /* JADX INFO: renamed from: b */
    public final ri7 f11216b;

    static {
        qi7 qi7Var = ri7.Companion;
        i39 i39Var = j39.Companion;
    }

    public /* synthetic */ gj7(int i, j39 j39Var, ri7 ri7Var) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, ej7.f7849a.mo24e());
            throw null;
        }
        this.f11215a = j39Var;
        this.f11216b = ri7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gj7)) {
            return false;
        }
        gj7 gj7Var = (gj7) obj;
        return z14.m12812k(this.f11215a, gj7Var.f11215a) && z14.m12812k(this.f11216b, gj7Var.f11216b);
    }

    public final int hashCode() {
        return this.f11216b.hashCode() + (this.f11215a.hashCode() * 31);
    }

    public final String toString() {
        return "RecommendationWaveTrack(track=" + this.f11215a + ", tracking=" + this.f11216b + ")";
    }
}
