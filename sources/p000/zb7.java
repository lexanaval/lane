package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zb7 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final boolean f43115i;

    /* JADX INFO: renamed from: j */
    public final w73 f43116j;

    /* JADX INFO: renamed from: k */
    public final boolean f43117k;

    /* JADX INFO: renamed from: l */
    public final hc7 f43118l;

    /* JADX INFO: renamed from: m */
    public final float f43119m;

    public zb7(boolean z, w73 w73Var, boolean z2, hc7 hc7Var, float f) {
        this.f43115i = z;
        this.f43116j = w73Var;
        this.f43117k = z2;
        this.f43118l = hc7Var;
        this.f43119m = f;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new gc7(this.f43115i, this.f43116j, this.f43117k, this.f43118l, this.f43119m);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        gc7 gc7Var = (gc7) nb5Var;
        gc7Var.f10861z = this.f43116j;
        gc7Var.f10854A = this.f43117k;
        gc7Var.f10855B = this.f43118l;
        gc7Var.f10856C = this.f43119m;
        boolean z = gc7Var.f10860y;
        boolean z2 = this.f43115i;
        if (z != z2) {
            gc7Var.f10860y = z2;
            e65.m2776G(gc7Var.m7465b1(), null, null, new uc0(gc7Var, null, (byte) 9), 3);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb7)) {
            return false;
        }
        zb7 zb7Var = (zb7) obj;
        return this.f43115i == zb7Var.f43115i && this.f43117k == zb7Var.f43117k && this.f43116j == zb7Var.f43116j && z14.m12812k(this.f43118l, zb7Var.f43118l) && gb2.m3991c(this.f43119m, zb7Var.f43119m);
    }

    public final int hashCode() {
        return Float.hashCode(this.f43119m) + ((this.f43118l.hashCode() + ((this.f43116j.hashCode() + wv8.m11683b(Boolean.hashCode(this.f43115i) * 31, 31, this.f43117k)) * 31)) * 31);
    }
}
