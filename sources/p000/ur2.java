package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ur2 implements fm9 {

    /* JADX INFO: renamed from: a */
    public final fm9 f36048a;

    /* JADX INFO: renamed from: b */
    public final fm9 f36049b;

    public ur2(fm9 fm9Var, fm9 fm9Var2) {
        this.f36048a = fm9Var;
        this.f36049b = fm9Var2;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: a */
    public final int mo236a(e42 e42Var) {
        int iMo236a = this.f36048a.mo236a(e42Var) - this.f36049b.mo236a(e42Var);
        if (iMo236a < 0) {
            return 0;
        }
        return iMo236a;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: b */
    public final int mo237b(e42 e42Var, ce4 ce4Var) {
        int iMo237b = this.f36048a.mo237b(e42Var, ce4Var) - this.f36049b.mo237b(e42Var, ce4Var);
        if (iMo237b < 0) {
            return 0;
        }
        return iMo237b;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: c */
    public final int mo238c(e42 e42Var) {
        int iMo238c = this.f36048a.mo238c(e42Var) - this.f36049b.mo238c(e42Var);
        if (iMo238c < 0) {
            return 0;
        }
        return iMo238c;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: d */
    public final int mo239d(e42 e42Var, ce4 ce4Var) {
        int iMo239d = this.f36048a.mo239d(e42Var, ce4Var) - this.f36049b.mo239d(e42Var, ce4Var);
        if (iMo239d < 0) {
            return 0;
        }
        return iMo239d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur2)) {
            return false;
        }
        ur2 ur2Var = (ur2) obj;
        return z14.m12812k(ur2Var.f36048a, this.f36048a) && z14.m12812k(ur2Var.f36049b, this.f36049b);
    }

    public final int hashCode() {
        return this.f36049b.hashCode() + (this.f36048a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f36048a + " - " + this.f36049b + ")";
    }
}
