package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: xa */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0865xa {

    /* JADX INFO: renamed from: a */
    public static final long f39997a = jo7.m5801h(4287466893L);

    /* JADX INFO: renamed from: a */
    public static final void m11989a(String str, ob5 ob5Var, k93 k93Var, int i) {
        boolean z;
        k93Var.m6067d0(-552692429);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob5Var, ot7.f26218a), jo7.m5801h(4280558628L), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM11969p);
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
            pr3 pr3VarM9670q = s85.m9670q();
            lb5 lb5Var = lb5.f19503i;
            lq3.m6935a(pr3VarM9670q, null, ob8.m7960d(lb5Var, 0.65f), f39997a, k93Var, 3504, 0);
            if (nl8.m7654p0(str)) {
                z = false;
                k93Var.m6065c0(681907541);
            } else {
                k93Var.m6065c0(681821051);
                l14.m6457d(str, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, (i3 & 14) | 12583344, 0, 8056);
                z = false;
            }
            k93Var.m6090p(z);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0680sa(str, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m11990b(final List list, final w73 w73Var, final ob5 ob5Var, k93 k93Var, final int i) {
        int i2;
        hj7 hj7VarM6095u;
        m83 m83Var;
        k93 k93Var2 = k93Var;
        list.getClass();
        w73Var.getClass();
        k93Var2.m6067d0(480505455);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(list) : k93Var2.m6074h(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6070f(ob5Var) ? 256 : 128;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            C0568pa c0568pa = (C0568pa) xb1.m12060k0(list);
            if (c0568pa == null) {
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                }
                final byte b = 0;
                m83Var = new m83() { // from class: ta
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        int i3 = i;
                        ob5 ob5Var2 = ob5Var;
                        w73 w73Var2 = w73Var;
                        List list2 = list;
                        k93 k93Var3 = (k93) obj;
                        ((Integer) obj2).getClass();
                        int i4 = i3 | 1;
                        switch (b2) {
                            case 0:
                                AbstractC0865xa.m11990b(list2, w73Var2, ob5Var2, k93Var3, i15.m4828F(i4));
                                break;
                            default:
                                AbstractC0865xa.m11990b(list2, w73Var2, ob5Var2, k93Var3, i15.m4828F(i4));
                                break;
                        }
                        return dc9Var;
                    }
                };
            } else {
                byte b2 = 3;
                List listM12033M0 = xb1.m12033M0(list, 3);
                ob5 ob5VarM2498q = ds7.m2498q(ob8.m7966j(ob5Var, 48.0f, 0.0f, 2), false, null, new tr7(0), w73Var, 11);
                Object objM6051Q = k93Var2.m6051Q();
                byte b3 = 14;
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new C0856x1(b3);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM2744b = e38.m2744b(ob5VarM2498q, false, (y73) objM6051Q);
                cu7 cu7VarM628a = au7.m628a(new C0964zz(8.0f, true, new fr2(b2)), fv7.f10115t, k93Var2, 54);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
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
                float size = ((listM12033M0.size() - 1) * 14.0f) + 24.0f;
                lb5 lb5Var = lb5.f19503i;
                ob5 ob5VarM7966j = ob8.m7966j(ob8.m7974r(lb5Var, size), 24.0f, 0.0f, 2);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7966j);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                Iterator itM8190r = ov6.m8190r(k93Var2, ob5VarM11941P2, qh1Var4, -402906132, listM12033M0);
                int i3 = 0;
                while (itM8190r.hasNext()) {
                    Object next = itM8190r.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    m11989a(((C0568pa) next).f26980c, ob8.m7970n(jo7.m5784G(lb5Var, i3 * 14.0f, 0.0f, 2), 24.0f), k93Var2, 0);
                    i3 = i4;
                }
                k93Var2.m6090p(false);
                k93Var2.m6090p(true);
                pw8.m8565b(c0568pa.f26979b, new if4(1.0f, false), bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241512);
                k93Var2 = k93Var;
                if (list.size() > 1) {
                    k93Var2.m6065c0(534728486);
                    pw8.m8565b(ec4.m2880a((dl8) gk8.f11379V.getValue(), new Object[]{Integer.valueOf(list.size() - 1)}, k93Var2), null, f39997a, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, 24960, 24576, 245610);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(534900815);
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(true);
            }
            hj7VarM6095u.f12920d = m83Var;
        }
        k93Var2.m6056W();
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            final byte b4 = 1;
            m83Var = new m83() { // from class: ta
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b5 = b4;
                    dc9 dc9Var = dc9.f5870a;
                    int i5 = i;
                    ob5 ob5Var2 = ob5Var;
                    w73 w73Var2 = w73Var;
                    List list2 = list;
                    k93 k93Var3 = (k93) obj;
                    ((Integer) obj2).getClass();
                    int i6 = i5 | 1;
                    switch (b5) {
                        case 0:
                            AbstractC0865xa.m11990b(list2, w73Var2, ob5Var2, k93Var3, i15.m4828F(i6));
                            break;
                        default:
                            AbstractC0865xa.m11990b(list2, w73Var2, ob5Var2, k93Var3, i15.m4828F(i6));
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m11991c(List list, w73 w73Var, y73 y73Var, k93 k93Var, int i) {
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(-1254972909);
        int i2 = i | (k93Var.m6070f(list) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        int i3 = i2 | (k93Var.m6074h(y73Var) ? 256 : 128);
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            mt7 mt7VarM8137c = ot7.m8137c(30.0f, 30.0f, 12);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = zl5.m13004D(new pe8(jo7.m5801h(4280953386L), 4539628425446424576L, 1.6f, 0.5f, 0.22f));
                k93Var.m6083l0(objM6051Q);
            }
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, mt7VarM8137c, jo7.m5801h(4279242768L), 0L, bc1.m1005c(0.7f, bc1.f2448b), ld0.f19570e, null, null, e72.m2831y(1672368255, new kh4((List) objM6051Q, list, bz0VarM5341K, y73Var, (byte) 1), k93Var), k93Var, ((i3 >> 3) & 14) | 100663296, 197040, 26232);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0605qa((byte) 0, i, list, w73Var, y73Var);
        }
    }
}
