package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y79 implements jg8 {

    /* JADX INFO: renamed from: i */
    public final l99 f41481i;

    /* JADX INFO: renamed from: j */
    public final ky5 f41482j;

    /* JADX INFO: renamed from: k */
    public final ky5 f41483k;

    /* JADX INFO: renamed from: l */
    public final ky5 f41484l;

    /* JADX INFO: renamed from: m */
    public o18 f41485m;

    /* JADX INFO: renamed from: n */
    public rq8 f41486n;

    /* JADX INFO: renamed from: o */
    public final ky5 f41487o;

    /* JADX INFO: renamed from: p */
    public final gy5 f41488p;

    /* JADX INFO: renamed from: q */
    public boolean f41489q;

    /* JADX INFO: renamed from: r */
    public final ky5 f41490r;

    /* JADX INFO: renamed from: s */
    public AbstractC0476mt f41491s;

    /* JADX INFO: renamed from: t */
    public final iy5 f41492t;

    /* JADX INFO: renamed from: u */
    public boolean f41493u;

    /* JADX INFO: renamed from: v */
    public final tf8 f41494v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ b89 f41495w;

    public y79(b89 b89Var, Object obj, AbstractC0476mt abstractC0476mt, l99 l99Var) {
        this.f41495w = b89Var;
        this.f41481i = l99Var;
        ky5 ky5VarM4847q = i15.m4847q(obj);
        this.f41482j = ky5VarM4847q;
        Object objMo37c = null;
        ky5 ky5VarM4847q2 = i15.m4847q(x11.m11775L(0.0f, 0.0f, null, 7));
        this.f41483k = ky5VarM4847q2;
        this.f41484l = i15.m4847q(new rq8((ev2) ky5VarM4847q2.getValue(), l99Var, obj, ky5VarM4847q.getValue(), abstractC0476mt));
        this.f41487o = i15.m4847q(Boolean.TRUE);
        this.f41488p = new gy5(-1.0f);
        this.f41490r = i15.m4847q(obj);
        this.f41491s = abstractC0476mt;
        this.f41492t = new iy5(m12496a().mo5902b());
        Float f = (Float) uk9.f35825a.get(l99Var);
        if (f != null) {
            float fFloatValue = f.floatValue();
            AbstractC0476mt abstractC0476mt2 = (AbstractC0476mt) l99Var.f19430a.mo37c(obj);
            int iMo5842b = abstractC0476mt2.mo5842b();
            for (int i = 0; i < iMo5842b; i++) {
                abstractC0476mt2.mo4705e(i, fFloatValue);
            }
            objMo37c = this.f41481i.f19431b.mo37c(abstractC0476mt2);
        }
        this.f41494v = x11.m11775L(0.0f, 0.0f, objMo37c, 3);
    }

    /* JADX INFO: renamed from: a */
    public final rq8 m12496a() {
        return (rq8) this.f41484l.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m12497c(long j) {
        if (this.f41488p.m4324h() == -1.0f) {
            this.f41493u = true;
            if (z14.m12812k(m12496a().f31017c, m12496a().f31018d)) {
                m12498e(m12496a().f31017c);
            } else {
                m12498e(m12496a().mo5905f(j));
                this.f41491s = m12496a().mo5904d(j);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m12498e(Object obj) {
        this.f41490r.setValue(obj);
    }

    /* JADX INFO: renamed from: f */
    public final void m12499f(Object obj, boolean z) {
        rq8 rq8Var = this.f41486n;
        Object obj2 = rq8Var != null ? rq8Var.f31017c : null;
        ky5 ky5Var = this.f41482j;
        boolean zM12812k = z14.m12812k(obj2, ky5Var.getValue());
        iy5 iy5Var = this.f41492t;
        ky5 ky5Var2 = this.f41484l;
        ev2 ev2Var = this.f41494v;
        if (zM12812k) {
            ky5Var2.setValue(new rq8(ev2Var, this.f41481i, obj, obj, this.f41491s.mo5843c()));
            this.f41489q = true;
            iy5Var.m5329i(m12496a().mo5902b());
            return;
        }
        ky5 ky5Var3 = this.f41483k;
        if (!z || this.f41493u || (((ev2) ky5Var3.getValue()) instanceof tf8)) {
            ev2Var = (ev2) ky5Var3.getValue();
        }
        b89 b89Var = this.f41495w;
        ky5Var2.setValue(new rq8(b89Var.m960e() <= 0 ? ev2Var : new bg8(ev2Var, b89Var.m960e()), this.f41481i, obj, ky5Var.getValue(), this.f41491s));
        iy5Var.m5329i(m12496a().mo5902b());
        this.f41489q = false;
        b89Var.m971p(true);
        if (b89Var.m963h()) {
            de8 de8Var = b89Var.f2283j;
            int size = de8Var.size();
            for (int i = 0; i < size; i++) {
                y79 y79Var = (y79) de8Var.get(i);
                y79Var.f41492t.m5328h();
                y79Var.m12497c(0L);
            }
            b89Var.m971p(false);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12500g(Object obj, Object obj2, ev2 ev2Var) {
        this.f41482j.setValue(obj2);
        this.f41483k.setValue(ev2Var);
        if (z14.m12812k(m12496a().f31018d, obj) && z14.m12812k(m12496a().f31017c, obj2)) {
            return;
        }
        m12499f(obj, false);
    }

    @Override // p000.jg8
    public final Object getValue() {
        return this.f41490r.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final void m12501h(Object obj, ev2 ev2Var, Object obj2, AbstractC0476mt abstractC0476mt) {
        Object value;
        if (this.f41489q) {
            rq8 rq8Var = this.f41486n;
            if (z14.m12812k(obj, rq8Var != null ? rq8Var.f31017c : null)) {
                return;
            }
        }
        ky5 ky5Var = this.f41482j;
        boolean zM12812k = z14.m12812k(ky5Var.getValue(), obj);
        gy5 gy5Var = this.f41488p;
        if (zM12812k && gy5Var.m4324h() == -1.0f && (obj2 == null || obj2.equals(m12496a().f31018d))) {
            return;
        }
        ky5Var.setValue(obj);
        this.f41483k.setValue(ev2Var);
        if (obj2 == null) {
            value = gy5Var.m4324h() == -3.0f ? obj : this.f41490r.getValue();
        } else {
            value = obj2;
        }
        if (obj2 != null) {
            m12498e(value);
            if (abstractC0476mt != null) {
                this.f41491s = abstractC0476mt;
            }
        }
        ky5 ky5Var2 = this.f41487o;
        m12499f(value, !((Boolean) ky5Var2.getValue()).booleanValue());
        ky5Var2.setValue(Boolean.valueOf(gy5Var.m4324h() == -3.0f));
        if (gy5Var.m4324h() >= 0.0f) {
            m12498e(m12496a().mo5905f((long) (gy5Var.m4324h() * m12496a().mo5902b())));
        } else if (gy5Var.m4324h() == -3.0f) {
            m12498e(obj);
        }
        this.f41489q = false;
        gy5Var.m4325i(-1.0f);
    }

    public final String toString() {
        return "current value: " + this.f41490r.getValue() + ", target: " + this.f41482j.getValue() + ", spec: " + ((ev2) this.f41483k.getValue());
    }
}
