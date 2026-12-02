package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dm7 extends AbstractC0152e0 implements to1 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ fj1 f6385j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ em7 f6386k;

    /* JADX WARN: Illegal instructions before constructor call */
    public dm7(fj1 fj1Var, em7 em7Var) {
        ko3 ko3Var = ko3.f18360p;
        this.f6385j = fj1Var;
        this.f6386k = em7Var;
        super(ko3Var);
    }

    @Override // p000.to1
    /* JADX INFO: renamed from: u */
    public final void mo2426u(qo1 qo1Var, Throwable th) throws Throwable {
        fj1 fj1Var = this.f6385j;
        em7 em7Var = this.f6386k;
        r00.m9112s0(th, new ee1(fj1Var, em7Var, (byte) 2));
        to1 to1Var = (to1) em7Var.f8001i.mo89O(ko3.f18360p);
        if (to1Var == null) {
            throw th;
        }
        to1Var.mo2426u(qo1Var, th);
    }
}
