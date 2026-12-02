package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class vu2 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final b92 f37586i;

    /* JADX INFO: renamed from: j */
    public final float f37587j;

    public vu2(b92 b92Var, float f) {
        this.f37586i = b92Var;
        this.f37587j = f;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        wu2 wu2Var = new wu2();
        wu2Var.f39303w = this.f37586i;
        wu2Var.f39304x = this.f37587j;
        return wu2Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        wu2 wu2Var = (wu2) nb5Var;
        wu2Var.f39303w = this.f37586i;
        wu2Var.f39304x = this.f37587j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vu2)) {
            return false;
        }
        vu2 vu2Var = (vu2) obj;
        return this.f37586i == vu2Var.f37586i && this.f37587j == vu2Var.f37587j;
    }

    public final int hashCode() {
        return Float.hashCode(this.f37587j) + (this.f37586i.hashCode() * 31);
    }
}
