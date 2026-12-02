package p000;

/* JADX INFO: renamed from: zr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0956zr extends qa4 implements m83 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f43785j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ b89 f43786k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ u06 f43787l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ y73 f43788m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0401ks f43789n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ de8 f43790o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ bh1 f43791p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0956zr(Object obj, b89 b89Var, u06 u06Var, y73 y73Var, C0401ks c0401ks, de8 de8Var, bh1 bh1Var) {
        super(2);
        this.f43785j = obj;
        this.f43786k = b89Var;
        this.f43787l = u06Var;
        this.f43788m = y73Var;
        this.f43789n = c0401ks;
        this.f43790o = de8Var;
        this.f43791p = bh1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        vm1 vm1Var;
        ks2 ks2Var;
        k93 k93Var = (k93) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
            b89 b89Var = this.f43786k;
            ky5 ky5Var = b89Var.f2278e;
            ky5 ky5Var2 = b89Var.f2277d;
            Object value = ky5Var.getValue();
            Object obj3 = this.f43785j;
            boolean zM6072g = k93Var.m6072g(z14.m12812k(obj3, value));
            Object objM6051Q = k93Var.m6051Q();
            y73 y73Var = this.f43788m;
            u06 u06Var = this.f43787l;
            C0769up c0769up = ti1.f33974a;
            C0401ks c0401ks = this.f43789n;
            if (zM6072g || objM6051Q == c0769up) {
                if (!z14.m12812k(obj3, ky5Var.getValue()) || u06Var == null) {
                    vm1Var = (z14.m12812k(obj3, b89Var.m961f().mo6382b()) || z14.m12812k(obj3, b89Var.m961f().mo6383d())) ? (vm1) y73Var.mo37c(c0401ks) : (vm1) y73Var.mo37c(new u06(c0401ks, b89Var.m961f().mo6382b(), obj3));
                } else {
                    vm1Var = (vm1) y73Var.mo37c(u06Var);
                }
                objM6051Q = vm1Var;
                k93Var.m6083l0(objM6051Q);
            }
            vm1 vm1Var2 = (vm1) objM6051Q;
            boolean zM6072g2 = k93Var.m6072g(z14.m12812k(b89Var.m961f().mo6383d(), obj3)) | k93Var.m6072g(z14.m12812k(obj3, ky5Var.getValue()));
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6072g2 || objM6051Q2 == c0769up) {
                if (z14.m12812k(b89Var.m961f().mo6383d(), obj3) || (z14.m12812k(obj3, ky5Var.getValue()) && u06Var != null)) {
                    ks2Var = ks2.f18529b;
                } else {
                    ks2Var = (z14.m12812k(obj3, b89Var.m961f().mo6382b()) || z14.m12812k(obj3, b89Var.m961f().mo6383d())) ? ((vm1) y73Var.mo37c(c0401ks)).f37264b : ((vm1) y73Var.mo37c(new u06(c0401ks, obj3, b89Var.m961f().mo6382b()))).f37264b;
                }
                objM6051Q2 = ks2Var;
                k93Var.m6083l0(objM6051Q2);
            }
            ks2 ks2Var2 = (ks2) objM6051Q2;
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == c0769up) {
                objM6051Q3 = new C0217fs(z14.m12812k(obj3, ky5Var2.getValue()));
                k93Var.m6083l0(objM6051Q3);
            }
            C0217fs c0217fs = (C0217fs) objM6051Q3;
            tp2 tp2Var = vm1Var2.f37263a;
            fr9 fr9Var = new fr9(vm1Var2.f37265c.m4324h(), obj3);
            c0217fs.f9901i.setValue(Boolean.valueOf(z14.m12812k(obj3, ky5Var2.getValue())));
            c0217fs.f9902j.setValue(Boolean.valueOf((!z14.m12812k(obj3, ky5Var.getValue()) || z14.m12812k(obj3, ky5Var2.getValue()) || z14.m12812k(obj3, b89Var.f2274a.mo5295h1())) ? false : true));
            ob5 ob5VarMo6714D = fr9Var.mo6714D(c0217fs);
            boolean zM6074h = k93Var.m6074h(obj3);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == c0769up) {
                objM6051Q4 = new C0808vr(obj3, (byte) 0);
                k93Var.m6083l0(objM6051Q4);
            }
            y73 y73Var2 = (y73) objM6051Q4;
            boolean zM6070f = k93Var.m6070f(ks2Var2);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f || objM6051Q5 == c0769up) {
                objM6051Q5 = new C0845wr(ks2Var2);
                k93Var.m6083l0(objM6051Q5);
            }
            hz0.m4747H(this.f43786k, y73Var2, ob5VarMo6714D, tp2Var, ks2Var2, (m83) objM6051Q5, e72.m2831y(1831990167, new C0919yr(obj3, this.f43790o, c0401ks, this.f43791p), k93Var), k93Var, 100663296);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
