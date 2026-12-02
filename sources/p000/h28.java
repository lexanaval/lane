package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h28 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12079i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f12080j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f12081k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ tr7 f12082l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ nx3 f12083m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ i83 f12084n;

    public /* synthetic */ h28(nx3 nx3Var, boolean z, boolean z2, tr7 tr7Var, i83 i83Var, byte b) {
        this.f12079i = b;
        this.f12083m = nx3Var;
        this.f12080j = z;
        this.f12081k = z2;
        this.f12082l = tr7Var;
        this.f12084n = i83Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f12079i;
        i83 i83Var = this.f12084n;
        nx3 nx3Var = this.f12083m;
        lb5 lb5Var = lb5.f19503i;
        C0769up c0769up = ti1.f33974a;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                ((Number) obj3).intValue();
                k93Var.m6065c0(-1525724089);
                Object objM6051Q = k93Var.m6051Q();
                if (objM6051Q == c0769up) {
                    objM6051Q = new ee5();
                    k93Var.m6083l0(objM6051Q);
                }
                ee5 ee5Var = (ee5) objM6051Q;
                ob5 ob5VarMo6714D = kx3.m6415a(lb5Var, ee5Var, (sr7) nx3Var).mo6714D(new g28(this.f12080j, ee5Var, null, false, this.f12081k, this.f12082l, (w73) i83Var));
                k93Var.m6090p(false);
                return ob5VarMo6714D;
            default:
                k93 k93Var2 = (k93) obj2;
                ((Number) obj3).intValue();
                k93Var2.m6065c0(-1525724089);
                Object objM6051Q2 = k93Var2.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = new ee5();
                    k93Var2.m6083l0(objM6051Q2);
                }
                ee5 ee5Var2 = (ee5) objM6051Q2;
                ob5 ob5VarMo6714D2 = kx3.m6415a(lb5Var, ee5Var2, (g37) nx3Var).mo6714D(new tz8(this.f12080j, ee5Var2, null, false, this.f12081k, this.f12082l, (y73) i83Var));
                k93Var2.m6090p(false);
                return ob5VarMo6714D2;
        }
    }
}
