package p000;

/* JADX INFO: renamed from: r9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class C0642r9 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final m83 f30158i;

    public C0642r9(m83 m83Var) {
        this.f30158i = m83Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        C0679s9 c0679s9 = new C0679s9();
        c0679s9.f31804y = this.f30158i;
        m41 m41Var = new m41(c0679s9, (byte) 5);
        C0604q9 c0604q9 = new C0604q9();
        c0604q9.f28528w = m41Var;
        c0679s9.m5993n1(c0604q9);
        return c0679s9;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((C0679s9) nb5Var).f31804y = this.f30158i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0642r9) {
            return this.f30158i == ((C0642r9) obj).f30158i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f30158i.hashCode();
    }
}
