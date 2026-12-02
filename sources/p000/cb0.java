package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cb0 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final fa0 f3998b;

    /* JADX INFO: renamed from: c */
    public final w52 f3999c;

    /* JADX INFO: renamed from: d */
    public final se7 f4000d;

    /* JADX INFO: renamed from: e */
    public final se7 f4001e;

    /* JADX INFO: renamed from: f */
    public final f11 f4002f;

    /* JADX INFO: renamed from: g */
    public final ux2 f4003g;

    /* JADX INFO: renamed from: h */
    public final mg8 f4004h;

    /* JADX INFO: renamed from: i */
    public final se7 f4005i;

    /* JADX INFO: renamed from: j */
    public final mg8 f4006j;

    /* JADX INFO: renamed from: k */
    public final se7 f4007k;

    /* JADX INFO: renamed from: l */
    public w73 f4008l;

    /* JADX INFO: renamed from: m */
    public long f4009m;

    /* JADX INFO: renamed from: n */
    public za0 f4010n;

    /* JADX INFO: renamed from: o */
    public xf8 f4011o;

    /* JADX INFO: renamed from: p */
    public t90 f4012p;

    public cb0(fa0 fa0Var, w52 w52Var, se7 se7Var) {
        this.f3998b = fa0Var;
        this.f3999c = w52Var;
        this.f4000d = se7Var;
        this.f4001e = fa0Var.f9060e;
        nn1 nn1Var = null;
        f11 f11VarM3814c = fy5.m3814c(-2, 6, null);
        this.f4002f = f11VarM3814c;
        this.f4003g = new ux2(vv6.m11111B(f11VarM3814c), new C0905yd(this, nn1Var, (byte) 4), (byte) 1);
        mg8 mg8VarM51e = a25.m51e(null);
        this.f4004h = mg8VarM51e;
        this.f4005i = ni0.m7572t(mg8VarM51e);
        mg8 mg8VarM51e2 = a25.m51e(Boolean.FALSE);
        this.f4006j = mg8VarM51e2;
        this.f4007k = ni0.m7572t(mg8VarM51e2);
        e65.m2776G(r00.m9066R(this), null, null, new ya0(this, nn1Var, (byte) 0), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        xf8 xf8Var = this.f4011o;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f4002f.mo3252c(null);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m1651t(t90 t90Var) {
        t90Var.getClass();
        za0 za0Var = this.f4010n;
        return za0Var != null && za0Var.f43063b == t90Var.f33569b && z14.m12812k(this.f4000d.f32186i.getValue(), t90Var.f33568a);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m1652u(za0 za0Var) {
        return z14.m12812k(this.f4010n, za0Var) && z14.m12812k(this.f4000d.f32186i.getValue(), za0Var.f43062a);
    }

    /* JADX INFO: renamed from: v */
    public final void m1653v() {
        this.f4009m++;
        xf8 xf8Var = this.f4011o;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f4011o = null;
        this.f4010n = null;
        this.f4012p = null;
        this.f4008l = null;
        this.f4004h.m7180l(null);
        Boolean bool = Boolean.FALSE;
        mg8 mg8Var = this.f4006j;
        mg8Var.getClass();
        mg8Var.m7181m(null, bool);
        while (!(this.f4002f.mo3264o() instanceof f81)) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: w */
    public final Object m1654w(za0 za0Var, w73 w73Var, y73 y73Var, pn1 pn1Var) {
        ab0 ab0Var;
        if (pn1Var instanceof ab0) {
            ab0Var = (ab0) pn1Var;
            int i = ab0Var.f451p;
            if ((i & Integer.MIN_VALUE) != 0) {
                ab0Var.f451p = i - Integer.MIN_VALUE;
            } else {
                ab0Var = new ab0(this, pn1Var);
            }
        } else {
            ab0Var = new ab0(this, pn1Var);
        }
        qo1 qo1Var = ab0Var.f27540j;
        Object objMo37c = ab0Var.f449n;
        int i2 = ab0Var.f451p;
        dc9 dc9Var = dc9.f5870a;
        if (i2 == 0) {
            yy4.m12769w(objMo37c);
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (m1652u(za0Var)) {
                ab0Var.f447l = za0Var;
                ab0Var.f448m = w73Var;
                ab0Var.f451p = 1;
                objMo37c = y73Var.mo37c(ab0Var);
                Object obj = ap1.f1423i;
                if (objMo37c == obj) {
                    return obj;
                }
            }
            return dc9Var;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        w73Var = ab0Var.f448m;
        za0Var = ab0Var.f447l;
        yy4.m12769w(objMo37c);
        qq7 qq7Var = (qq7) objMo37c;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (m1652u(za0Var)) {
            this.f4008l = qq7Var instanceof nq7 ? w73Var : null;
        }
        return dc9Var;
    }

    /* JADX INFO: renamed from: x */
    public final void m1655x(mc5 mc5Var) {
        t07 t07Var = (t07) this.f4000d.f32186i.getValue();
        m1653v();
        za0 za0Var = new za0(this.f4009m, t07Var);
        this.f4010n = za0Var;
        this.f4011o = e65.m2776G(r00.m9066R(this), null, null, new C0594q(this, za0Var, mc5Var, null, (byte) 13), 3);
    }

    /* JADX INFO: renamed from: y */
    public final void m1656y(db0 db0Var, r90 r90Var) {
        t90 t90Var;
        boolean z = (r90Var == null || r90Var == r90.f30159i) ? false : true;
        if (z && (t90Var = this.f4012p) != null && m1651t(t90Var)) {
            return;
        }
        t07 t07Var = (t07) this.f4000d.f32186i.getValue();
        if (z && t07Var == null) {
            return;
        }
        m1653v();
        boolean z2 = z;
        za0 za0Var = new za0(this.f4009m, t07Var);
        this.f4010n = za0Var;
        C0053bc c0053bc = new C0053bc((Object) this, (Object) db0Var, (Object) r90Var, (byte) 11);
        if (!z2) {
            this.f4011o = e65.m2776G(r00.m9066R(this), null, null, new C0280hh((Object) this, (Object) za0Var, (Object) c0053bc, (Object) db0Var, (Object) r90Var, (nn1) null, (byte) 4), 3);
            return;
        }
        Boolean bool = Boolean.TRUE;
        mg8 mg8Var = this.f4006j;
        mg8Var.getClass();
        mg8Var.m7181m(null, bool);
        this.f4011o = e65.m2776G(r00.m9066R(this), null, null, new C0349je(this, za0Var, c0053bc, t07Var, db0Var, r90Var, null, (byte) 1), 3);
    }
}
