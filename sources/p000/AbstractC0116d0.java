package p000;

/* JADX INFO: renamed from: d0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0116d0 extends b44 implements nn1, zo1 {

    /* JADX INFO: renamed from: l */
    public final qo1 f5314l;

    public AbstractC0116d0(qo1 qo1Var, boolean z) {
        super(z);
        m885Z((p34) qo1Var.mo89O(ko3.f18367w));
        this.f5314l = qo1Var.mo88J(this);
    }

    @Override // p000.b44
    /* JADX INFO: renamed from: G */
    public final String mo870G() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // p000.b44
    /* JADX INFO: renamed from: Y */
    public final void mo884Y(sf1 sf1Var) {
        l14.m6475w(this.f5314l, sf1Var);
    }

    @Override // p000.zo1
    /* JADX INFO: renamed from: f */
    public final qo1 mo672f() {
        return this.f5314l;
    }

    @Override // p000.b44
    /* JADX INFO: renamed from: f0 */
    public String mo891f0() {
        return super.mo891f0();
    }

    @Override // p000.b44
    /* JADX INFO: renamed from: i0 */
    public final void mo896i0(Object obj) {
        if (!(obj instanceof of1)) {
            mo2185r0(obj);
        } else {
            of1 of1Var = (of1) obj;
            mo2184q0(of1Var.f25289a, t00.f33165a.getIntVolatile(of1Var, of1.f25288b) == 1);
        }
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: k */
    public final void mo913k(Object obj) {
        Throwable thM9410a = rq7.m9410a(obj);
        if (thM9410a != null) {
            obj = new of1(thM9410a, false);
        }
        Object objM890e0 = m890e0(obj);
        if (objM890e0 == AbstractC0021ak.f943u) {
            return;
        }
        mo908x(objM890e0);
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: q */
    public final qo1 mo914q() {
        return this.f5314l;
    }

    /* JADX INFO: renamed from: s0 */
    public final void m2186s0(cp1 cp1Var, AbstractC0116d0 abstractC0116d0, m83 m83Var) {
        Object objMo5o;
        int iOrdinal = cp1Var.ordinal();
        dc9 dc9Var = dc9.f5870a;
        if (iOrdinal == 0) {
            try {
                jo7.m5788K(iz1.m5335C(iz1.m5371u(abstractC0116d0, this, m83Var)), dc9Var);
                return;
            } catch (Throwable th) {
                C0863x8.m11979z(this, th);
                throw null;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                m83Var.getClass();
                iz1.m5335C(iz1.m5371u(abstractC0116d0, this, m83Var)).mo913k(dc9Var);
                return;
            }
            if (iOrdinal != 3) {
                fr2.m3615n();
                return;
            }
            try {
                qo1 qo1Var = this.f5314l;
                Object objM11781R = x11.m11781R(qo1Var, null);
                try {
                    if (m83Var instanceof ev0) {
                        o99.m7877w(2, m83Var);
                        objMo5o = m83Var.mo5o(abstractC0116d0, this);
                    } else {
                        objMo5o = iz1.m5352V(m83Var, abstractC0116d0, this);
                    }
                    x11.m11773J(qo1Var, objM11781R);
                    if (objMo5o != ap1.f1423i) {
                        mo913k(objMo5o);
                    }
                } catch (Throwable th2) {
                    x11.m11773J(qo1Var, objM11781R);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                if (th instanceof i92) {
                    th = ((i92) th).f14090i;
                }
                mo913k(yy4.m12758l(th));
            }
        }
    }

    /* JADX INFO: renamed from: r0 */
    public void mo2185r0(Object obj) {
    }

    /* JADX INFO: renamed from: q0 */
    public void mo2184q0(Throwable th, boolean z) {
    }
}
