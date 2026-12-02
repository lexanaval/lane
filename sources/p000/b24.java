package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b24 extends lq7 {

    /* JADX INFO: renamed from: j */
    public byte f1970j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ m83 f1971k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ nn1 f1972l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b24(nn1 nn1Var, nn1 nn1Var2, m83 m83Var) {
        super(nn1Var);
        this.f1971k = m83Var;
        this.f1972l = nn1Var2;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f1970j;
        if (b != 0) {
            if (b != 1) {
                fr2.m3619r("This coroutine had already completed");
                return null;
            }
            this.f1970j = (byte) 2;
            yy4.m12769w(obj);
            return obj;
        }
        this.f1970j = (byte) 1;
        yy4.m12769w(obj);
        m83 m83Var = this.f1971k;
        m83Var.getClass();
        o99.m7877w(2, m83Var);
        return m83Var.mo5o(this.f1972l, this);
    }
}
