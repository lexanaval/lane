package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jh7 {

    /* JADX INFO: renamed from: a */
    public static final long f16249a = jo7.m5801h(4279308561L);

    /* JADX INFO: renamed from: b */
    public static final long f16250b = jo7.m5801h(4279703319L);

    /* JADX INFO: renamed from: c */
    public static final long f16251c = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: a */
    public static final void m5703a(String str, String str2, pr3 pr3Var, boolean z, boolean z2, w73 w73Var, k93 k93Var, int i) {
        k93 k93Var2;
        pr3 pr3VarM8957m;
        long j;
        k93Var.m6067d0(1588213531);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(str2) ? 32 : 16) | (k93Var.m6070f(pr3Var) ? 256 : 128) | (k93Var.m6072g(z) ? 2048 : 1024) | (k93Var.m6072g(z2) ? 16384 : 8192) | (k93Var.m6074h(w73Var) ? 131072 : 65536);
        if (k93Var.m6053T(i2 & 1, (i2 & 74899) != 74898)) {
            long jM1005c = bc1.m1005c(z ? 1.0f : 0.45f, bc1.f2451e);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7530Q = ni0.m7530Q(hz0.m4742C0(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 88.0f, 0.0f, 2), z2, z, new tr7(3), w73Var, 8), 16.0f, 16.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z3 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z3) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            lq3.m6935a(pr3Var, null, ob8.m7970n(lb5Var, 18.0f), jM1005c, k93Var, ((i2 >> 6) & 14) | 432, 0);
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(5.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, if4Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            pw8.m8565b(str, null, jM1005c, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 24576, 48, 259946);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long j2 = f16251c;
            pw8.m8565b(str2, null, j2, qu4.m8959o(10), null, null, q03VarM1997D, 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var, ((i2 >> 3) & 14) | 24960, 48, 259946);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            if (z2) {
                pr3VarM8957m = ni0.m7518E();
                j = jM1005c;
            } else {
                pr3VarM8957m = qu4.m8957m();
                j = j2;
            }
            lq3.m6935a(pr3VarM8957m, null, ob8.m7970n(lb5Var, 22.0f), j, k93Var2, 432, 0);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new la6(str, str2, pr3Var, z, z2, w73Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5704b(final lh7 lh7Var, final y73 y73Var, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final ob5 ob5Var, k93 k93Var, final int i) {
        k93 k93Var2;
        hj7 hj7VarM6095u;
        m83 m83Var;
        String strM2880a;
        C0769up c0769up;
        boolean z;
        boolean z2;
        boolean z3;
        lh7Var.getClass();
        nh7 nh7Var = lh7Var.f19770b;
        boolean z4 = lh7Var.f19771c;
        y73Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(1643050062);
        int i2 = i | (k93Var.m6070f(lh7Var) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6074h(w73Var2) ? 2048 : 1024) | (k93Var.m6074h(w73Var3) ? 16384 : 8192) | (k93Var.m6070f(ob5Var) ? 131072 : 65536);
        if (k93Var.m6053T(i2 & 1, (i2 & 74899) != 74898)) {
            kh7 kh7Var = lh7Var.f19769a;
            if (kh7Var == null) {
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                }
                final byte b = 1;
                m83Var = new m83(lh7Var, y73Var, w73Var, w73Var2, w73Var3, ob5Var, i, b) { // from class: ih7

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ byte f14590i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ lh7 f14591j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ y73 f14592k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ w73 f14593l;

                    /* JADX INFO: renamed from: m */
                    public final /* synthetic */ w73 f14594m;

                    /* JADX INFO: renamed from: n */
                    public final /* synthetic */ w73 f14595n;

                    /* JADX INFO: renamed from: o */
                    public final /* synthetic */ ob5 f14596o;

                    {
                        this.f14590i = b;
                    }

                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        byte b2 = this.f14590i;
                        dc9 dc9Var = dc9.f5870a;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iM4828F = i15.m4828F(1);
                                jh7.m5704b(this.f14591j, this.f14592k, this.f14593l, this.f14594m, this.f14595n, this.f14596o, (k93) obj, iM4828F);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iM4828F2 = i15.m4828F(1);
                                jh7.m5704b(this.f14591j, this.f14592k, this.f14593l, this.f14594m, this.f14595n, this.f14596o, (k93) obj, iM4828F2);
                                break;
                        }
                        return dc9Var;
                    }
                };
            } else {
                nk3 nk3Var = e65.f7205r;
                ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(C0863x8.m11969p(ob5Var, f16249a, nk3Var), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7);
                C0890xz c0890xz = r00.f29642c;
                kx0 kx0Var = fv7.f10117v;
                xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7533T);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                boolean z5 = k93Var.f17469S;
                dc4 dc4Var = te4.f33812a0;
                if (z5) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                qh1 qh1Var = fv7.f10075F;
                tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
                qh1 qh1Var2 = fv7.f10074E;
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
                Integer numValueOf = Integer.valueOf(iHashCode);
                qh1 qh1Var3 = fv7.f10076G;
                tt4.m10372G(qh1Var3, k93Var, numValueOf);
                tt4.m10369D(k93Var);
                qh1 qh1Var4 = fv7.f10073D;
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
                lb5 lb5Var = lb5.f19503i;
                ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 24.0f, 0.0f, 20.0f, 5);
                mx0 mx0Var = fv7.f10109n;
                s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7533T2);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                ob5 ob5VarM7971o = ob8.m7971o(lb5Var, 38.0f, 3.0f);
                mt7 mt7VarM8136b = ot7.m8136b(2.0f);
                long j = f16251c;
                qz0.m9034a(C0863x8.m11969p(ob5VarM7971o, j, mt7VarM8136b), k93Var, 0);
                k93Var.m6090p(true);
                ob5 ob5VarM2498q = ds7.m2498q(e72.m2814h(ob8.m7970n(lb5Var, 48.0f), ot7.m8136b(24.0f)), false, null, new tr7(0), w73Var3, 11);
                Object objM6051Q = k93Var.m6051Q();
                C0769up c0769up2 = ti1.f33974a;
                if (objM6051Q == c0769up2) {
                    objM6051Q = new oa7((byte) 8);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5 ob5VarM2744b = e38.m2744b(ob5VarM2498q, false, (y73) objM6051Q);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10108m, false);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM2744b);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
                pr3 pr3VarM12824x = z14.m12824x();
                long j2 = bc1.f2451e;
                lq3.m6935a(pr3VarM12824x, null, ob8.m7970n(lb5Var, 28.0f), j2, k93Var, 3504, 0);
                ov6.m8170A(k93Var, true, lb5Var, 4.0f, k93Var);
                String strM2880a2 = ec4.m2880a((dl8) gk8.f11397g0.getValue(), new Object[0], k93Var);
                q03 q03VarM1997D = cp4.m1997D(k93Var);
                p13 p13Var = p13.f26603o;
                long jM8959o = qu4.m8959o(22);
                long jM8959o2 = qu4.m8959o(30);
                Object objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == c0769up2) {
                    objM6051Q2 = new oa7((byte) 9);
                    k93Var.m6083l0(objM6051Q2);
                }
                pw8.m8565b(strM2880a2, e38.m2744b(lb5Var, false, (y73) objM6051Q2), j2, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 1597824, 48, 259880);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 18.0f));
                if (kh7Var.f17906a == EnumC0527o6.f24867k) {
                    k93Var.m6065c0(339169193);
                    strM2880a = ec4.m2880a((dl8) oj8.f25625P.getValue(), new Object[0], k93Var);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(339291178);
                    strM2880a = ec4.m2880a((dl8) oj8.f25627Q.getValue(), new Object[0], k93Var);
                    k93Var.m6090p(false);
                }
                pw8.m8565b(strM2880a, null, j, qu4.m8959o(17), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(26), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                k93Var2 = k93Var;
                ob5 ob5VarM4228G = gp4.m4228G(kg3.m6292o(C0863x8.m11969p(e72.m2814h(ov6.m8180h(lb5Var, 28.0f, k93Var2, lb5Var, 1.0f), ot7.m8136b(24.0f)), f16250b, nk3Var), 0.5f, jo7.m5801h(4281019179L), ot7.m8136b(24.0f)));
                xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
                int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l4 = k93Var2.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM4228G);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var2, qh1Var3, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P4);
                String strM2880a3 = ec4.m2880a((dl8) gk8.f11383Z.getValue(), new Object[0], k93Var2);
                String strM2880a4 = ec4.m2880a((dl8) kk8.f18147K0.getValue(), new Object[0], k93Var2);
                pr3 pr3VarM12764r = yy4.m12764r();
                boolean z6 = !z4;
                boolean z7 = nh7Var == nh7.f23834j;
                int i3 = i2 & 112;
                boolean z8 = i3 == 32;
                Object objM6051Q3 = k93Var2.m6051Q();
                if (z8 || objM6051Q3 == c0769up2) {
                    objM6051Q3 = new C0313id(y73Var, (byte) 19);
                    k93Var2.m6083l0(objM6051Q3);
                }
                m5703a(strM2880a3, strM2880a4, pr3VarM12764r, z6, z7, (w73) objM6051Q3, k93Var2, 0);
                String strM2880a5 = ec4.m2880a((dl8) bk8.f2812D0.getValue(), new Object[0], k93Var2);
                String strM2880a6 = ec4.m2880a((dl8) kk8.f18145J0.getValue(), new Object[0], k93Var2);
                pr3 pr3VarM8125e = sd5.f32145b;
                if (pr3VarM8125e == null) {
                    or3 or3Var = new or3("Outlined.ThumbDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i4 = hi9.f12865a;
                    te8 te8Var = new te8(bc1.f2448b);
                    vk1 vk1Var = new vk1((byte) 14);
                    vk1Var.m11052F(15.0f, 3.0f);
                    vk1Var.m11049C(6.0f, 3.0f);
                    vk1Var.m11066y(-0.83f, 0.0f, -1.54f, 0.5f, -1.84f, 1.22f);
                    vk1Var.m11050D(-3.02f, 7.05f);
                    vk1Var.m11066y(-0.09f, 0.23f, -0.14f, 0.47f, -0.14f, 0.73f);
                    vk1Var.m11061O(2.0f);
                    vk1Var.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    vk1Var.m11048B(6.31f);
                    vk1Var.m11050D(-0.95f, 4.57f);
                    vk1Var.m11050D(-0.03f, 0.32f);
                    vk1Var.m11066y(0.0f, 0.41f, 0.17f, 0.79f, 0.44f, 1.06f);
                    vk1Var.m11049C(9.83f, 23.0f);
                    vk1Var.m11050D(6.59f, -6.59f);
                    vk1Var.m11066y(0.36f, -0.36f, 0.58f, -0.86f, 0.58f, -1.41f);
                    vk1Var.m11049C(17.0f, 5.0f);
                    vk1Var.m11066y(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    vk1Var.m11064w();
                    vk1Var.m11052F(15.0f, 15.0f);
                    vk1Var.m11050D(-4.34f, 4.34f);
                    vk1Var.m11049C(12.0f, 14.0f);
                    vk1Var.m11049C(3.0f, 14.0f);
                    vk1Var.m11061O(-2.0f);
                    vk1Var.m11050D(3.0f, -7.0f);
                    vk1Var.m11048B(9.0f);
                    vk1Var.m11061O(10.0f);
                    vk1Var.m11064w();
                    vk1Var.m11052F(19.0f, 3.0f);
                    vk1Var.m11048B(4.0f);
                    vk1Var.m11061O(12.0f);
                    vk1Var.m11048B(-4.0f);
                    vk1Var.m11064w();
                    or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                    pr3VarM8125e = or3Var.m8125e();
                    sd5.f32145b = pr3VarM8125e;
                }
                boolean z9 = nh7Var == nh7.f23835k;
                boolean z10 = i3 == 32;
                Object objM6051Q4 = k93Var2.m6051Q();
                if (z10 || objM6051Q4 == c0769up2) {
                    objM6051Q4 = new C0313id(y73Var, (byte) 20);
                    k93Var2.m6083l0(objM6051Q4);
                }
                m5703a(strM2880a5, strM2880a6, pr3VarM8125e, z6, z9, (w73) objM6051Q4, k93Var2, 0);
                k93Var2.m6090p(true);
                ob5 ob5VarM7966j = ob8.m7966j(ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 16.0f, 0.0f, 0.0f, 13), 56.0f, 0.0f, 2);
                s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
                int iHashCode5 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l5 = k93Var2.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM7966j);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, s15VarM9036c3);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l5);
                ml1.m7232t(iHashCode5, k93Var2, qh1Var3, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P5);
                hz0.m4753K(nh7Var != null, null, op2.m8099d(null, 3), op2.m8100e(null, 3), null, e72.m2831y(-1537275750, new t87(lh7Var, w73Var, (byte) 1), k93Var2), k93Var2, 200064, 18);
                k93Var2.m6090p(true);
                if (z4) {
                    k93Var2.m6065c0(341943259);
                    ob5 ob5VarM7533T3 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                    Object objM6051Q5 = k93Var2.m6051Q();
                    if (objM6051Q5 == c0769up2) {
                        objM6051Q5 = new oa7((byte) 6);
                        k93Var2.m6083l0(objM6051Q5);
                    }
                    ob5 ob5VarM2744b2 = e38.m2744b(ob5VarM7533T3, false, (y73) objM6051Q5);
                    cu7 cu7VarM628a = au7.m628a(r00.f29643d, fv7.f10115t, k93Var2, 54);
                    int iHashCode6 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l6 = k93Var2.m6082l();
                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var2, ob5VarM2744b2);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l6);
                    ml1.m7232t(iHashCode6, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P6);
                    la7.m6675a(ob8.m7970n(lb5Var, 16.0f), j2, 1.5f, 0L, 0, 0.0f, k93Var, 438, 56);
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 8.0f));
                    c0769up = c0769up2;
                    pw8.m8565b(ec4.m2880a((dl8) ok8.f25758T.getValue(), new Object[0], k93Var), null, j, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                    k93Var2 = k93Var;
                    z = true;
                    k93Var2.m6090p(true);
                    z2 = false;
                    k93Var2.m6090p(false);
                } else {
                    c0769up = c0769up2;
                    z = true;
                    z2 = false;
                    k93Var2.m6065c0(342499678);
                    k93Var2.m6090p(false);
                }
                boolean z11 = z;
                String str = lh7Var.f19772d;
                if (str == null) {
                    k93Var2.m6065c0(342535730);
                    k93Var2.m6090p(z2);
                    z3 = z11;
                } else {
                    k93Var2.m6065c0(342535731);
                    long jM5801h = jo7.m5801h(4294948277L);
                    q03 q03VarM1997D2 = cp4.m1997D(k93Var2);
                    long jM8959o3 = qu4.m8959o(13);
                    ob5 ob5VarM7533T4 = ni0.m7533T(lb5Var, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                    Object objM6051Q6 = k93Var2.m6051Q();
                    if (objM6051Q6 == c0769up) {
                        objM6051Q6 = new oa7((byte) 7);
                        k93Var2.m6083l0(objM6051Q6);
                    }
                    pw8.m8565b(str, e38.m2744b(ob5VarM7533T4, z2, (y73) objM6051Q6), jM5801h, jM8959o3, null, null, q03VarM1997D2, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
                    o99.m7873s(w73Var2, null, z6, null, null, null, mr9.f22681f, k93Var, ((i2 >> 9) & 14) | 805306368, 506);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(false);
                    z3 = true;
                }
                k93Var2.m6090p(z3);
            }
            hj7VarM6095u.f12920d = m83Var;
        }
        k93Var2 = k93Var;
        k93Var2.m6056W();
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            final byte b2 = 0;
            m83Var = new m83(lh7Var, y73Var, w73Var, w73Var2, w73Var3, ob5Var, i, b2) { // from class: ih7

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ byte f14590i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ lh7 f14591j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ y73 f14592k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ w73 f14593l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ w73 f14594m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ w73 f14595n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ ob5 f14596o;

                {
                    this.f14590i = b2;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = this.f14590i;
                    dc9 dc9Var = dc9.f5870a;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(1);
                            jh7.m5704b(this.f14591j, this.f14592k, this.f14593l, this.f14594m, this.f14595n, this.f14596o, (k93) obj, iM4828F);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iM4828F2 = i15.m4828F(1);
                            jh7.m5704b(this.f14591j, this.f14592k, this.f14593l, this.f14594m, this.f14595n, this.f14596o, (k93) obj, iM4828F2);
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5705c(final lh7 lh7Var, final y73 y73Var, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, w73 w73Var4, k93 k93Var, final int i) {
        final w73 w73Var5;
        hj7 hj7VarM6095u;
        m83 m83Var;
        int i2;
        w73 w73Var6;
        lh7Var.getClass();
        y73Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(-785723051);
        int i3 = i | (k93Var.m6070f(lh7Var) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6074h(w73Var2) ? 2048 : 1024) | (k93Var.m6074h(w73Var3) ? 16384 : 8192) | 65536;
        if (k93Var.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                i2 = i3 & (-458753);
                w73Var6 = w73Var3;
            } else {
                k93Var.m6056W();
                i2 = i3 & (-458753);
                w73Var6 = w73Var4;
            }
            k93Var.m6091q();
            if (lh7Var.f19769a == null) {
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                }
                final w73 w73Var7 = w73Var6;
                final byte b = 0;
                m83Var = new m83(lh7Var, y73Var, w73Var, w73Var2, w73Var3, w73Var7, i, b) { // from class: hh7

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ byte f12814i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ lh7 f12815j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ y73 f12816k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ w73 f12817l;

                    /* JADX INFO: renamed from: m */
                    public final /* synthetic */ w73 f12818m;

                    /* JADX INFO: renamed from: n */
                    public final /* synthetic */ w73 f12819n;

                    /* JADX INFO: renamed from: o */
                    public final /* synthetic */ w73 f12820o;

                    {
                        this.f12814i = b;
                    }

                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        byte b2 = this.f12814i;
                        dc9 dc9Var = dc9.f5870a;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iM4828F = i15.m4828F(1);
                                jh7.m5705c(this.f12815j, this.f12816k, this.f12817l, this.f12818m, this.f12819n, this.f12820o, (k93) obj, iM4828F);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iM4828F2 = i15.m4828F(1);
                                jh7.m5705c(this.f12815j, this.f12816k, this.f12817l, this.f12818m, this.f12819n, this.f12820o, (k93) obj, iM4828F2);
                                break;
                        }
                        return dc9Var;
                    }
                };
            } else {
                w73 w73Var8 = w73Var6;
                c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
                bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
                iz1.m5362i(w73Var3, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), f16249a, bc1.f2451e, bc1.m1005c(0.56f, bc1.f2448b), null, new ff6((byte) 20), null, e72.m2831y(-1936174487, new C0150dz(lh7Var, y73Var, w73Var, w73Var2, bz0VarM5341K, w73Var8, (byte) 5), k93Var), k93Var, ((i2 >> 12) & 14) | 905969664, 197040, 17528);
                w73Var5 = w73Var8;
            }
            hj7VarM6095u.f12920d = m83Var;
        }
        k93Var.m6056W();
        w73Var5 = w73Var4;
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final byte b2 = 1;
            m83Var = new m83(lh7Var, y73Var, w73Var, w73Var2, w73Var3, w73Var5, i, b2) { // from class: hh7

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ byte f12814i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ lh7 f12815j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ y73 f12816k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ w73 f12817l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ w73 f12818m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ w73 f12819n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ w73 f12820o;

                {
                    this.f12814i = b2;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = this.f12814i;
                    dc9 dc9Var = dc9.f5870a;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(1);
                            jh7.m5705c(this.f12815j, this.f12816k, this.f12817l, this.f12818m, this.f12819n, this.f12820o, (k93) obj, iM4828F);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iM4828F2 = i15.m4828F(1);
                            jh7.m5705c(this.f12815j, this.f12816k, this.f12817l, this.f12818m, this.f12819n, this.f12820o, (k93) obj, iM4828F2);
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var;
        }
    }
}
