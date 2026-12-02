package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ya2 {

    /* JADX INFO: renamed from: a */
    public final zo1 f41590a;

    /* JADX INFO: renamed from: b */
    public final z02 f41591b;

    /* JADX INFO: renamed from: c */
    public final se7 f41592c;

    /* JADX INFO: renamed from: d */
    public final w52 f41593d;

    /* JADX INFO: renamed from: e */
    public final mg8 f41594e;

    /* JADX INFO: renamed from: f */
    public final se7 f41595f;

    /* JADX INFO: renamed from: g */
    public t07 f41596g;

    /* JADX INFO: renamed from: h */
    public long f41597h;

    /* JADX INFO: renamed from: i */
    public xf8 f41598i;

    public ya2(zo1 zo1Var, z02 z02Var, se7 se7Var, w52 w52Var) {
        this.f41590a = zo1Var;
        this.f41591b = z02Var;
        this.f41592c = se7Var;
        this.f41593d = w52Var;
        mg8 mg8VarM51e = a25.m51e(null);
        this.f41594e = mg8VarM51e;
        this.f41595f = ni0.m7572t(mg8VarM51e);
        e65.m2776G(zo1Var, null, null, new C0045b4(this, null, (byte) 16), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: a */
    public final Object m12555a(nn1 nn1Var) {
        xa2 xa2Var;
        t07 t07Var;
        mg8 mg8Var = this.f41592c.f32186i;
        if (nn1Var instanceof xa2) {
            xa2Var = (xa2) nn1Var;
            int i = xa2Var.f40008o;
            if ((i & Integer.MIN_VALUE) != 0) {
                xa2Var.f40008o = i - Integer.MIN_VALUE;
            } else {
                xa2Var = new xa2(this, nn1Var);
            }
        } else {
            xa2Var = new xa2(this, nn1Var);
        }
        Object objMo37c = xa2Var.f40006m;
        int i2 = xa2Var.f40008o;
        sk5 sk5Var = sk5.f32500i;
        if (i2 == 0) {
            yy4.m12769w(objMo37c);
            t07 t07Var2 = (t07) mg8Var.getValue();
            if (t07Var2 != null) {
                t07 t07Var3 = nl8.m7654p0(t07Var2.f33184a) ? null : t07Var2;
                if (t07Var3 != null) {
                    xa2Var.f40005l = t07Var3;
                    xa2Var.f40008o = 1;
                    objMo37c = this.f41593d.mo37c(xa2Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objMo37c == ap1Var) {
                        return ap1Var;
                    }
                    t07Var = t07Var3;
                }
            }
            return new nq7(sk5Var);
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        t07Var = xa2Var.f40005l;
        yy4.m12769w(objMo37c);
        qq7 qq7Var = (qq7) objMo37c;
        qo1 qo1Var = xa2Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (!z14.m12812k(t07Var, mg8Var.getValue())) {
            return new nq7(sk5Var);
        }
        if (qq7Var instanceof pq7) {
            if (((Boolean) ((pq7) qq7Var).f27693a).booleanValue()) {
                m12557c();
                return qq7Var;
            }
            m12558d();
        }
        return qq7Var;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12556b(long j) {
        t07 t07Var;
        return this.f41597h == j && (t07Var = this.f41596g) != null && t07Var.equals(this.f41592c.f32186i.getValue());
    }

    /* JADX INFO: renamed from: c */
    public final void m12557c() {
        this.f41597h++;
        xf8 xf8Var = this.f41598i;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f41598i = null;
        this.f41596g = null;
        this.f41594e.m7180l(null);
    }

    /* JADX INFO: renamed from: d */
    public final void m12558d() {
        t07 t07Var = (t07) this.f41592c.f32186i.getValue();
        if (t07Var != null) {
            nn1 nn1Var = null;
            if (nl8.m7654p0(t07Var.f33184a)) {
                t07Var = null;
            }
            if (t07Var != null) {
                boolean zM12812k = z14.m12812k(this.f41596g, t07Var);
                mg8 mg8Var = this.f41594e;
                if (!zM12812k || mg8Var.getValue() == null) {
                    m12557c();
                    this.f41596g = t07Var;
                    za2 za2Var = new za2(null, null, true);
                    mg8Var.getClass();
                    mg8Var.m7181m(null, za2Var);
                    long j = this.f41597h;
                    xf8 xf8Var = this.f41598i;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    this.f41598i = e65.m2776G(this.f41590a, null, null, new C0121d5(this, j, nn1Var, (byte) 4), 3);
                }
            }
        }
    }
}
