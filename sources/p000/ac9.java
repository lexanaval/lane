package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ac9 implements fm9 {

    /* JADX INFO: renamed from: a */
    public final fm9 f536a;

    /* JADX INFO: renamed from: b */
    public final fm9 f537b;

    public ac9(fm9 fm9Var, fm9 fm9Var2) {
        this.f536a = fm9Var;
        this.f537b = fm9Var2;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: a */
    public final int mo236a(e42 e42Var) {
        return Math.max(this.f536a.mo236a(e42Var), this.f537b.mo236a(e42Var));
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: b */
    public final int mo237b(e42 e42Var, ce4 ce4Var) {
        return Math.max(this.f536a.mo237b(e42Var, ce4Var), this.f537b.mo237b(e42Var, ce4Var));
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: c */
    public final int mo238c(e42 e42Var) {
        return Math.max(this.f536a.mo238c(e42Var), this.f537b.mo238c(e42Var));
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: d */
    public final int mo239d(e42 e42Var, ce4 ce4Var) {
        return Math.max(this.f536a.mo239d(e42Var, ce4Var), this.f537b.mo239d(e42Var, ce4Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac9)) {
            return false;
        }
        ac9 ac9Var = (ac9) obj;
        return z14.m12812k(ac9Var.f536a, this.f536a) && z14.m12812k(ac9Var.f537b, this.f537b);
    }

    public final int hashCode() {
        return (this.f537b.hashCode() * 31) + this.f536a.hashCode();
    }

    public final String toString() {
        return "(" + this.f536a + " ∪ " + this.f537b + ")";
    }
}
