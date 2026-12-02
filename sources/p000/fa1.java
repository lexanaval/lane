package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fa1 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ g37 f9063i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f9064j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ tr7 f9065k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f9066l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ String f9067m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ w73 f9068n;

    public fa1(g37 g37Var, String str, tr7 tr7Var, w73 w73Var, String str2, w73 w73Var2) {
        this.f9063i = g37Var;
        this.f9064j = str;
        this.f9065k = tr7Var;
        this.f9066l = w73Var;
        this.f9067m = str2;
        this.f9068n = w73Var2;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        k93 k93Var = (k93) obj2;
        ((Number) obj3).intValue();
        k93Var.m6065c0(-1525724089);
        Object objM6051Q = k93Var.m6051Q();
        if (objM6051Q == ti1.f33974a) {
            objM6051Q = new ee5();
            k93Var.m6083l0(objM6051Q);
        }
        ee5 ee5Var = (ee5) objM6051Q;
        ob5 ob5VarM6415a = kx3.m6415a(lb5.f19503i, ee5Var, this.f9063i);
        String str = this.f9067m;
        ob5 ob5VarMo6714D = ob5VarM6415a.mo6714D(new dd1(this.f9066l, this.f9068n, ee5Var, null, this.f9065k, this.f9064j, str, false));
        k93Var.m6090p(false);
        return ob5VarMo6714D;
    }
}
