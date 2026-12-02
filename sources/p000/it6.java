package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class it6 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final C0470mn f15190i;

    public it6(C0470mn c0470mn) {
        this.f15190i = c0470mn;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new jt6(this.f15190i, null);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        jt6 jt6Var = (jt6) nb5Var;
        C0470mn c0470mn = jt6Var.f30677x;
        C0470mn c0470mn2 = this.f15190i;
        if (z14.m12812k(c0470mn, c0470mn2)) {
            return;
        }
        jt6Var.f30677x = c0470mn2;
        if (jt6Var.f30678y) {
            jt6Var.m9308p1();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof it6) && this.f15190i.equals(((it6) obj).f15190i);
    }

    public final int hashCode() {
        return (this.f15190i.hashCode() * 31) + 1237;
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.f15190i + ", overrideDescendants=false)";
    }
}
