package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mw6 {

    /* JADX INFO: renamed from: a */
    public static final long f22883a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f22884b = jo7.m5801h(4287730578L);

    /* JADX INFO: renamed from: c */
    public static final List f22885c = zl5.m13004D(new pe8(jo7.m5801h(4287404695L), 4543231305976108810L, 1.3f, 0.98f, 0.66f));

    /* JADX INFO: renamed from: d */
    public static final List f22886d = zl5.m13004D(new pe8(jo7.m5801h(4286482822L), 4545393031776598753L, 1.3f, 1.06f, 0.64f));

    /* JADX INFO: renamed from: a */
    public static final void m7351a(String str, ob5 ob5Var, k93 k93Var, int i) {
        byte b;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1785437786);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(ob5Var) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob5Var, ot7.f26218a), jo7.m5801h(4281744442L), e65.f7205r);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new mu6((byte) 4);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM11969p, false, (y73) objM6051Q);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            if (str == null || nl8.m7654p0(str)) {
                k93Var2.m6065c0(-855730919);
                pw8.m8565b(ec4.m2880a((dl8) bk8.f2886r0.getValue(), new Object[0], k93Var2), null, bc1.f2451e, qu4.m8959o(23), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-855591419);
                l14.m6457d(str, null, ob8.m7960d(lb5.f19503i, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, (i2 & 14) | 12583344, 0, 8056);
                k93Var2.m6090p(false);
            }
            b = 1;
            k93Var2.m6090p(true);
        } else {
            b = 1;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new vs5(str, ob5Var, i, b);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m7352b(int i, w73 w73Var, k93 k93Var, ob5 ob5Var) {
        k93Var.m6067d0(545816727);
        int i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i | (k93Var.m6070f(ob5Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            ob5 ob5VarM7970n = ob8.m7970n(ob5Var, 48.0f);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM2814h = e72.m2814h(ob5VarM7970n, mt7Var);
            long j = bc1.f2451e;
            ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.035f, j), e65.f7205r), 0.7f, bc1.m1005c(0.1f, j), mt7Var);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new mu6((byte) 3);
                k93Var.m6083l0(objM6051Q);
            }
            qp4.m8843b(w73Var, e38.m2744b(ob5VarM6292o, false, (y73) objM6051Q), false, null, null, r00.f29655p, k93Var, (i2 & 14) | 196608, 28);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new vm0(w73Var, ob5Var, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m7353c(int i, int i2, k93 k93Var, ob5 ob5Var) {
        k93Var.m6067d0(-1282575267);
        int i3 = (k93Var.m6066d(i) ? 4 : 2) | i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            boolean z = (i3 & 14) == 4;
            Object objM6051Q = k93Var.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0096cj(i, (byte) 4);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5Var, (y73) objM6051Q, k93Var, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pz0(i, i2, ob5Var);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m7354d(C0711t4 c0711t4, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        C0711t4 c0711t5 = c0711t4;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(35498090);
        int i3 = i | (k93Var2.m6070f(c0711t5) ? 4 : 2) | (k93Var2.m6070f(ob5Var) ? 32 : 16);
        if (k93Var2.m6053T(i3 & 1, (i3 & 19) != 18)) {
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10114s, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5Var);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 48.0f);
            long j = bc1.f2451e;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM7970n, j, ot7.m8136b(16.0f));
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            byte b = c0711t5.f33324c;
            String str = c0711t5.f33323b;
            m7353c(b, 48, k93Var2, ob8.m7970n(lb5Var, 27.0f));
            k93Var2.m6090p(true);
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 14.0f));
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, if4Var);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
            String str2 = c0711t5.f33322a;
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            pw8.m8565b(str2, ob8.m7962f(lb5Var, 1.0f), j, qu4.m8958n(14.5d), null, p13.f26603o, q03VarM1997D, 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 1597872, 48, 259880);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 4.0f));
            boolean z2 = (i3 & 14) == 4;
            Object objM6051Q = k93Var.m6051Q();
            if (z2 || objM6051Q == ti1.f33974a) {
                StringBuilder sb = new StringBuilder(16);
                ArrayList arrayList = new ArrayList();
                sb.append(str);
                String str3 = c0711t4.f33325d;
                if (str3 != null) {
                    i2 = 0;
                    int iM7652n0 = nl8.m7652n0(str, str3, 0, false, 6);
                    if (iM7652n0 >= 0) {
                        arrayList.add(new C0587pt(new ff8(j, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534), iM7652n0, str3.length() + iM7652n0, 8));
                    }
                } else {
                    i2 = 0;
                }
                String string = sb.toString();
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                while (i2 < size) {
                    arrayList2.add(((C0587pt) arrayList.get(i2)).m8495a(sb.length()));
                    i2++;
                }
                objM6051Q = new C0699st(string, arrayList2);
                k93Var.m6083l0(objM6051Q);
            }
            c0711t5 = c0711t4;
            pw8.m8566c((C0699st) objM6051Q, ob8.m7962f(lb5Var, 1.0f), f22884b, qu4.m8958n(11.5d), null, cp4.m1997D(k93Var), 0L, null, qu4.m8959o(20), 0, false, 0, 0, null, null, null, k93Var, 25008, 48, 522088);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new iw3(c0711t5, ob5Var, i, (byte) 16);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m7355e(final float f, final float f2, final float f3, final jg8 jg8Var, final boolean z, final boolean z2, final boolean z3, final float f4, final w73 w73Var, final bh1 bh1Var, k93 k93Var, final int i) {
        boolean z4;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(259908465);
        int i2 = i | (k93Var2.m6064c(f) ? 4 : 2) | (k93Var2.m6064c(f2) ? 32 : 16) | (k93Var2.m6064c(f3) ? 256 : 128) | (k93Var2.m6070f(jg8Var) ? 2048 : 1024) | (k93Var2.m6072g(z) ? 16384 : 8192) | (k93Var2.m6072g(z2) ? 131072 : 65536) | (k93Var2.m6072g(z3) ? 1048576 : 524288) | (k93Var2.m6064c(f4) ? 8388608 : 4194304) | (k93Var2.m6074h(w73Var) ? 67108864 : 33554432) | (k93Var2.m6074h(bh1Var) ? 536870912 : 268435456);
        if (k93Var2.m6053T(i2 & 1, (i2 & 306783379) != 306783378)) {
            float fFloatValue = z2 ? 0.0f : ((Number) jg8Var.getValue()).floatValue();
            final float fM2005L = cp4.m2005L(fFloatValue, 0.0f, 0.16f) * (f3 + 72.0f);
            gb2 gb2Var = new gb2(((f3 + f2) - 16.0f) - fM2005L);
            gb2 gb2Var2 = new gb2(100.0f);
            if (gb2Var.compareTo(gb2Var2) < 0) {
                gb2Var = gb2Var2;
            }
            float f5 = 2.2f * f;
            final float f6 = 0.61f * f;
            final float f7 = (f5 / 2.0f) + f6;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            final float f8 = gb2Var.f10801i;
            ob5 ob5VarM2815i = e72.m2815i(jo7.m5784G(ob8.m7964h(ob5VarM7962f, f8), 0.0f, fM2005L - f3, 1));
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2815i);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7967k = ob8.m7967k(lb5Var, f5);
            boolean zM6064c = ((i2 & 14) == 4) | k93Var2.m6064c(f6) | k93Var2.m6064c(fM2005L) | k93Var2.m6064c(f8) | k93Var2.m6064c(f7) | k93Var2.m6064c(fFloatValue);
            Object objM6051Q = k93Var2.m6051Q();
            if (zM6064c || objM6051Q == ti1.f33974a) {
                final float f9 = fFloatValue;
                z4 = true;
                y73 y73Var = new y73() { // from class: iw6
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        e42 e42Var = (e42) obj;
                        e42Var.getClass();
                        return new p04((((long) j15.m5435C(e42Var.mo859r0(f) * 0.04f)) << 32) | (((long) (e42Var.mo849H0((f6 - fM2005L) - (f8 / 2.0f)) - j15.m5435C(e42Var.mo859r0(f7) * f9))) & 4294967295L));
                    }
                };
                k93Var2.m6083l0(y73Var);
                objM6051Q = y73Var;
            } else {
                z4 = true;
            }
            bh1Var.mo1164f(jo7.m5782E(ob5VarM7967k, (y73) objM6051Q), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Float.valueOf(f4), w73Var, k93Var2, Integer.valueOf((i2 >> 9) & 4194288));
            k93Var2 = k93Var2;
            k93Var2.m6090p(z4);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(f, f2, f3, jg8Var, z, z2, z3, f4, w73Var, bh1Var, i) { // from class: jw6

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ float f16856i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ float f16857j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ float f16858k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ jg8 f16859l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ boolean f16860m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ boolean f16861n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ boolean f16862o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ float f16863p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ w73 f16864q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ bh1 f16865r;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    mw6.m7355e(this.f16856i, this.f16857j, this.f16858k, this.f16859l, this.f16860m, this.f16861n, this.f16862o, this.f16863p, this.f16864q, this.f16865r, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m7356f(ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(834950531);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new mu6((byte) 1);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5Var, (y73) objM6051Q, k93Var, (i2 & 14) | 48);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0129dd(ob5Var, i, (byte) 7);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m7357g(final String str, final w73 w73Var, final ob5 ob5Var, final boolean z, final boolean z2, final boolean z3, final float f, final w73 w73Var2, final bh1 bh1Var, k93 k93Var, final int i) {
        boolean z4;
        float f2;
        int i2;
        k93 k93Var2;
        byte b;
        w73Var.getClass();
        k93Var.m6067d0(1391504481);
        int i3 = (i & 6) == 0 ? (k93Var.m6070f(str) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6072g(z) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        if ((196608 & i) == 0) {
            i4 |= k93Var.m6072g(z2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            z4 = z3;
            i4 |= k93Var.m6072g(z4) ? 1048576 : 524288;
        } else {
            z4 = z3;
        }
        if ((12582912 & i) == 0) {
            f2 = f;
            i4 |= k93Var.m6064c(f2) ? 8388608 : 4194304;
        } else {
            f2 = f;
        }
        if ((100663296 & i) == 0) {
            i4 |= k93Var.m6074h(w73Var2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 = 32;
            i4 |= k93Var.m6074h(bh1Var) ? 536870912 : 268435456;
        } else {
            i2 = 32;
        }
        if (k93Var.m6053T(i4 & 1, (i4 & 306783379) != 306783378)) {
            k93Var.m6065c0(1500998439);
            int i5 = i4 >> 9;
            Object[] objArr = new Object[0];
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new ct6((byte) 1);
                k93Var.m6083l0(objM6051Q);
            }
            final gy5 gy5Var = (gy5) cp4.m2007N(objArr, (w73) objM6051Q, k93Var, 48);
            Object[] objArr2 = new Object[0];
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new ct6((byte) 2);
                k93Var.m6083l0(objM6051Q2);
            }
            iy5 iy5Var = (iy5) cp4.m2007N(objArr2, (w73) objM6051Q2, k93Var, 48);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zM6070f = k93Var.m6070f(gy5Var) | ((((i5 & 14) ^ 6) > 4 && k93Var.m6072g(z)) || (i5 & 6) == 4) | k93Var.m6070f(iy5Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f || objM6051Q3 == c0769up) {
                objM6051Q3 = new do5(gy5Var, z, iy5Var, null);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7556k((m83) objM6051Q3, k93Var, boolValueOf);
            k93Var.m6090p(false);
            boolean zM6070f2 = k93Var.m6070f(gy5Var) | ((i4 & 458752) == 131072);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q4 == c0769up) {
                objM6051Q4 = ae8.m271b(new fb3(z2, gy5Var));
                k93Var.m6083l0(objM6051Q4);
            }
            final jg8 jg8Var = (jg8) objM6051Q4;
            boolean zM6070f3 = k93Var.m6070f(gy5Var);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q5 == c0769up) {
                objM6051Q5 = ae8.m271b(new h50(gy5Var, (byte) 16));
                k93Var.m6083l0(objM6051Q5);
            }
            final jg8 jg8Var2 = (jg8) objM6051Q5;
            boolean zM6070f4 = k93Var.m6070f(gy5Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q6 == c0769up) {
                objM6051Q6 = ae8.m271b(new h50(gy5Var, (byte) 17));
                k93Var.m6083l0(objM6051Q6);
            }
            final jg8 jg8Var3 = (jg8) objM6051Q6;
            boolean zM6070f5 = k93Var.m6070f(gy5Var);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q7 == c0769up) {
                objM6051Q7 = ae8.m271b(new h50(gy5Var, (byte) 18));
                k93Var.m6083l0(objM6051Q7);
            }
            final jg8 jg8Var4 = (jg8) objM6051Q7;
            final jy7 jy7VarM6740H = ld0.m6740H(k93Var);
            final e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            k93Var.m6065c0(1501015455);
            WeakHashMap weakHashMap = nn9.f24117w;
            final float fMo854b0 = e42Var.mo854b0(s05.m9513l(k93Var).f24129l.mo236a(e42Var));
            k93Var.m6090p(false);
            final q03 q03VarM1997D = cp4.m1997D(k93Var);
            q03 q03VarM1996C = cp4.m1996C(k93Var);
            boolean zM6070f6 = k93Var.m6070f(q03VarM1996C);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6070f6 || objM6051Q8 == c0769up) {
                b = 24;
                StringBuilder sb = new StringBuilder(16);
                ArrayList arrayList = new ArrayList();
                mc4 mc4Var = mc4.f21669f1;
                sb.append(jd4.m5641b(mc4Var, new Object[0]));
                arrayList.add(new C0587pt(new ff8(0L, qu4.m8959o(24), p13.f26601m, null, null, q03VarM1996C, null, 0L, null, null, null, 0L, null, null, 65497), nl8.m7652n0(jd4.m5641b(mc4Var, new Object[0]), "Lane Premium!", 0, false, 6), jd4.m5641b(mc4Var, new Object[0]).length(), 8));
                String string = sb.toString();
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    arrayList2.add(((C0587pt) arrayList.get(i6)).m8495a(sb.length()));
                }
                C0699st c0699st = new C0699st(string, arrayList2);
                k93Var.m6083l0(c0699st);
                objM6051Q8 = c0699st;
            } else {
                b = 24;
            }
            final C0699st c0699st2 = (C0699st) objM6051Q8;
            final lx8 lx8Var = new lx8(bc1.f2451e, qu4.m8959o(26), null, null, q03VarM1997D, 0L, null, null, 0, 0, qu4.m8959o(i2), null, 16646108);
            byte b2 = b;
            final zw8 zw8VarM4226E = gp4.m4226E(0, 0, 1, k93Var);
            ob5 ob5VarM2815i = e72.m2815i(ob8.m7960d(ob5Var, 1.0f));
            long j = f22883a;
            ob5 ob5VarM5965v = k15.m5965v(ob5VarM2815i, j, f22886d, null, 12);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM5965v);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            uz0 uz0Var = uz0.f36301a;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarMo10593a = uz0Var.mo10593a(lb5Var);
            boolean zM6070f7 = k93Var.m6070f(gy5Var);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6070f7 || objM6051Q9 == c0769up) {
                objM6051Q9 = new ip0(gy5Var, b2);
                k93Var.m6083l0(objM6051Q9);
            }
            qz0.m9034a(k15.m5965v(z14.m12788B(ob5VarMo10593a, (y73) objM6051Q9), j, f22885c, null, 12), k93Var, 0);
            ob5 ob5VarMo10593a2 = uz0Var.mo10593a(lb5Var);
            boolean zM6070f8 = k93Var.m6070f(gy5Var);
            Object objM6051Q10 = k93Var.m6051Q();
            if (zM6070f8 || objM6051Q10 == c0769up) {
                objM6051Q10 = new ip0(gy5Var, (byte) 25);
                k93Var.m6083l0(objM6051Q10);
            }
            m7356f(z14.m12788B(ob5VarMo10593a2, (y73) objM6051Q10), k93Var, 0);
            ob5 ob5VarM5437E = j15.m5437E(ob8.m7960d(lb5Var, 1.0f));
            final float f3 = f2;
            final boolean z5 = z4;
            bh1 bh1VarM2831y = e72.m2831y(145485117, new n83() { // from class: kw6
                /* JADX WARN: Code duplicated, block: B:106:0x03dc A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:62:0x02cb  */
                /* JADX WARN: Code duplicated, block: B:64:0x02d3  */
                /* JADX WARN: Code duplicated, block: B:68:0x031b  */
                /* JADX WARN: Code duplicated, block: B:72:0x037e  */
                /* JADX WARN: Code duplicated, block: B:74:0x0386  */
                /* JADX WARN: Code duplicated, block: B:78:0x03a5  */
                /* JADX WARN: Code duplicated, block: B:81:0x03c3  */
                /* JADX WARN: Code duplicated, block: B:83:0x03cf  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r15v1 */
                /* JADX WARN: Type inference failed for: r15v10 */
                /* JADX WARN: Type inference failed for: r15v11 */
                /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r15v4 */
                /* JADX WARN: Type inference failed for: r15v5, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r15v7 */
                /* JADX WARN: Type inference failed for: r15v8 */
                /* JADX WARN: Type inference failed for: r15v9, types: [boolean, int] */
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj, Object obj2, Object obj3) {
                    float f4;
                    float f5;
                    float f6;
                    float f7;
                    ?? r15;
                    float f8;
                    lb5 lb5Var2;
                    jg8 jg8Var5;
                    C0769up c0769up2;
                    boolean z6;
                    ?? r16;
                    k93 k93Var3;
                    lb5 lb5Var3;
                    float f9;
                    float f10;
                    C0769up c0769up3;
                    Object obj4;
                    boolean zM6070f9;
                    Object obj5;
                    jg8 jg8Var6;
                    C0769up c0769up4;
                    k93 k93Var4;
                    int i7;
                    int i8;
                    jg8 jg8Var7;
                    boolean zM6070f10;
                    ?? r17;
                    Object obj6;
                    wz0 wz0Var = (wz0) obj;
                    k93 k93Var5 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    wz0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= k93Var5.m6070f(wz0Var) ? 4 : 2;
                    }
                    if (k93Var5.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                        boolean z7 = gb2.m3990b(wz0Var.m11728c(), 640.0f) < 0;
                        float f11 = gb2.m3990b(wz0Var.m11729d(), 350.0f) < 0 ? 20.0f : 22.0f;
                        float fM11729d = wz0Var.m11729d() - (2.0f * f11);
                        e42 e42Var2 = e42Var;
                        int iMo849H0 = e42Var2.mo849H0(fM11729d);
                        if (iMo849H0 < 1) {
                            iMo849H0 = 1;
                        }
                        long jM8072b = ol1.m8072b(0, iMo849H0, 0, 0, 13);
                        zw8 zw8Var = zw8VarM4226E;
                        C0699st c0699st3 = c0699st2;
                        lx8 lx8Var2 = lx8Var;
                        float fMo854b1 = e42Var2.mo854b0((int) (zw8.m13150b(zw8Var, c0699st3, lx8Var2, 0, false, 0, jM8072b, null, null, null, 1980).f32984c & 4294967295L));
                        float f12 = z7 ? 88.0f : 96.0f;
                        gb2 gb2Var = new gb2((wz0Var.m11728c() - fMo854b1) - 30.0f);
                        gb2 gb2Var2 = new gb2(f12);
                        if (gb2Var.compareTo(gb2Var2) < 0) {
                            gb2Var = gb2Var2;
                        }
                        float f13 = gb2Var.f10801i;
                        gb2 gb2Var3 = new gb2(f13 - 72.0f);
                        gb2 gb2Var4 = new gb2(104.0f);
                        if (gb2Var3.compareTo(gb2Var4) < 0) {
                            gb2Var3 = gb2Var4;
                        }
                        boolean zBooleanValue = ((Boolean) jg8Var.getValue()).booleanValue();
                        jg8 jg8Var8 = gy5Var;
                        float f14 = gb2Var3.f10801i;
                        if (zBooleanValue) {
                            k93Var5.m6065c0(525806186);
                            f7 = f14;
                            f6 = f11;
                            f5 = f13;
                            r15 = 0;
                            f4 = f12;
                            mw6.m7355e(wz0Var.m11729d(), f7, fMo854b0, jg8Var8, z, z2, z5, f3, w73Var2, bh1Var, k93Var5, 0);
                            k93Var5.m6090p(false);
                        } else {
                            f4 = f12;
                            f5 = f13;
                            f6 = f11;
                            f7 = f14;
                            r15 = 0;
                            k93Var5.m6065c0(526016645);
                            k93Var5.m6090p(false);
                        }
                        lb5 lb5Var4 = lb5.f19503i;
                        ob5 ob5VarM7531R = ni0.m7531R(ld0.m6747Q(e72.m2815i(ni0.m7533T(ob8.m7960d(lb5Var4, 1.0f), 0.0f, 72.0f, 0.0f, 0.0f, 13)), jy7VarM6740H, ((Boolean) jg8Var4.getValue()).booleanValue(), 12), f6, 0.0f, 2);
                        C0890xz c0890xz = r00.f29642c;
                        kx0 kx0Var = fv7.f10117v;
                        xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var5, r15);
                        int iHashCode2 = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l2 = k93Var5.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var5, ob5VarM7531R);
                        ni1.f23866d.getClass();
                        k93Var5.m6071f0();
                        boolean z8 = k93Var5.f17469S;
                        dc4 dc4Var = te4.f33812a0;
                        if (z8) {
                            k93Var5.m6080k(dc4Var);
                        } else {
                            k93Var5.m6089o0();
                        }
                        qh1 qh1Var = fv7.f10075F;
                        tt4.m10372G(qh1Var, k93Var5, xc1VarM11457a);
                        qh1 qh1Var2 = fv7.f10074E;
                        tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l2);
                        Integer numValueOf = Integer.valueOf(iHashCode2);
                        qh1 qh1Var3 = fv7.f10076G;
                        tt4.m10372G(qh1Var3, k93Var5, numValueOf);
                        tt4.m10369D(k93Var5);
                        qh1 qh1Var4 = fv7.f10073D;
                        tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P2);
                        float f15 = f4;
                        xo4.m12268c(k93Var5, ob8.m7964h(lb5Var4, f15 - 72.0f));
                        ob5 ob5VarM7962f = ob8.m7962f(lb5Var4, 1.0f);
                        float f16 = f5;
                        boolean zM6064c = k93Var5.m6064c(f16) | k93Var5.m6064c(f15) | k93Var5.m6070f(jg8Var8);
                        Object objM6051Q11 = k93Var5.m6051Q();
                        C0769up c0769up5 = ti1.f33974a;
                        Object obj7 = objM6051Q11;
                        if (zM6064c || objM6051Q11 == c0769up5) {
                            hb3 hb3Var = new hb3(f16, f15, jg8Var8, (byte) 2);
                            k93Var5.m6083l0(hb3Var);
                            obj7 = hb3Var;
                        }
                        ob5 ob5VarM12788B = z14.m12788B(ob5VarM7962f, (y73) obj7);
                        Object objM6051Q12 = k93Var5.m6051Q();
                        Object obj8 = objM6051Q12;
                        if (objM6051Q12 == c0769up5) {
                            mu6 mu6Var = new mu6((byte) 2);
                            k93Var5.m6083l0(mu6Var);
                            obj8 = mu6Var;
                        }
                        ob5 ob5VarM2744b = e38.m2744b(ob5VarM12788B, r15, (y73) obj8);
                        float f17 = f7;
                        float f18 = f6;
                        pw8.m8566c(c0699st3, ob5VarM2744b, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, lx8Var2, k93Var5, 0, 0, 262140);
                        k93 k93Var6 = k93Var5;
                        if (((Boolean) jg8Var3.getValue()).booleanValue()) {
                            k93Var6.m6065c0(-542968541);
                            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var4, 1.0f);
                            boolean zM6064c2 = k93Var6.m6064c(f16) | k93Var6.m6064c(f15) | k93Var6.m6070f(jg8Var8);
                            Object objM6051Q13 = k93Var6.m6051Q();
                            if (zM6064c2) {
                                c0769up3 = c0769up5;
                            } else {
                                c0769up3 = c0769up5;
                                obj4 = objM6051Q13;
                                if (objM6051Q13 == c0769up3) {
                                }
                                ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM7962f2, (y73) obj4);
                                xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var6, 0);
                                int iHashCode3 = Long.hashCode(k93Var6.f17470T);
                                n16 n16VarM6082l3 = k93Var6.m6082l();
                                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var6, ob5VarM12788B2);
                                k93Var6.m6071f0();
                                if (k93Var6.f17469S) {
                                    k93Var6.m6080k(dc4Var);
                                } else {
                                    k93Var6.m6089o0();
                                }
                                tt4.m10372G(qh1Var, k93Var6, xc1VarM11457a2);
                                tt4.m10372G(qh1Var2, k93Var6, n16VarM6082l3);
                                ml1.m7232t(iHashCode3, k93Var6, qh1Var3, k93Var6);
                                tt4.m10372G(qh1Var4, k93Var6, ob5VarM11941P3);
                                xo4.m12268c(k93Var6, ob8.m7964h(lb5Var4, 22.0f));
                                String strM2880a = ec4.m2880a((dl8) kk8.f18194k.getValue(), new Object[0], k93Var6);
                                long jM8959o = qu4.m8959o(12);
                                long jM8959o2 = qu4.m8959o(20);
                                long j2 = mw6.f22884b;
                                zM6070f9 = k93Var6.m6070f(jg8Var8);
                                Object objM6051Q14 = k93Var6.m6051Q();
                                obj5 = objM6051Q14;
                                if (zM6070f9 || objM6051Q14 == c0769up3) {
                                    ip0 ip0Var = new ip0(jg8Var8, (byte) 22);
                                    k93Var6.m6083l0(ip0Var);
                                    obj5 = ip0Var;
                                }
                                lb5Var2 = lb5Var4;
                                jg8Var6 = jg8Var8;
                                c0769up4 = c0769up3;
                                pw8.m8565b(strM2880a, z14.m12788B(lb5Var4, (y73) obj5), j2, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var6, 24960, 48, 259944);
                                k93Var4 = k93Var6;
                                xo4.m12268c(k93Var4, ob8.m7964h(lb5Var2, 22.0f));
                                k93Var4.m6065c0(1128679822);
                                i7 = 0;
                                for (Object obj9 : mw6.m7358h()) {
                                    i8 = i7 + 1;
                                    if (i7 >= 0) {
                                        zl5.m13018R();
                                        throw null;
                                    }
                                    C0711t4 c0711t4 = (C0711t4) obj9;
                                    ob5 ob5VarM7962f3 = ob8.m7962f(lb5Var2, 1.0f);
                                    jg8Var7 = jg8Var6;
                                    zM6070f10 = k93Var4.m6070f(jg8Var7) | k93Var4.m6066d(i7);
                                    Object objM6051Q15 = k93Var4.m6051Q();
                                    C0769up c0769up6 = c0769up4;
                                    if (!zM6070f10 || objM6051Q15 == c0769up6) {
                                        r17 = 0;
                                        hw6 hw6Var = new hw6(jg8Var7, i7, (byte) 0);
                                        k93Var4.m6083l0(hw6Var);
                                        obj6 = hw6Var;
                                    } else {
                                        r17 = 0;
                                        obj6 = objM6051Q15;
                                    }
                                    mw6.m7354d(c0711t4, z14.m12788B(ob5VarM7962f3, (y73) obj6), k93Var4, r17);
                                    if (i7 != mw6.m7358h().size() - 1) {
                                        tc5.m10179v(k93Var4, 2145785416, lb5Var2, 18.0f, k93Var4);
                                    } else {
                                        k93Var4.m6065c0(2094867288);
                                    }
                                    k93Var4.m6090p(r17);
                                    i7 = i8;
                                    jg8Var6 = jg8Var7;
                                    c0769up4 = c0769up6;
                                }
                                jg8Var5 = jg8Var6;
                                c0769up2 = c0769up4;
                                f8 = 24.0f;
                                z6 = true;
                                r16 = 0;
                                ov6.m8170A(k93Var4, false, lb5Var2, 24.0f, k93Var4);
                                k93Var4.m6090p(true);
                                k93Var4.m6090p(false);
                                k93Var3 = k93Var4;
                            }
                            hb3 hb3Var2 = new hb3(f16, f15, jg8Var8, (byte) 3);
                            k93Var6.m6083l0(hb3Var2);
                            obj4 = hb3Var2;
                            ob5 ob5VarM12788B3 = z14.m12788B(ob5VarM7962f2, (y73) obj4);
                            xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz, kx0Var, k93Var6, 0);
                            int iHashCode4 = Long.hashCode(k93Var6.f17470T);
                            n16 n16VarM6082l4 = k93Var6.m6082l();
                            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var6, ob5VarM12788B3);
                            k93Var6.m6071f0();
                            if (k93Var6.f17469S) {
                                k93Var6.m6080k(dc4Var);
                            } else {
                                k93Var6.m6089o0();
                            }
                            tt4.m10372G(qh1Var, k93Var6, xc1VarM11457a3);
                            tt4.m10372G(qh1Var2, k93Var6, n16VarM6082l4);
                            ml1.m7232t(iHashCode4, k93Var6, qh1Var3, k93Var6);
                            tt4.m10372G(qh1Var4, k93Var6, ob5VarM11941P4);
                            xo4.m12268c(k93Var6, ob8.m7964h(lb5Var4, 22.0f));
                            String strM2880a2 = ec4.m2880a((dl8) kk8.f18194k.getValue(), new Object[0], k93Var6);
                            long jM8959o3 = qu4.m8959o(12);
                            long jM8959o4 = qu4.m8959o(20);
                            long j3 = mw6.f22884b;
                            zM6070f9 = k93Var6.m6070f(jg8Var8);
                            Object objM6051Q16 = k93Var6.m6051Q();
                            obj5 = objM6051Q16;
                            if (zM6070f9) {
                                ip0 ip0Var2 = new ip0(jg8Var8, (byte) 22);
                                k93Var6.m6083l0(ip0Var2);
                                obj5 = ip0Var2;
                            } else {
                                ip0 ip0Var3 = new ip0(jg8Var8, (byte) 22);
                                k93Var6.m6083l0(ip0Var3);
                                obj5 = ip0Var3;
                            }
                            lb5Var2 = lb5Var4;
                            jg8Var6 = jg8Var8;
                            c0769up4 = c0769up3;
                            pw8.m8565b(strM2880a2, z14.m12788B(lb5Var4, (y73) obj5), j3, jM8959o3, null, null, q03VarM1997D, 0L, null, null, jM8959o4, 0, false, 0, 0, null, null, k93Var6, 24960, 48, 259944);
                            k93Var4 = k93Var6;
                            xo4.m12268c(k93Var4, ob8.m7964h(lb5Var2, 22.0f));
                            k93Var4.m6065c0(1128679822);
                            i7 = 0;
                            while (r0.hasNext()) {
                                i8 = i7 + 1;
                                if (i7 >= 0) {
                                    zl5.m13018R();
                                    throw null;
                                }
                                C0711t4 c0711t5 = (C0711t4) obj9;
                                ob5 ob5VarM7962f4 = ob8.m7962f(lb5Var2, 1.0f);
                                jg8Var7 = jg8Var6;
                                zM6070f10 = k93Var4.m6070f(jg8Var7) | k93Var4.m6066d(i7);
                                Object objM6051Q17 = k93Var4.m6051Q();
                                C0769up c0769up7 = c0769up4;
                                if (zM6070f10) {
                                    r17 = 0;
                                    hw6 hw6Var2 = new hw6(jg8Var7, i7, (byte) 0);
                                    k93Var4.m6083l0(hw6Var2);
                                    obj6 = hw6Var2;
                                } else {
                                    r17 = 0;
                                    hw6 hw6Var3 = new hw6(jg8Var7, i7, (byte) 0);
                                    k93Var4.m6083l0(hw6Var3);
                                    obj6 = hw6Var3;
                                }
                                mw6.m7354d(c0711t5, z14.m12788B(ob5VarM7962f4, (y73) obj6), k93Var4, r17);
                                if (i7 != mw6.m7358h().size() - 1) {
                                    tc5.m10179v(k93Var4, 2145785416, lb5Var2, 18.0f, k93Var4);
                                } else {
                                    k93Var4.m6065c0(2094867288);
                                }
                                k93Var4.m6090p(r17);
                                i7 = i8;
                                jg8Var6 = jg8Var7;
                                c0769up4 = c0769up7;
                            }
                            jg8Var5 = jg8Var6;
                            c0769up2 = c0769up4;
                            f8 = 24.0f;
                            z6 = true;
                            r16 = 0;
                            ov6.m8170A(k93Var4, false, lb5Var2, 24.0f, k93Var4);
                            k93Var4.m6090p(true);
                            k93Var4.m6090p(false);
                            k93Var3 = k93Var4;
                        } else {
                            f8 = 24.0f;
                            lb5Var2 = lb5Var4;
                            jg8Var5 = jg8Var8;
                            c0769up2 = c0769up5;
                            z6 = true;
                            r16 = 0;
                            k93Var6.m6065c0(-541665425);
                            k93Var6.m6090p(false);
                            k93Var3 = k93Var6;
                        }
                        k93Var3.m6090p(z6);
                        if (((Boolean) jg8Var2.getValue()).booleanValue()) {
                            k93Var3.m6065c0(527972001);
                            boolean z9 = z6;
                            lb5 lb5Var5 = lb5Var2;
                            f9 = f18;
                            ob5 ob5VarM7533T = ni0.m7533T(lb5Var5, f9, 0.0f, 0.0f, 0.0f, 14);
                            lb5Var3 = lb5Var5;
                            f10 = f17;
                            ob5 ob5VarM7970n = ob8.m7970n(jo7.m5784G(ob5VarM7533T, 0.0f, f10, z9 ? 1 : 0), 48.0f);
                            boolean zM6070f11 = k93Var3.m6070f(jg8Var5);
                            Object objM6051Q18 = k93Var3.m6051Q();
                            Object obj10 = objM6051Q18;
                            if (zM6070f11 || objM6051Q18 == c0769up2) {
                                ip0 ip0Var4 = new ip0(jg8Var5, (byte) 23);
                                k93Var3.m6083l0(ip0Var4);
                                obj10 = ip0Var4;
                            }
                            mw6.m7351a(str, z14.m12788B(ob5VarM7970n, (y73) obj10), k93Var3, r16);
                            k93Var3.m6090p(r16);
                        } else {
                            lb5Var3 = lb5Var2;
                            f9 = f18;
                            f10 = f17;
                            k93Var3.m6065c0(528314117);
                            k93Var3.m6090p(r16);
                        }
                        lx5 lx5VarM4698b = hr3.m4698b((ae2) ud2.f35480v.getValue(), k93Var3, r16);
                        float f19 = f9;
                        float f20 = f10;
                        ob5 ob5VarM7533T2 = ni0.m7533T(wz0Var.m11727b(lb5Var3, fv7.f10107l), 0.0f, 0.0f, f19, 0.0f, 11);
                        boolean zM6064c3 = k93Var3.m6064c(f20) | k93Var3.m6070f(jg8Var5);
                        Object objM6051Q19 = k93Var3.m6051Q();
                        Object obj11 = objM6051Q19;
                        if (zM6064c3 || objM6051Q19 == c0769up2) {
                            ib3 ib3Var = new ib3(f20, jg8Var5, (byte) 2);
                            k93Var3.m6083l0(ib3Var);
                            obj11 = ib3Var;
                        }
                        vv6.m11118d(lx5VarM4698b, "LANE", ob8.m7971o(jo7.m5782E(ob5VarM7533T2, (y73) obj11), 65.0f, f8), null, null, 0.0f, null, k93Var3, 56, 120);
                        mw6.m7352b(r16, w73Var, k93Var3, ni0.m7533T(lb5Var3, f19, 16.0f, 0.0f, 0.0f, 12));
                    } else {
                        k93Var5.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var);
            k93Var2 = k93Var;
            C0863x8.m11953b(ob5VarM5437E, null, bh1VarM2831y, k93Var2, 3072, 6);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: lw6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    mw6.m7357g(str, w73Var, ob5Var, z, z2, z3, f, w73Var2, bh1Var, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: h */
    public static final List m7358h() {
        return zl5.m13005E(new C0711t4(0, jd4.m5641b(mc4.f21478S4, new Object[0]), jd4.m5641b(mc4.f21349Ja, new Object[0]), null), new C0711t4(1, jd4.m5641b(mc4.f21380Lb, new Object[0]), jd4.m5641b(mc4.f21955x7, new Object[0]), "FLAC"), new C0711t4(2, jd4.m5641b(mc4.f21868rd, new Object[0]), jd4.m5641b(mc4.f21240C6, new Object[0]), jd4.m5641b(mc4.f21457Qd, new Object[0])), new C0711t4(3, jd4.m5641b(mc4.f21884sd, new Object[0]), jd4.m5641b(mc4.f21526V7, new Object[0]), null), new C0711t4(4, jd4.m5641b(mc4.f21735j7, new Object[0]), jd4.m5641b(mc4.f21568Y4, new Object[0]), jd4.m5641b(mc4.f21718i5, new Object[0])));
    }
}
