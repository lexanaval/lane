package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class wp8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y73 f39120i;

    public wp8(y73 y73Var) {
        this.f39120i = y73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        xp8 xp8Var = new xp8(z14.f42701k);
        xp8Var.f40753z = this.f39120i;
        return xp8Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        xp8 xp8Var = (xp8) nb5Var;
        y73 y73Var = xp8Var.f40753z;
        y73 y73Var2 = this.f39120i;
        if (y73Var != y73Var2) {
            xp8Var.f40753z = y73Var2;
            nn9 nn9Var = xp8Var.f40752A;
            if (nn9Var != null) {
                fm9 fm9Var = (fm9) y73Var2.mo37c(nn9Var);
                if (z14.m12812k(fm9Var, xp8Var.f36309y)) {
                    return;
                }
                xp8Var.f36309y = fm9Var;
                xp8Var.mo8582o1();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wp8) {
            return this.f39120i == ((wp8) obj).f39120i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f39120i.hashCode();
    }
}
