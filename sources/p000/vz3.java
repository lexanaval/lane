package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vz3 implements gw5 {

    /* JADX INFO: renamed from: a */
    public final fm9 f37846a;

    /* JADX INFO: renamed from: b */
    public final e42 f37847b;

    public vz3(fm9 fm9Var, e42 e42Var) {
        this.f37846a = fm9Var;
        this.f37847b = e42Var;
    }

    @Override // p000.gw5
    /* JADX INFO: renamed from: a */
    public final float mo1367a() {
        fm9 fm9Var = this.f37846a;
        e42 e42Var = this.f37847b;
        return e42Var.mo854b0(fm9Var.mo238c(e42Var));
    }

    @Override // p000.gw5
    /* JADX INFO: renamed from: b */
    public final float mo1368b(ce4 ce4Var) {
        fm9 fm9Var = this.f37846a;
        e42 e42Var = this.f37847b;
        return e42Var.mo854b0(fm9Var.mo239d(e42Var, ce4Var));
    }

    @Override // p000.gw5
    /* JADX INFO: renamed from: c */
    public final float mo1369c(ce4 ce4Var) {
        fm9 fm9Var = this.f37846a;
        e42 e42Var = this.f37847b;
        return e42Var.mo854b0(fm9Var.mo237b(e42Var, ce4Var));
    }

    /* JADX INFO: renamed from: d */
    public final float m11163d() {
        fm9 fm9Var = this.f37846a;
        e42 e42Var = this.f37847b;
        return e42Var.mo854b0(fm9Var.mo236a(e42Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vz3)) {
            return false;
        }
        vz3 vz3Var = (vz3) obj;
        return z14.m12812k(this.f37846a, vz3Var.f37846a) && z14.m12812k(this.f37847b, vz3Var.f37847b);
    }

    public final int hashCode() {
        return this.f37847b.hashCode() + (this.f37846a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.f37846a + ", density=" + this.f37847b + ")";
    }
}
