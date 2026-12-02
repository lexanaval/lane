package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c24 extends pn1 {

    /* JADX INFO: renamed from: l */
    public byte f3561l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ m83 f3562m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ nn1 f3563n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c24(nn1 nn1Var, qo1 qo1Var, m83 m83Var, nn1 nn1Var2) {
        super(nn1Var, qo1Var);
        this.f3562m = m83Var;
        this.f3563n = nn1Var2;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f3561l;
        if (b != 0) {
            if (b != 1) {
                fr2.m3619r("This coroutine had already completed");
                return null;
            }
            this.f3561l = (byte) 2;
            yy4.m12769w(obj);
            return obj;
        }
        this.f3561l = (byte) 1;
        yy4.m12769w(obj);
        m83 m83Var = this.f3562m;
        m83Var.getClass();
        o99.m7877w(2, m83Var);
        return m83Var.mo5o(this.f3563n, this);
    }
}
