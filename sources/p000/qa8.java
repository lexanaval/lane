package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qa8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final mt7 f28563i;

    /* JADX INFO: renamed from: j */
    public final f78 f28564j;

    public qa8(mt7 mt7Var, f78 f78Var) {
        this.f28563i = mt7Var;
        this.f28564j = f78Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        ra8 ra8Var = new ra8();
        ra8Var.f30229w = this.f28563i;
        ra8Var.f30230x = this.f28564j;
        return ra8Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ra8 ra8Var = (ra8) nb5Var;
        mt7 mt7Var = ra8Var.f30229w;
        mt7 mt7Var2 = this.f28563i;
        boolean zM12812k = z14.m12812k(mt7Var, mt7Var2);
        f78 f78Var = this.f28564j;
        if (!zM12812k || !z14.m12812k(ra8Var.f30230x, f78Var)) {
            ra8Var.f30231y = null;
        }
        ra8Var.f30229w = mt7Var2;
        ra8Var.f30230x = f78Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qa8)) {
            return false;
        }
        qa8 qa8Var = (qa8) obj;
        return z14.m12812k(this.f28563i, qa8Var.f28563i) && z14.m12812k(this.f28564j, qa8Var.f28564j);
    }

    public final int hashCode() {
        return this.f28564j.hashCode() + (this.f28563i.hashCode() * 31);
    }

    public final String toString() {
        return "SimpleDropShadowElement(shape=" + this.f28563i + ", shadow=" + this.f28564j + ")";
    }
}
