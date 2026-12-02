package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uf2 {

    /* JADX INFO: renamed from: a */
    public final lf2 f35594a;

    /* JADX INFO: renamed from: b */
    public final float f35595b;

    /* JADX INFO: renamed from: c */
    public final float f35596c;

    public uf2(lf2 lf2Var, float f, float f2) {
        lf2Var.getClass();
        this.f35594a = lf2Var;
        this.f35595b = f;
        this.f35596c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uf2)) {
            return false;
        }
        uf2 uf2Var = (uf2) obj;
        return this.f35594a == uf2Var.f35594a && Float.compare(this.f35595b, uf2Var.f35595b) == 0 && Float.compare(this.f35596c, uf2Var.f35596c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f35596c) + ml1.m7213a(this.f35595b, this.f35594a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "EchoCue(chapter=" + this.f35594a + ", start=" + this.f35595b + ", duration=" + this.f35596c + ")";
    }
}
