package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v18 extends iv0 {

    /* JADX INFO: renamed from: A */
    public static final C0292ht f36408A = new C0292ht(0.0f);

    /* JADX INFO: renamed from: B */
    public static final C0292ht f36409B = new C0292ht(1.0f);

    /* JADX INFO: renamed from: j */
    public final ky5 f36410j;

    /* JADX INFO: renamed from: k */
    public final ky5 f36411k;

    /* JADX INFO: renamed from: l */
    public Object f36412l;

    /* JADX INFO: renamed from: m */
    public b89 f36413m;

    /* JADX INFO: renamed from: n */
    public long f36414n;

    /* JADX INFO: renamed from: o */
    public final mw7 f36415o;

    /* JADX INFO: renamed from: p */
    public he8 f36416p;

    /* JADX INFO: renamed from: q */
    public final gy5 f36417q;

    /* JADX INFO: renamed from: r */
    public t61 f36418r;

    /* JADX INFO: renamed from: s */
    public final xf5 f36419s;

    /* JADX INFO: renamed from: t */
    public final uf5 f36420t;

    /* JADX INFO: renamed from: u */
    public long f36421u;

    /* JADX INFO: renamed from: v */
    public final pe5 f36422v;

    /* JADX INFO: renamed from: w */
    public o18 f36423w;

    /* JADX INFO: renamed from: x */
    public final n18 f36424x;

    /* JADX INFO: renamed from: y */
    public float f36425y;

    /* JADX INFO: renamed from: z */
    public final n18 f36426z;

    /* JADX WARN: Type inference failed for: r3v6, types: [n18] */
    /* JADX WARN: Type inference failed for: r3v7, types: [n18] */
    public v18(bi5 bi5Var) {
        super((byte) 7);
        this.f36410j = i15.m4847q(bi5Var);
        this.f36411k = i15.m4847q(bi5Var);
        this.f36412l = bi5Var;
        this.f36415o = new mw7(this, (byte) 3);
        this.f36417q = new gy5(0.0f);
        this.f36419s = new xf5();
        this.f36420t = new uf5();
        this.f36421u = Long.MIN_VALUE;
        this.f36422v = new pe5();
        final byte b = 0;
        this.f36424x = new y73(this) { // from class: n18

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ v18 f23123j;

            {
                this.f23123j = this;
            }

            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                byte b2 = b;
                dc9 dc9Var = dc9.f5870a;
                v18 v18Var = this.f23123j;
                long jLongValue = ((Long) obj).longValue();
                switch (b2) {
                    case 0:
                        v18Var.f36421u = jLongValue;
                        break;
                    default:
                        long j = jLongValue - v18Var.f36421u;
                        v18Var.f36421u = jLongValue;
                        long jM5436D = j15.m5436D(j / ((double) v18Var.f36425y));
                        pe5 pe5Var = v18Var.f36422v;
                        if (pe5Var.m8402j()) {
                            Object[] objArr = pe5Var.f27193a;
                            int i = pe5Var.f27194b;
                            int i2 = 0;
                            for (int i3 = 0; i3 < i; i3++) {
                                o18 o18Var = (o18) objArr[i3];
                                v18.m10916J1(o18Var, jM5436D);
                                o18Var.f24685c = true;
                            }
                            b89 b89Var = v18Var.f36413m;
                            if (b89Var != null) {
                                b89Var.m972q();
                            }
                            int i4 = pe5Var.f27194b;
                            Object[] objArr2 = pe5Var.f27193a;
                            s04 s04VarM7740D = nv4.m7740D(0, i4);
                            int i5 = s04VarM7740D.f28185i;
                            int i6 = s04VarM7740D.f28186j;
                            if (i5 <= i6) {
                                while (true) {
                                    objArr2[i5 - i2] = objArr2[i5];
                                    if (((o18) objArr2[i5]).f24685c) {
                                        i2++;
                                    }
                                    if (i5 != i6) {
                                        i5++;
                                    }
                                }
                            }
                            r00.m9052D(i4 - i2, i4, null, objArr2);
                            pe5Var.f27194b -= i2;
                        }
                        o18 o18Var2 = v18Var.f36423w;
                        if (o18Var2 != null) {
                            o18Var2.f24689g = v18Var.f36414n;
                            v18.m10916J1(o18Var2, jM5436D);
                            v18Var.m10923N1(o18Var2.f24686d);
                            if (o18Var2.f24686d == 1.0f) {
                                v18Var.f36423w = null;
                            }
                            v18Var.m10922M1();
                        }
                        break;
                }
                return dc9Var;
            }
        };
        final byte b2 = 1;
        this.f36426z = new y73(this) { // from class: n18

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ v18 f23123j;

            {
                this.f23123j = this;
            }

            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                byte b3 = b2;
                dc9 dc9Var = dc9.f5870a;
                v18 v18Var = this.f23123j;
                long jLongValue = ((Long) obj).longValue();
                switch (b3) {
                    case 0:
                        v18Var.f36421u = jLongValue;
                        break;
                    default:
                        long j = jLongValue - v18Var.f36421u;
                        v18Var.f36421u = jLongValue;
                        long jM5436D = j15.m5436D(j / ((double) v18Var.f36425y));
                        pe5 pe5Var = v18Var.f36422v;
                        if (pe5Var.m8402j()) {
                            Object[] objArr = pe5Var.f27193a;
                            int i = pe5Var.f27194b;
                            int i2 = 0;
                            for (int i3 = 0; i3 < i; i3++) {
                                o18 o18Var = (o18) objArr[i3];
                                v18.m10916J1(o18Var, jM5436D);
                                o18Var.f24685c = true;
                            }
                            b89 b89Var = v18Var.f36413m;
                            if (b89Var != null) {
                                b89Var.m972q();
                            }
                            int i4 = pe5Var.f27194b;
                            Object[] objArr2 = pe5Var.f27193a;
                            s04 s04VarM7740D = nv4.m7740D(0, i4);
                            int i5 = s04VarM7740D.f28185i;
                            int i6 = s04VarM7740D.f28186j;
                            if (i5 <= i6) {
                                while (true) {
                                    objArr2[i5 - i2] = objArr2[i5];
                                    if (((o18) objArr2[i5]).f24685c) {
                                        i2++;
                                    }
                                    if (i5 != i6) {
                                        i5++;
                                    }
                                }
                            }
                            r00.m9052D(i4 - i2, i4, null, objArr2);
                            pe5Var.f27194b -= i2;
                        }
                        o18 o18Var2 = v18Var.f36423w;
                        if (o18Var2 != null) {
                            o18Var2.f24689g = v18Var.f36414n;
                            v18.m10916J1(o18Var2, jM5436D);
                            v18Var.m10923N1(o18Var2.f24686d);
                            if (o18Var2.f24686d == 1.0f) {
                                v18Var.f36423w = null;
                            }
                            v18Var.m10922M1();
                        }
                        break;
                }
                return dc9Var;
            }
        };
    }

    /* JADX INFO: renamed from: J1 */
    public static void m10916J1(o18 o18Var, long j) {
        long j2 = o18Var.f24683a + j;
        o18Var.f24683a = j2;
        long j3 = o18Var.f24690h;
        if (j2 >= j3) {
            o18Var.f24686d = 1.0f;
            return;
        }
        oi9 oi9Var = o18Var.f24684b;
        C0292ht c0292ht = o18Var.f24687e;
        if (oi9Var == null) {
            float f = j2 / j3;
            o18Var.f24686d = (f * 1.0f) + ((1.0f - f) * c0292ht.mo4703a(0));
            return;
        }
        C0292ht c0292ht2 = o18Var.f24688f;
        if (c0292ht2 == null) {
            c0292ht2 = f36408A;
        }
        o18Var.f24686d = nv4.m7751j(((C0292ht) oi9Var.mo1730u(j2, c0292ht, f36409B, c0292ht2)).mo4703a(0), 0.0f, 1.0f);
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: C1 */
    public final void mo5280C1(b89 b89Var) {
        b89 b89Var2 = this.f36413m;
        if (b89Var2 != null && !b89Var.equals(b89Var2)) {
            av6.m646b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.f36413m + ", new instance: " + b89Var);
        }
        this.f36413m = b89Var;
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: D1 */
    public final void mo5281D1() {
        this.f36413m = null;
        he8 he8Var = this.f36416p;
        if (he8Var != null) {
            he8Var.m4493b(this);
        }
    }

    /* JADX INFO: renamed from: G1 */
    public final Object m10917G1(pn1 pn1Var) {
        float fM1995B = cp4.m1995B(pn1Var.mo914q());
        dc9 dc9Var = dc9.f5870a;
        if (fM1995B <= 0.0f) {
            m10918H1();
            return dc9Var;
        }
        this.f36425y = fM1995B;
        Object objM10356a = rq4.m9396n(pn1Var.mo914q()).m10356a(pn1Var, this.f36426z);
        return objM10356a == ap1.f1423i ? objM10356a : dc9Var;
    }

    /* JADX INFO: renamed from: H1 */
    public final void m10918H1() {
        b89 b89Var = this.f36413m;
        if (b89Var != null) {
            b89Var.m958c();
        }
        this.f36422v.m8396d();
        if (this.f36423w != null) {
            this.f36423w = null;
            m10923N1(1.0f);
            m10922M1();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005b  */
    /* JADX INFO: renamed from: I1 */
    public final void m10919I1() {
        b89 b89Var = this.f36413m;
        if (b89Var == null) {
            return;
        }
        o18 o18Var = this.f36423w;
        if (o18Var == null) {
            if (this.f36414n > 0) {
                gy5 gy5Var = this.f36417q;
                if (gy5Var.m4324h() == 1.0f || z14.m12812k(this.f36411k.getValue(), this.f36410j.getValue())) {
                    o18Var = null;
                } else {
                    o18 o18Var2 = new o18();
                    o18Var2.f24686d = gy5Var.m4324h();
                    long j = this.f36414n;
                    o18Var2.f24689g = j;
                    o18Var2.f24690h = j15.m5436D((1.0d - ((double) gy5Var.m4324h())) * j);
                    o18Var2.f24687e.mo4705e(0, gy5Var.m4324h());
                    o18Var = o18Var2;
                }
            } else {
                o18Var = null;
            }
        }
        if (o18Var != null) {
            o18Var.f24689g = this.f36414n;
            this.f36422v.m8393a(o18Var);
            b89Var.m969n(o18Var);
        }
        this.f36423w = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: K1 */
    public final Object m10920K1(pn1 pn1Var) {
        q18 q18Var;
        if (pn1Var instanceof q18) {
            q18Var = (q18) pn1Var;
            int i = q18Var.f28233n;
            if ((i & Integer.MIN_VALUE) != 0) {
                q18Var.f28233n = i - Integer.MIN_VALUE;
            } else {
                q18Var = new q18(this, pn1Var);
            }
        } else {
            q18Var = new q18(this, pn1Var);
        }
        qo1 qo1Var = q18Var.f27540j;
        Object obj = q18Var.f28231l;
        int i2 = q18Var.f28233n;
        pe5 pe5Var = this.f36422v;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (pe5Var.m8401i() && this.f36423w == null) {
                return dc9Var;
            }
            qo1Var.getClass();
            if (cp4.m1995B(qo1Var) == 0.0f) {
                m10918H1();
                this.f36421u = Long.MIN_VALUE;
                return dc9Var;
            }
            if (this.f36421u == Long.MIN_VALUE) {
                q18Var.f28233n = 1;
                qo1Var.getClass();
                if (rq4.m9396n(qo1Var).m10356a(q18Var, this.f36424x) != obj2) {
                }
            }
            return obj2;
        }
        if (i2 != 1 && i2 != 2) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        do {
            if (!pe5Var.m8402j() && this.f36423w == null) {
                this.f36421u = Long.MIN_VALUE;
                return dc9Var;
            }
            q18Var.f28233n = 2;
        } while (m10917G1(q18Var) != obj2);
        return obj2;
    }

    /* JADX INFO: renamed from: L1 */
    public final Object m10921L1(float f, Object obj, zo8 zo8Var) {
        if (0.0f > f || f > 1.0f) {
            av6.m645a("Expecting fraction between 0 and 1. Got " + f);
        }
        b89 b89Var = this.f36413m;
        if (b89Var != null) {
            Object objM10712a = uf5.m10712a(this.f36420t, new s18(obj, this.f36410j.getValue(), this, b89Var, f, null), zo8Var);
            if (objM10712a == ap1.f1423i) {
                return objM10712a;
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: M1 */
    public final void m10922M1() {
        b89 b89Var = this.f36413m;
        if (b89Var == null) {
            return;
        }
        b89Var.m968m(j15.m5436D(((double) this.f36417q.m4324h()) * ((Number) b89Var.f2286m.getValue()).longValue()));
    }

    /* JADX INFO: renamed from: N1 */
    public final void m10923N1(float f) {
        this.f36417q.m4325i(f);
    }

    /* JADX INFO: renamed from: O1 */
    public final void m10924O1(he8 he8Var) {
        C0161e9 c0161e9;
        if (z14.m12812k(this.f36416p, he8Var)) {
            return;
        }
        he8 he8Var2 = this.f36416p;
        if (he8Var2 != null) {
            he8Var2.m4493b(this);
        }
        he8 he8Var3 = this.f36416p;
        if (he8Var3 != null && (c0161e9 = he8Var3.f12638h) != null) {
            c0161e9.m2865m();
        }
        this.f36416p = he8Var;
        if (he8Var != null) {
            he8Var.m4496e();
        }
        he8 he8Var4 = this.f36416p;
        if (he8Var4 != null) {
            he8Var4.m4495d(this.f36415o, l14.f18904B, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: P1 */
    public final Object m10925P1(pn1 pn1Var) {
        t18 t18Var;
        Object value;
        Object obj;
        if (pn1Var instanceof t18) {
            t18Var = (t18) pn1Var;
            int i = t18Var.f33256o;
            if ((i & Integer.MIN_VALUE) != 0) {
                t18Var.f33256o = i - Integer.MIN_VALUE;
            } else {
                t18Var = new t18(this, pn1Var);
            }
        } else {
            t18Var = new t18(this, pn1Var);
        }
        Object obj2 = t18Var.f33254m;
        int i2 = t18Var.f33256o;
        xf5 xf5Var = this.f36419s;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj2);
            value = this.f36410j.getValue();
            t18Var.f33253l = value;
            t18Var.f33256o = 1;
            if (xf5Var.mo11012f(t18Var) != ap1Var) {
            }
            return ap1Var;
        }
        if (i2 == 1) {
            Object obj3 = t18Var.f33253l;
            yy4.m12769w(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = t18Var.f33253l;
            yy4.m12769w(obj2);
        }
        if (z14.m12812k(obj2, obj)) {
            return dc9.f5870a;
        }
        this.f36421u = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
        t18Var.f33253l = value;
        t18Var.f33256o = 2;
        t61 t61Var = new t61(1, iz1.m5335C(t18Var));
        t61Var.m10088v();
        this.f36418r = t61Var;
        xf5Var.mo11013g(null);
        Object objM10086t = t61Var.m10086t();
        if (objM10086t != ap1Var) {
            obj = value;
            obj2 = objM10086t;
            if (z14.m12812k(obj2, obj)) {
                return dc9.f5870a;
            }
            this.f36421u = Long.MIN_VALUE;
            throw new CancellationException("targetState while waiting for composition");
        }
        return ap1Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x0083, please report this as an issue */
    /* JADX INFO: renamed from: Q1 */
    public final Object m10926Q1(pn1 pn1Var) {
        u18 u18Var;
        Object value;
        Object obj;
        if (pn1Var instanceof u18) {
            u18Var = (u18) pn1Var;
            int i = u18Var.f34974o;
            if ((i & Integer.MIN_VALUE) != 0) {
                u18Var.f34974o = i - Integer.MIN_VALUE;
            } else {
                u18Var = new u18(this, pn1Var);
            }
        } else {
            u18Var = new u18(this, pn1Var);
        }
        Object obj2 = u18Var.f34972m;
        int i2 = u18Var.f34974o;
        xf5 xf5Var = this.f36419s;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj2);
            value = this.f36410j.getValue();
            u18Var.f34971l = value;
            u18Var.f34974o = 1;
            if (xf5Var.mo11012f(u18Var) != ap1Var) {
            }
            return ap1Var;
        }
        if (i2 == 1) {
            Object obj3 = u18Var.f34971l;
            yy4.m12769w(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = u18Var.f34971l;
            yy4.m12769w(obj2);
        }
        if (!z14.m12812k(obj2, obj)) {
            this.f36421u = Long.MIN_VALUE;
            throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
        }
        return dc9.f5870a;
        if (!z14.m12812k(value, this.f36412l)) {
            u18Var.f34971l = value;
            u18Var.f34974o = 2;
            t61 t61Var = new t61(1, iz1.m5335C(u18Var));
            t61Var.m10088v();
            this.f36418r = t61Var;
            xf5Var.mo11013g(null);
            Object objM10086t = t61Var.m10086t();
            if (objM10086t != ap1Var) {
                obj = value;
                obj2 = objM10086t;
                if (!z14.m12812k(obj2, obj)) {
                    this.f36421u = Long.MIN_VALUE;
                    throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
                }
            }
            return ap1Var;
        }
        xf5Var.mo11013g(null);
        return dc9.f5870a;
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: h1 */
    public final Object mo5295h1() {
        return this.f36411k.getValue();
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: l1 */
    public final Object mo5300l1() {
        return this.f36410j.getValue();
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: z1 */
    public final void mo5314z1(Object obj) {
        this.f36411k.setValue(obj);
    }
}
