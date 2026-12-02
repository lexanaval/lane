package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uf8 implements nn1, bp1 {

    /* JADX INFO: renamed from: i */
    public final nn1 f35613i;

    /* JADX INFO: renamed from: j */
    public final qo1 f35614j;

    public uf8(nn1 nn1Var, qo1 qo1Var) {
        this.f35613i = nn1Var;
        this.f35614j = qo1Var;
    }

    @Override // p000.bp1
    /* JADX INFO: renamed from: e */
    public final bp1 mo1232e() {
        nn1 nn1Var = this.f35613i;
        if (nn1Var instanceof bp1) {
            return (bp1) nn1Var;
        }
        return null;
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: k */
    public final void mo913k(Object obj) {
        this.f35613i.mo913k(obj);
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: q */
    public final qo1 mo914q() {
        return this.f35614j;
    }
}
