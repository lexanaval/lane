package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class su7 extends pn1 implements fx2 {

    /* JADX INFO: renamed from: l */
    public final fx2 f32894l;

    /* JADX INFO: renamed from: m */
    public final qo1 f32895m;

    /* JADX INFO: renamed from: n */
    public final int f32896n;

    /* JADX INFO: renamed from: o */
    public qo1 f32897o;

    /* JADX INFO: renamed from: p */
    public nn1 f32898p;

    public su7(fx2 fx2Var, qo1 qo1Var) {
        super(nf1.f23743k, tn2.f34412i);
        this.f32894l = fx2Var;
        this.f32895m = qo1Var;
        this.f32896n = ((Number) qo1Var.mo90y(new ff6((byte) 24), 0)).intValue();
    }

    @Override // p000.ev0, p000.bp1
    /* JADX INFO: renamed from: e */
    public final bp1 mo1232e() {
        nn1 nn1Var = this.f32898p;
        if (nn1Var instanceof bp1) {
            return (bp1) nn1Var;
        }
        return null;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        try {
            Object objM9931y = m9931y(nn1Var, obj);
            return objM9931y == ap1.f1423i ? objM9931y : dc9.f5870a;
        } catch (Throwable th) {
            this.f32897o = new fb2(nn1Var.mo914q(), th);
            throw th;
        }
    }

    @Override // p000.pn1, p000.nn1
    /* JADX INFO: renamed from: q */
    public final qo1 mo914q() {
        qo1 qo1Var = this.f32897o;
        return qo1Var == null ? tn2.f34412i : qo1Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: v */
    public final StackTraceElement mo3171v() {
        return null;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Throwable thM9410a = rq7.m9410a(obj);
        if (thM9410a != null) {
            this.f32897o = new fb2(mo914q(), thM9410a);
        }
        nn1 nn1Var = this.f32898p;
        if (nn1Var != null) {
            nn1Var.mo913k(obj);
        }
        return ap1.f1423i;
    }

    /* JADX INFO: renamed from: y */
    public final Object m9931y(nn1 nn1Var, Object obj) {
        qo1 qo1VarMo914q = nn1Var.mo914q();
        b04.m782t(qo1VarMo914q);
        qo1 qo1Var = this.f32897o;
        if (qo1Var != qo1VarMo914q) {
            if (qo1Var instanceof fb2) {
                throw new IllegalStateException(ol8.m8084J("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((fb2) qo1Var).f9144j + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) qo1VarMo914q.mo90y(new pt3((Object) this, (byte) 20), 0)).intValue() != this.f32896n) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f32895m + ",\n\t\tbut emission happened in " + qo1VarMo914q + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f32897o = qo1VarMo914q;
        }
        this.f32898p = nn1Var;
        n83 n83Var = uu7.f36151a;
        fx2 fx2Var = this.f32894l;
        fx2Var.getClass();
        Object objMo25g = n83Var.mo25g(fx2Var, obj, this);
        if (!z14.m12812k(objMo25g, ap1.f1423i)) {
            this.f32898p = null;
        }
        return objMo25g;
    }
}
