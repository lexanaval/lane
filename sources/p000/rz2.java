package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class rz2 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final qz2 f31341i;

    public rz2(qz2 qz2Var) {
        this.f31341i = qz2Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        tz2 tz2Var = new tz2();
        tz2Var.f34892w = this.f31341i;
        return tz2Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        tz2 tz2Var = (tz2) nb5Var;
        tz2Var.f34892w.f29586a.m6256j(tz2Var);
        qz2 qz2Var = this.f31341i;
        tz2Var.f34892w = qz2Var;
        qz2Var.f29586a.m6248b(tz2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rz2) && z14.m12812k(this.f31341i, ((rz2) obj).f31341i);
    }

    public final int hashCode() {
        return this.f31341i.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f31341i + ")";
    }
}
