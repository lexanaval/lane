package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class w14 extends tb5 {
    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        y14 y14Var = new y14();
        y14Var.f41172w = v14.f36402j;
        y14Var.f41173x = true;
        return y14Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        y14 y14Var = (y14) nb5Var;
        y14Var.f41172w = v14.f36402j;
        y14Var.f41173x = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w14 ? (w14) obj : null) != null;
    }

    public final int hashCode() {
        return (v14.f36402j.hashCode() * 31) + 1231;
    }
}
