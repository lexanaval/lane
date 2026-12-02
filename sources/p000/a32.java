package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a32 implements qo1 {

    /* JADX INFO: renamed from: i */
    public final qo1 f108i;

    public a32(qo1 qo1Var) {
        this.f108i = qo1Var;
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: A */
    public final qo1 mo87A(po1 po1Var) {
        qo1 qo1VarMo87A = this.f108i.mo87A(po1Var);
        int i = nh9.f23840b;
        fv7 fv7Var = fv7.f10078I;
        oo1 oo1VarMo89O = mo89O(fv7Var);
        so1 so1Var = oo1VarMo89O instanceof so1 ? (so1) oo1VarMo89O : null;
        oo1 oo1VarMo89O2 = qo1VarMo87A.mo89O(fv7Var);
        so1 so1Var2 = oo1VarMo89O2 instanceof so1 ? (so1) oo1VarMo89O2 : null;
        if ((so1Var instanceof b32) && so1Var != so1Var2) {
            ((b32) so1Var).f2002l = 0;
        }
        return new a32(qo1VarMo87A);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: J */
    public final qo1 mo88J(qo1 qo1Var) {
        qo1 qo1VarMo88J = this.f108i.mo88J(qo1Var);
        int i = nh9.f23840b;
        fv7 fv7Var = fv7.f10078I;
        oo1 oo1VarMo89O = mo89O(fv7Var);
        so1 so1Var = oo1VarMo89O instanceof so1 ? (so1) oo1VarMo89O : null;
        oo1 oo1VarMo89O2 = qo1VarMo88J.mo89O(fv7Var);
        so1 so1Var2 = oo1VarMo89O2 instanceof so1 ? (so1) oo1VarMo89O2 : null;
        if ((so1Var instanceof b32) && so1Var != so1Var2) {
            ((b32) so1Var).f2002l = 0;
        }
        return new a32(qo1VarMo88J);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: O */
    public final oo1 mo89O(po1 po1Var) {
        return this.f108i.mo89O(po1Var);
    }

    public final boolean equals(Object obj) {
        return z14.m12812k(this.f108i, obj);
    }

    public final int hashCode() {
        return this.f108i.hashCode();
    }

    public final String toString() {
        return "ForwardingCoroutineContext(delegate=" + this.f108i + ")";
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: y */
    public final Object mo90y(m83 m83Var, Object obj) {
        return this.f108i.mo90y(m83Var, obj);
    }
}
