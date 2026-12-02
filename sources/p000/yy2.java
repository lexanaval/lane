package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class yy2 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y73 f42523i;

    public yy2(y73 y73Var) {
        this.f42523i = y73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        zy2 zy2Var = new zy2();
        zy2Var.f44079w = this.f42523i;
        return zy2Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((zy2) nb5Var).f44079w = this.f42523i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yy2) {
            return this.f42523i == ((yy2) obj).f42523i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f42523i.hashCode();
    }
}
