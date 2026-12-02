package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ea1 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7377i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f7378j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ tr7 f7379k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f7380l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ nx3 f7381m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f7382n;

    public ea1(nx3 nx3Var, boolean z, String str, tr7 tr7Var, w73 w73Var) {
        this.f7381m = nx3Var;
        this.f7378j = z;
        this.f7382n = str;
        this.f7379k = tr7Var;
        this.f7380l = w73Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f7377i;
        Object obj4 = this.f7382n;
        nx3 nx3Var = this.f7381m;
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
                ob5 ob5VarM6415a = kx3.m6415a(lb5Var, ee5Var, nx3Var);
                tr7 tr7Var = this.f7379k;
                w73 w73Var = this.f7380l;
                ob5 ob5VarMo6714D = ob5VarM6415a.mo6714D(new da1(ee5Var, null, false, this.f7378j, (String) obj4, tr7Var, w73Var));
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
                ob5 ob5VarMo6714D2 = kx3.m6415a(lb5Var, ee5Var2, (sr7) nx3Var).mo6714D(new p89((vz8) obj4, ee5Var2, null, this.f7378j, this.f7379k, this.f7380l));
                k93Var2.m6090p(false);
                return ob5VarMo6714D2;
        }
    }

    public ea1(sr7 sr7Var, vz8 vz8Var, boolean z, tr7 tr7Var, w73 w73Var) {
        this.f7381m = sr7Var;
        this.f7382n = vz8Var;
        this.f7378j = z;
        this.f7379k = tr7Var;
        this.f7380l = w73Var;
    }
}
