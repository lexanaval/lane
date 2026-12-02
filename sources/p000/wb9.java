package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wb9 extends rx7 {

    /* JADX INFO: renamed from: n */
    public final ThreadLocal f38490n;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public wb9(nn1 nn1Var, qo1 qo1Var) {
        w61 w61Var = w61.f38281l;
        super(nn1Var, qo1Var.mo89O(w61Var) == null ? qo1Var.mo88J(w61Var) : qo1Var);
        this.f38490n = new ThreadLocal();
        if (nn1Var.mo914q().mo89O(fv7.f10078I) instanceof so1) {
            return;
        }
        Object objM11781R = x11.m11781R(qo1Var, null);
        x11.m11773J(qo1Var, objM11781R);
        m11456w0(qo1Var, objM11781R);
    }

    @Override // p000.rx7
    /* JADX INFO: renamed from: t0 */
    public final void mo9443t0() {
        m11455v0();
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m11454u0() {
        boolean z = this.threadLocalIsSet && this.f38490n.get() == null;
        this.f38490n.remove();
        return !z;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m11455v0() {
        if (this.threadLocalIsSet) {
            ox5 ox5Var = (ox5) this.f38490n.get();
            if (ox5Var != null) {
                x11.m11773J((qo1) ox5Var.f26456i, ox5Var.f26457j);
            }
            this.f38490n.remove();
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m11456w0(qo1 qo1Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f38490n.set(new ox5(qo1Var, obj));
    }

    @Override // p000.rx7, p000.b44
    /* JADX INFO: renamed from: x */
    public final void mo908x(Object obj) {
        m11455v0();
        Object objM5340J = iz1.m5340J(obj);
        nn1 nn1Var = this.f31288m;
        qo1 qo1VarMo914q = nn1Var.mo914q();
        Object objM11781R = x11.m11781R(qo1VarMo914q, null);
        wb9 wb9VarM11846O = objM11781R != x11.f39568q ? C0860x5.m11846O(nn1Var, qo1VarMo914q, objM11781R) : null;
        try {
            nn1Var.mo913k(objM5340J);
            if (wb9VarM11846O == null || wb9VarM11846O.m11454u0()) {
            }
        } finally {
            if (wb9VarM11846O == null || wb9VarM11846O.m11454u0()) {
                x11.m11773J(qo1VarMo914q, objM11781R);
            }
        }
    }
}
