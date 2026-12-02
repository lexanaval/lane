package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vy7 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final jy7 f37830i;

    /* JADX INFO: renamed from: j */
    public final boolean f37831j;

    public vy7(jy7 jy7Var, boolean z) {
        this.f37830i = jy7Var;
        this.f37831j = z;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        gy7 gy7Var = new gy7();
        gy7Var.f11943w = this.f37830i;
        gy7Var.f11944x = this.f37831j;
        return gy7Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        gy7 gy7Var = (gy7) nb5Var;
        gy7Var.f11943w = this.f37830i;
        gy7Var.f11944x = this.f37831j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vy7)) {
            return false;
        }
        vy7 vy7Var = (vy7) obj;
        return z14.m12812k(this.f37830i, vy7Var.f37830i) && this.f37831j == vy7Var.f37831j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37831j) + (((this.f37830i.hashCode() * 31) + 1237) * 31);
    }
}
