package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wt4 {

    /* JADX INFO: renamed from: a */
    public static final long f39272a = jo7.m5801h(4279637012L);

    /* JADX INFO: renamed from: b */
    public static final long f39273b = jo7.m5801h(4294914884L);

    /* JADX INFO: renamed from: c */
    public static final long f39274c = jo7.m5801h(4288716703L);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f39275d = 0;

    static {
        jo7.m5801h(4281544752L);
    }

    /* JADX INFO: renamed from: a */
    public static final void m11674a(final String str, final ae2 ae2Var, final ob5 ob5Var, final boolean z, final w73 w73Var, k93 k93Var, final int i) {
        w73 w73Var2;
        str.getClass();
        ae2Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(1953170589);
        int i2 = (k93Var.m6070f(str) ? 4 : 2) | i | (k93Var.m6070f(ae2Var) ? 32 : 16) | (k93Var.m6070f(ob5Var) ? 256 : 128) | (k93Var.m6072g(z) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            w73Var2 = w73Var;
            i2 |= k93Var.m6074h(w73Var2) ? 16384 : 8192;
        } else {
            w73Var2 = w73Var;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(ob5Var, 1.0f), 62.0f);
            mt7 mt7VarM8135a = ot7.m8135a(35);
            long j = bc1.f2451e;
            wy0 wy0VarM764b = b04.m764b(1.0f, bc1.m1005c(0.1f, j));
            iw5 iw5Var = h21.f12063a;
            long j2 = bc1.f2454h;
            long j3 = bc1.f2455i;
            nc1 nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
            g21 g21Var = nc1Var.f23582X;
            if (g21Var == null) {
                long j4 = bc1.f2454h;
                g21Var = new g21(j4, pc1.m8381b(nc1Var, AbstractC0021ak.f914C), j4, bc1.m1005c(AbstractC0021ak.f913B, pc1.m8381b(nc1Var, AbstractC0021ak.f912A)));
                nc1Var.f23582X = g21Var;
            }
            o99.m7861g(w73Var2, ob5VarM7964h, z, mt7VarM8135a, g21Var.m3911a(j2, j, j3, j3), wy0VarM764b, null, e72.m2831y(-607442965, new C0821w3(ae2Var, str, (byte) 17), k93Var), k93Var, ((i2 >> 12) & 14) | 806879232 | ((i2 >> 3) & 896));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: vt4
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    wt4.m11674a(str, ae2Var, ob5Var, z, w73Var, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m11675b(cu4 cu4Var, boolean z, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, k93 k93Var, int i) {
        int i2;
        k93 k93Var2;
        int i3;
        float f;
        lb5 lb5Var;
        cu4 cu4Var2;
        lb5 lb5Var2;
        long j;
        k93 k93Var3;
        boolean z2;
        k93 k93Var4 = k93Var;
        cu4Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        k93Var4.m6067d0(-1456176869);
        if ((i & 6) == 0) {
            i2 = (k93Var4.m6070f(cu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var4.m6072g(false) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var4.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var4.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var4.m6074h(w73Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var4.m6074h(w73Var3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var4.m6074h(w73Var4) ? 1048576 : 524288;
        }
        int i4 = i2;
        if (k93Var4.m6053T(i4 & 1, (i4 & 599187) != 599186)) {
            Object objM6051Q = k93Var4.m6051Q();
            Object obj = ti1.f33974a;
            Object obj2 = objM6051Q;
            if (objM6051Q == obj) {
                Object objM4847q = i15.m4847q(Boolean.FALSE);
                k93Var4.m6083l0(objM4847q);
                obj2 = objM4847q;
            }
            ef5 ef5Var = (ef5) obj2;
            Object objM6051Q2 = k93Var4.m6051Q();
            Object obj3 = objM6051Q2;
            if (objM6051Q2 == obj) {
                Object v10Var = new v10(ef5Var, null, (byte) 2);
                k93Var4.m6083l0(v10Var);
                obj3 = v10Var;
            }
            ni0.m7556k((m83) obj3, k93Var4, dc9.f5870a);
            by3 by3VarM5806m = jo7.m5806m(jo7.m5787J("infinite", k93Var4, 0), 1.0f, 1.05f, x11.m11767B(x11.m11780Q(8000, 0, af2.f689a, 2), an7.f1113j, 0L, 4), "bgScale", k93Var, 29112, 0);
            float f2 = ((Boolean) ef5Var.getValue()).booleanValue() ? 1.0f : 0.0f;
            ot1 ot1Var = af2.f690b;
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(f2, x11.m11780Q(1500, 0, ot1Var, 2), "bgAlpha", k93Var, 3072, 20);
            jg8 jg8VarM8873b2 = AbstractC0622qr.m8873b(((Boolean) ef5Var.getValue()).booleanValue() ? 1.0f : 0.0f, x11.m11779P(100, ot1Var), "headerAlpha", k93Var, 3072, 20);
            jg8 jg8VarM8872a = AbstractC0622qr.m8872a(((Boolean) ef5Var.getValue()).booleanValue() ? 0.0f : 30.0f, x11.m11779P(100, ot1Var), "headerOffset", k93Var, 384, 8);
            jg8 jg8VarM8873b3 = AbstractC0622qr.m8873b(((Boolean) ef5Var.getValue()).booleanValue() ? 1.0f : 0.0f, x11.m11779P(250, ot1Var), "btn1Alpha", k93Var, 3072, 20);
            jg8 jg8VarM8872a2 = AbstractC0622qr.m8872a(((Boolean) ef5Var.getValue()).booleanValue() ? 0.0f : 30.0f, x11.m11779P(250, ot1Var), "btn1Offset", k93Var, 384, 8);
            jg8 jg8VarM8873b4 = AbstractC0622qr.m8873b(((Boolean) ef5Var.getValue()).booleanValue() ? 1.0f : 0.0f, x11.m11779P(350, ot1Var), "btn2Alpha", k93Var, 3072, 20);
            jg8 jg8VarM8872a3 = AbstractC0622qr.m8872a(((Boolean) ef5Var.getValue()).booleanValue() ? 0.0f : 30.0f, x11.m11779P(350, ot1Var), "btn2Offset", k93Var, 384, 8);
            jg8 jg8VarM8873b5 = AbstractC0622qr.m8873b(((Boolean) ef5Var.getValue()).booleanValue() ? 1.0f : 0.0f, x11.m11779P(500, ot1Var), "footerAlpha", k93Var, 3072, 20);
            lb5 lb5Var3 = lb5.f19503i;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7960d(lb5Var3, 1.0f), f39272a, e65.f7205r);
            mx0 mx0Var = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM11969p);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z3 = k93Var.f17469S;
            w73 w73Var5 = te4.f33812a0;
            if (z3) {
                k93Var.m6080k(w73Var5);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            uz0 uz0Var = uz0.f36301a;
            ob5 ob5VarM7970n = ob8.m7970n(bz4.m1404r(v15.m10875G(jo7.m5783F(uz0Var.m10834b(lb5Var3, mx0Var), -150.0f, -150.0f), 30.0f), 1.8f, 1.5f), 400.0f);
            bc1 bc1Var = new bc1(jo7.m5799f(266214171));
            long j2 = bc1.f2454h;
            qz0.m9034a(C0863x8.m11968o(ob5VarM7970n, C0958zt.m13105B(zl5.m13005E(bc1Var, new bc1(j2)), 0L, 0.0f, 14), null, 6), k93Var, 0);
            qz0.m9034a(C0863x8.m11968o(ob8.m7970n(bz4.m1404r(v15.m10875G(jo7.m5783F(uz0Var.m10834b(lb5Var3, mx0Var), -150.0f, -150.0f), 30.0f), 1.8f, 1.5f), 400.0f), C0958zt.m13105B(zl5.m13005E(new bc1(jo7.m5799f(266214171)), new bc1(j2)), 0L, 0.0f, 14), null, 6), k93Var, 0);
            mx0 mx0Var2 = fv7.f10113r;
            qz0.m9034a(C0863x8.m11968o(ob8.m7970n(bz4.m1404r(v15.m10875G(jo7.m5783F(uz0Var.m10834b(lb5Var3, mx0Var2), 100.0f, 150.0f), 30.0f), 1.3f, 1.5f), 400.0f), C0958zt.m13105B(zl5.m13005E(new bc1(jo7.m5799f(268417208)), new bc1(j2)), 0L, 0.0f, 14), null, 6), k93Var, 0);
            qz0.m9034a(C0863x8.m11968o(ob8.m7970n(bz4.m1404r(v15.m10875G(jo7.m5783F(uz0Var.m10834b(lb5Var3, mx0Var2), 100.0f, 150.0f), 30.0f), 1.9f, 1.5f), 400.0f), C0958zt.m13105B(zl5.m13005E(new bc1(jo7.m5799f(268417208)), new bc1(j2)), 0L, 0.0f, 14), null, 6), k93Var, 0);
            lx5 lx5VarM4698b = hr3.m4698b((ae2) ud2.f35479u.getValue(), k93Var, 0);
            ob5 ob5VarM10834b = uz0Var.m10834b(ob8.m7964h(ob8.m7962f(lb5Var3, 1.0f), 400.0f), fv7.f10106k);
            float fFloatValue = ((Number) by3VarM5806m.f3435k.getValue()).floatValue();
            vv6.m11118d(lx5VarM4698b, null, AbstractC0021ak.m340i(bz4.m1404r(ob5VarM10834b, fFloatValue, fFloatValue), ((Number) jg8VarM8873b.getValue()).floatValue()), null, tm1.f34371a, 0.0f, null, k93Var, 24632, 104);
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7960d(lb5Var3, 1.0f), 24.0f, 0.0f, 2);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7531R);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(w73Var5);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var3, 280.0f).mo6714D(new if4(1.0f, true)));
            lx0 lx0Var = fv7.f10115t;
            ob5 ob5VarM340i = AbstractC0021ak.m340i(jo7.m5784G(ni0.m7533T(lb5Var3, 0.0f, 0.0f, 0.0f, 24.0f, 7), 0.0f, ((gb2) jg8VarM8872a.getValue()).f10801i, 1), ((Number) jg8VarM8873b2.getValue()).floatValue());
            C0853wz c0853wz = r00.f29640a;
            cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var, k93Var, 48);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM340i);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(w73Var5);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            vv6.m11118d(hr3.m4698b((ae2) ud2.f35480v.getValue(), k93Var, 0), null, ob8.m7974r(lb5Var3, 80.0f), null, null, 0.0f, null, k93Var, 440, 120);
            k93Var.m6090p(true);
            String strM2880a = ec4.m2880a((dl8) gk8.f11414p.getValue(), new Object[0], k93Var);
            long j3 = bc1.f2451e;
            long jM8959o = qu4.m8959o(28);
            q03 q03VarM1996C = cp4.m1996C(k93Var);
            p13 p13Var = p13.f26601m;
            long jM8959o2 = qu4.m8959o(1);
            qu4.m8951g(jM8959o2);
            pw8.m8565b(strM2880a, AbstractC0021ak.m340i(jo7.m5784G(ob8.m7962f(lb5Var3, 1.0f), 0.0f, ((gb2) jg8VarM8872a.getValue()).f10801i, 1), ((Number) jg8VarM8873b2.getValue()).floatValue()), j3, jM8959o, null, p13Var, q03VarM1996C, qu4.m8963s(-rx8.m9446c(jM8959o2), jM8959o2 & 1095216660480L), null, null, qu4.m8959o(36), 0, false, 0, 0, null, null, k93Var, 1597824, 48, 259624);
            String strM2880a2 = ec4.m2880a((dl8) gk8.f11416q.getValue(), new Object[0], k93Var);
            long jM8959o3 = qu4.m8959o(28);
            q03 q03VarM1996C2 = cp4.m1996C(k93Var);
            p13 p13Var2 = p13.f26603o;
            long jM8959o4 = qu4.m8959o(2);
            qu4.m8951g(jM8959o4);
            long jM8963s = qu4.m8963s(-rx8.m9446c(jM8959o4), 1095216660480L & jM8959o4);
            long jM8959o5 = qu4.m8959o(36);
            long j4 = f39273b;
            pw8.m8565b(strM2880a2, AbstractC0021ak.m340i(jo7.m5784G(ob8.m7962f(ni0.m7533T(lb5Var3, 0.0f, 0.0f, 0.0f, 32.0f, 7), 1.0f), 0.0f, ((gb2) jg8VarM8872a.getValue()).f10801i, 1), ((Number) jg8VarM8873b2.getValue()).floatValue()), j4, jM8959o3, null, p13Var2, q03VarM1996C2, jM8963s, null, null, jM8959o5, 0, false, 0, 0, null, new lx8(0L, 0L, null, null, null, 0L, new g78(bc1.m1005c(0.5f, j4), 0L, 24.0f), null, 0, 0, 0L, null, 16769023), k93Var, 1597824, 12582960, 128552);
            String strM2880a3 = ec4.m2880a((dl8) gk8.f11410n.getValue(), new Object[0], k93Var);
            long jM8959o6 = qu4.m8959o(14);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            ob5 ob5VarM340i2 = AbstractC0021ak.m340i(jo7.m5784G(ni0.m7533T(lb5Var3, 0.0f, 0.0f, 0.0f, 26.0f, 7), 0.0f, ((gb2) jg8VarM8872a2.getValue()).f10801i, 1), ((Number) jg8VarM8873b3.getValue()).floatValue());
            long j5 = f39274c;
            pw8.m8565b(strM2880a3, ob5VarM340i2, j5, jM8959o6, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
            k93 k93Var5 = k93Var;
            k93Var5.m6065c0(-1544602621);
            k93Var5.m6090p(false);
            au4 au4Var = au4.f1688a;
            if (z) {
                k93Var5.m6065c0(-1544553920);
                lb5Var = lb5Var3;
                i3 = 1;
                f = 0.0f;
                cu4Var2 = cu4Var;
                m11674a(ec4.m2880a((dl8) gk8.f11406l.getValue(), new Object[0], k93Var5), (ae2) ud2.f35472n.getValue(), AbstractC0021ak.m340i(jo7.m5784G(lb5Var, 0.0f, ((gb2) jg8VarM8872a2.getValue()).f10801i, 1), ((Number) jg8VarM8873b3.getValue()).floatValue()), !cu4Var.equals(au4Var), w73Var2, k93Var5, i4 & 57344);
                k93Var5 = k93Var5;
                wv8.m11689h(lb5Var, 16.0f, k93Var5, false);
            } else {
                i3 = 1;
                f = 0.0f;
                lb5Var = lb5Var3;
                cu4Var2 = cu4Var;
                k93Var5.m6065c0(-1544089757);
                k93Var5.m6090p(false);
            }
            k93 k93Var6 = k93Var5;
            m11674a(ec4.m2880a((dl8) gk8.f11408m.getValue(), new Object[0], k93Var5), (ae2) ud2.f35478t.getValue(), AbstractC0021ak.m340i(jo7.m5784G(lb5Var, f, ((gb2) jg8VarM8872a3.getValue()).f10801i, i3), ((Number) jg8VarM8873b4.getValue()).floatValue()), (cu4Var2.equals(au4Var) ? 1 : 0) ^ i3, w73Var3, k93Var6, 57344 & (i4 >> 3));
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 100.0f);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode4 = Long.hashCode(k93Var6.f17470T);
            n16 n16VarM6082l4 = k93Var6.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var6, ob5VarM7964h);
            k93Var6.m6071f0();
            if (k93Var6.f17469S) {
                k93Var6.m6080k(w73Var5);
            } else {
                k93Var6.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var6, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var6, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var6, qh1Var3, k93Var6);
            tt4.m10372G(qh1Var4, k93Var6, ob5VarM11941P4);
            if (cu4Var2.equals(au4Var)) {
                k93Var6.m6065c0(182148217);
                cu7 cu7VarM628a2 = au7.m628a(c0853wz, lx0Var, k93Var6, 48);
                int iHashCode5 = Long.hashCode(k93Var6.f17470T);
                n16 n16VarM6082l5 = k93Var6.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var6, lb5Var);
                k93Var6.m6071f0();
                if (k93Var6.f17469S) {
                    k93Var6.m6080k(w73Var5);
                } else {
                    k93Var6.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var6, cu7VarM628a2);
                tt4.m10372G(qh1Var2, k93Var6, n16VarM6082l5);
                ml1.m7232t(iHashCode5, k93Var6, qh1Var3, k93Var6);
                tt4.m10372G(qh1Var4, k93Var6, ob5VarM11941P5);
                lb5Var2 = lb5Var;
                boolean z4 = i3;
                pw8.m8565b(ec4.m2880a((dl8) tk8.f34281h.getValue(), new Object[0], k93Var6), null, j5, qu4.m8959o(13), null, null, cp4.m1997D(k93Var6), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                j = j5;
                k93 k93Var7 = k93Var;
                o99.m7873s(w73Var4, null, false, null, null, null, jo7.f16529c, k93Var7, ((i4 >> 18) & 14) | 805306368, 510);
                k93Var7.m6090p(z4);
                k93Var7.m6090p(false);
                z2 = z4;
                k93Var3 = k93Var7;
            } else {
                cu4 cu4Var3 = cu4Var2;
                int i5 = i3;
                lb5Var2 = lb5Var;
                j = 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0834: MOVE (r32v1 'j' long) = (r10v23 long) (LINE:2101) in method: wt4.b(cu4, boolean, w73, w73, w73, w73, k93, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v23 long
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2309
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.wt4.m11675b(cu4, boolean, w73, w73, w73, w73, k93, int):void");
            }

            /* JADX INFO: renamed from: c */
            public static final void m11676c(wd0 wd0Var, o83 o83Var, k93 k93Var, int i) {
                o83 o83Var2;
                wd0 wd0Var2;
                int i2;
                ef5 ef5Var;
                Object vi3Var;
                o83Var.getClass();
                k93Var.m6067d0(1773601366);
                int i3 = i | 2 | (k93Var.m6074h(o83Var) ? 32 : 16);
                byte b = 18;
                if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
                    k93Var.m6058Y();
                    if ((i & 1) == 0 || k93Var.m6036B()) {
                        pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                        if (pk9VarM13103a == null) {
                            fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            return;
                        } else {
                            i2 = i3 & (-15);
                            wd0Var2 = (wd0) x11.m11772I(fk7.m3566a(wd0.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                        }
                    } else {
                        k93Var.m6056W();
                        i2 = i3 & (-15);
                        wd0Var2 = wd0Var;
                    }
                    k93Var.m6091q();
                    ef5 ef5VarM9512k = s05.m9512k(wd0Var2.f38575g, k93Var);
                    sd9 sd9Var = (sd9) k93Var.m6078j(oj1.f25536s);
                    C0616ql c0616ql = (C0616ql) k93Var.m6078j(jc3.f16006a);
                    cu4 cu4Var = (cu4) ef5VarM9512k.getValue();
                    boolean zM6070f = k93Var.m6070f(ef5VarM9512k) | ((i2 & 112) == 32) | k93Var.m6074h(wd0Var2);
                    Object objM6051Q = k93Var.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (zM6070f || objM6051Q == c0769up) {
                        ef5Var = ef5VarM9512k;
                        objM6051Q = new C0872xh(o83Var, wd0Var2, ef5Var, null, (byte) 19);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        ef5Var = ef5VarM9512k;
                    }
                    ni0.m7556k((m83) objM6051Q, k93Var, cu4Var);
                    cu4 cu4Var2 = (cu4) ef5Var.getValue();
                    wd0Var2.f38572d.getClass();
                    boolean z = c0616ql != null && (nl8.m7654p0("367346473273-ubfsttuiugsdr69ph1k8lic38inemchq.apps.googleusercontent.com") ^ true);
                    boolean zM6074h = k93Var.m6074h(wd0Var2);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6074h || objM6051Q2 == c0769up) {
                        vi3Var = new vi3(0, wd0Var2, wd0.class, "onAppleLoginClicked", "onAppleLoginClicked()V", 0, (byte) 14);
                        k93Var.m6083l0(vi3Var);
                    } else {
                        vi3Var = objM6051Q2;
                    }
                    w73 w73Var = (w73) ((x83) vi3Var);
                    boolean zM6074h2 = k93Var.m6074h(c0616ql) | k93Var.m6074h(wd0Var2);
                    Object objM6051Q3 = k93Var.m6051Q();
                    if (zM6074h2 || objM6051Q3 == c0769up) {
                        objM6051Q3 = new nt3(c0616ql, wd0Var2, b);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    w73 w73Var2 = (w73) objM6051Q3;
                    boolean zM6074h3 = k93Var.m6074h(wd0Var2) | k93Var.m6074h(sd9Var);
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (zM6074h3 || objM6051Q4 == c0769up) {
                        objM6051Q4 = new nt3(wd0Var2, sd9Var, (byte) 19);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    w73 w73Var3 = (w73) objM6051Q4;
                    boolean zM6074h4 = k93Var.m6074h(wd0Var2);
                    Object objM6051Q5 = k93Var.m6051Q();
                    if (zM6074h4 || objM6051Q5 == c0769up) {
                        Object vi3Var2 = new vi3(0, wd0Var2, wd0.class, "dismissError", "dismissError()V", 0, (byte) 15);
                        k93Var.m6083l0(vi3Var2);
                        objM6051Q5 = vi3Var2;
                    }
                    o83Var2 = o83Var;
                    m11675b(cu4Var2, z, w73Var, w73Var2, w73Var3, (w73) ((x83) objM6051Q5), k93Var, 0);
                } else {
                    o83Var2 = o83Var;
                    k93Var.m6056W();
                    wd0Var2 = wd0Var;
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new iw3(wd0Var2, o83Var2, i, (byte) 6);
                }
            }
        }
