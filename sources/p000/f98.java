package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f98 {

    /* JADX INFO: renamed from: a */
    public final o98 f9050a;

    /* JADX INFO: renamed from: b */
    public final k98 f9051b;

    /* JADX INFO: renamed from: c */
    public final mg8 f9052c;

    public f98(o98 o98Var, k98 k98Var, uj7 uj7Var) {
        k98Var.getClass();
        this.f9050a = o98Var;
        this.f9051b = k98Var;
        this.f9052c = a25.m51e(uj7Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f98.class != obj.getClass()) {
            return false;
        }
        f98 f98Var = (f98) obj;
        return this.f9050a.equals(f98Var.f9050a) && z14.m12812k(this.f9051b, f98Var.f9051b);
    }

    public final int hashCode() {
        return this.f9051b.hashCode() + (this.f9050a.hashCode() * 31);
    }
}
