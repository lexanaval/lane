package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t34 extends t61 {

    /* JADX INFO: renamed from: q */
    public final b44 f33305q;

    public t34(nn1 nn1Var, b44 b44Var) {
        super(1, nn1Var);
        this.f33305q = b44Var;
    }

    @Override // p000.t61
    /* JADX INFO: renamed from: C */
    public final String mo10053C() {
        return "AwaitContinuation";
    }

    @Override // p000.t61
    /* JADX INFO: renamed from: s */
    public final Throwable mo10054s(b44 b44Var) {
        Throwable thM10939b;
        Object objM882W = this.f33305q.m882W();
        if (!(objM882W instanceof v34) || (thM10939b = ((v34) objM882W).m10939b()) == null) {
            return objM882W instanceof of1 ? ((of1) objM882W).f25289a : b44Var.mo907w();
        }
        return thM10939b;
    }
}
