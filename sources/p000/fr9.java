package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class fr9 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final float f9899i;

    /* JADX INFO: renamed from: j */
    public final Object f9900j;

    public fr9(float f, Object obj) {
        this.f9899i = f;
        this.f9900j = obj;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        gr9 gr9Var = new gr9();
        gr9Var.f11695w = this.f9899i;
        gr9Var.f11696x = this.f9900j;
        return gr9Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        gr9 gr9Var = (gr9) nb5Var;
        gr9Var.f11695w = this.f9899i;
        gr9Var.f11696x = this.f9900j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fr9)) {
            return false;
        }
        fr9 fr9Var = (fr9) obj;
        return fr9Var.f9899i == this.f9899i && z14.m12812k(fr9Var.f9900j, this.f9900j);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f9899i) * 31;
        Object obj = this.f9900j;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }
}
