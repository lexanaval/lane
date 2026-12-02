package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class bc9 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final e98 f2476i;

    public bc9(e98 e98Var) {
        this.f2476i = e98Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        cc9 cc9Var = new cc9();
        cc9Var.f4080y = this.f2476i;
        return cc9Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        cc9 cc9Var = (cc9) nb5Var;
        e98 e98Var = cc9Var.f4080y;
        e98 e98Var2 = this.f2476i;
        if (z14.m12812k(e98Var2, e98Var)) {
            return;
        }
        cc9Var.f4080y = e98Var2;
        cc9Var.mo8582o1();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bc9) {
            return z14.m12812k(((bc9) obj).f2476i, this.f2476i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2476i.f7363a.hashCode();
    }
}
