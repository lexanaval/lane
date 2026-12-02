package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class do4 implements fm9 {

    /* JADX INFO: renamed from: a */
    public final ac9 f6434a;

    /* JADX INFO: renamed from: b */
    public final int f6435b;

    public do4(ac9 ac9Var, int i) {
        this.f6434a = ac9Var;
        this.f6435b = i;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: a */
    public final int mo236a(e42 e42Var) {
        if ((this.f6435b & 16) != 0) {
            return this.f6434a.mo236a(e42Var);
        }
        return 0;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: b */
    public final int mo237b(e42 e42Var, ce4 ce4Var) {
        if ((this.f6435b & (ce4Var == ce4.f4130i ? 4 : 1)) != 0) {
            return this.f6434a.mo237b(e42Var, ce4Var);
        }
        return 0;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: c */
    public final int mo238c(e42 e42Var) {
        if ((this.f6435b & 32) != 0) {
            return this.f6434a.mo238c(e42Var);
        }
        return 0;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: d */
    public final int mo239d(e42 e42Var, ce4 ce4Var) {
        if ((this.f6435b & (ce4Var == ce4.f4130i ? 8 : 2)) != 0) {
            return this.f6434a.mo239d(e42Var, ce4Var);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof do4)) {
            return false;
        }
        do4 do4Var = (do4) obj;
        return z14.m12812k(this.f6434a, do4Var.f6434a) && this.f6435b == do4Var.f6435b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6435b) + (this.f6434a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.f6435b;
        if ((i & 9) == 9) {
            i15.m4829G(sb, "Start");
        }
        if ((i & 10) == 10) {
            i15.m4829G(sb, "Left");
        }
        if ((i & 16) == 16) {
            i15.m4829G(sb, "Top");
        }
        if ((i & 6) == 6) {
            i15.m4829G(sb, "End");
        }
        if ((i & 5) == 5) {
            i15.m4829G(sb, "Right");
        }
        if ((i & 32) == 32) {
            i15.m4829G(sb, "Bottom");
        }
        return "(" + this.f6434a + " only " + ml1.m7224l("WindowInsetsSides(", sb.toString(), ")") + ")";
    }
}
