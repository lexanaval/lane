package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cm8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final if5 f4658i;

    /* JADX INFO: renamed from: j */
    public final zl8 f4659j;

    public cm8(if5 if5Var, zl8 zl8Var) {
        this.f4658i = if5Var;
        this.f4659j = zl8Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new hm8(this.f4658i, this.f4659j);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        hm8 hm8Var = (hm8) nb5Var;
        hm8Var.f13038z = this.f4659j;
        hm8Var.m4624t1(false);
        if5 if5Var = this.f4658i;
        if (if5Var == null) {
            if5Var = new if5(null);
        }
        if (z14.m12812k(hm8Var.f13025G, if5Var)) {
            return;
        }
        hm8Var.f13025G = if5Var;
        hm8Var.m4624t1(false);
        em8 em8Var = hm8Var.f13037y;
        if (em8Var != null) {
            yb4.m12593w(em8Var);
        } else {
            fr2.m3619r("StyleOuterNode with no corresponding StyleInnerNode");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cm8)) {
            return false;
        }
        cm8 cm8Var = (cm8) obj;
        return z14.m12812k(cm8Var.f4659j, this.f4659j) && z14.m12812k(cm8Var.f4658i, this.f4658i);
    }

    public final int hashCode() {
        return this.f4659j.hashCode();
    }

    public final String toString() {
        return "StyleElement(styleState=" + this.f4658i + ", style=" + this.f4659j + ")";
    }
}
