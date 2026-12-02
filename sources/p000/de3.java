package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class de3 implements qu6 {

    /* JADX INFO: renamed from: i */
    public final InterfaceC0648rf f5941i;

    /* JADX INFO: renamed from: j */
    public final yq5 f5942j;

    /* JADX INFO: renamed from: k */
    public long f5943k = 0;

    public de3(InterfaceC0648rf interfaceC0648rf, yq5 yq5Var) {
        this.f5941i = interfaceC0648rf;
        this.f5942j = yq5Var;
    }

    @Override // p000.qu6
    /* JADX INFO: renamed from: k */
    public final long mo2344k(t04 t04Var, long j, ce4 ce4Var, long j2) {
        long jMo3197a = this.f5942j.mo3197a();
        if ((9223372034707292159L & jMo3197a) == 9205357640488583168L) {
            jMo3197a = this.f5943k;
        }
        this.f5943k = jMo3197a;
        return p04.m8248d(p04.m8248d(t04Var.m9991c(), dz0.m2649d0(jMo3197a)), this.f5941i.mo5889a(j2, 0L, ce4Var));
    }
}
