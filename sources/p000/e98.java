package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e98 implements fm9 {

    /* JADX INFO: renamed from: a */
    public final c98 f7363a;

    public e98(c98 c98Var) {
        this.f7363a = c98Var;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: a */
    public final int mo236a(e42 e42Var) {
        int i;
        float fM4324h = this.f7363a.f3937e.f33908f.m4324h();
        if (Float.isNaN(fM4324h) || (i = (int) fM4324h) < 0) {
            return 0;
        }
        return i;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: b */
    public final int mo237b(e42 e42Var, ce4 ce4Var) {
        return 0;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: c */
    public final int mo238c(e42 e42Var) {
        return 0;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: d */
    public final int mo239d(e42 e42Var, ce4 ce4Var) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e98)) {
            return false;
        }
        return z14.m12812k(this.f7363a, ((e98) obj).f7363a);
    }

    public final int hashCode() {
        return this.f7363a.hashCode();
    }
}
