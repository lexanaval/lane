package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class dk5 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final yj5 f6292i;

    /* JADX INFO: renamed from: j */
    public final ck5 f6293j;

    public dk5(yj5 yj5Var, ck5 ck5Var) {
        this.f6292i = yj5Var;
        this.f6293j = ck5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new gk5(this.f6292i, this.f6293j);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        gk5 gk5Var = (gk5) nb5Var;
        gk5Var.f11332w = this.f6292i;
        ck5 ck5Var = gk5Var.f11333x;
        if (ck5Var.f4574a == gk5Var) {
            ck5Var.f4574a = null;
            ck5Var.f4577d = null;
            ck5Var.f4576c = fy5.f10225j;
        }
        ck5 ck5Var2 = this.f6293j;
        if (ck5Var2 == null) {
            ck5Var = new ck5();
            gk5Var.f11333x = ck5Var;
        } else if (ck5Var2 != ck5Var) {
            gk5Var.f11333x = ck5Var2;
            ck5Var = ck5Var2;
        }
        if (gk5Var.f23514v) {
            ck5Var.f4574a = gk5Var;
            ck5Var.f4575b = null;
            gk5Var.f11334y = null;
            ck5Var.f4576c = new zj5(gk5Var, (byte) 1);
            ck5Var.f4577d = gk5Var.m7465b1();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dk5)) {
            return false;
        }
        dk5 dk5Var = (dk5) obj;
        return z14.m12812k(dk5Var.f6292i, this.f6292i) && z14.m12812k(dk5Var.f6293j, this.f6293j);
    }

    public final int hashCode() {
        int iHashCode = this.f6292i.hashCode() * 31;
        ck5 ck5Var = this.f6293j;
        return iHashCode + (ck5Var != null ? ck5Var.hashCode() : 0);
    }
}
