package p000;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ar4 {

    /* JADX INFO: renamed from: a */
    public static final long f1532a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f1533b = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: c */
    public static final o98 f1534c;

    static {
        o98 o98Var = p98.f26972a;
        ay3 ay3VarM11767B = x11.m11767B(x11.m11780Q(1400, 0, cf2.f4166c, 2), null, 0L, 6);
        long j = bc1.f2451e;
        f1534c = o98.m7829a(o98Var, ay3VarM11767B, zl5.m13005E(new bc1(bc1.m1005c(0.55f, j)), new bc1(j), new bc1(bc1.m1005c(0.55f, j))), 220.0f, 22);
    }

    /* JADX INFO: renamed from: a */
    public static final void m550a(f98 f98Var, int i, k93 k93Var, int i2) {
        byte b;
        byte b2;
        ob5 ob5VarM6216A;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        kx0 kx0Var = fv7.f10117v;
        k93Var.m6067d0(-11940851);
        int i3 = (k93Var.m6074h(f98Var) ? 4 : 2) | i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            if (f98Var == null) {
                k93Var.m6065c0(1409747829);
                k93Var.m6090p(false);
                ob5VarM6216A = lb5Var;
                b2 = 3;
            } else {
                b2 = 3;
                k93Var.m6065c0(1409748573);
                ob5VarM6216A = kf2.m6216A(lb5Var, f98Var, k93Var, 70 | ((i3 << 3) & 112), 0);
                k93Var.m6090p(false);
            }
            ob5 ob5VarMo6714D = ob5VarM7962f.mo6714D(ob5VarM6216A);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new ui4((byte) 19);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarMo6714D, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, kx0Var, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2743a);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
            k93Var.m6065c0(1739142055);
            int i4 = 0;
            while (i4 < i) {
                ob5 ob5VarM7964h = ob8.m7964h(ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 0.0f, 11.0f, 1), 48.0f);
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7964h);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                int i5 = i4;
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, cu7VarM628a);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P2);
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7970n(lb5Var, 44.0f), jo7.m5801h(4280887593L), ot7.m8136b(10.0f)));
                if4 if4VarM10165h = tc5.m10165h(lb5Var, 12.0f, k93Var, 1.0f, true);
                xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(9.0f, true, new fr2(b2)), kx0Var, k93Var, 6);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, if4VarM10165h);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a2);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P3);
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, 0.72f), 15.0f), jo7.m5801h(4280887593L), ot7.m8136b(4.0f)));
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, 0.46f), 11.0f), jo7.m5801h(4280887593L), ot7.m8136b(4.0f)));
                k93Var.m6090p(true);
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7974r(lb5Var, 28.0f), 11.0f), jo7.m5801h(4280887593L), ot7.m8136b(4.0f)));
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 24.0f));
                k93Var.m6090p(true);
                i4 = i5 + 1;
                b2 = 3;
            }
            b = 0;
            k93Var.m6090p(false);
            k93Var.m6090p(true);
        } else {
            b = 0;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new uq4(f98Var, i, i2, b);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee  */
    /* JADX INFO: renamed from: b */
    public static final void m551b(final j39 j39Var, k93 k93Var, final int i) {
        m83 m83Var;
        hj7 hj7VarM6095u;
        ae2 ae2Var;
        lb5 lb5Var;
        k93Var.m6067d0(1637259681);
        int i2 = ((i & 8) == 0 ? k93Var.m6070f(j39Var) : k93Var.m6074h(j39Var) ? 4 : 2) | i;
        final byte b = 1;
        final byte b2 = 0;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            String lowerCase = nl8.m7639L0(j39Var.f15652b).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            switch (lowerCase) {
                case "apple_music":
                    ae2Var = (ae2) ud2.f35471m.getValue();
                    lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 5.0f));
                    if (r00.m9108q0(new String[]{"apple", "apple_music", "applemusic"}).contains(lowerCase)) {
                        k93Var.m6065c0(1448543283);
                        vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{lowerCase}, k93Var), ob8.m7970n(lb5Var, 12.0f), null, null, 0.0f, null, k93Var, 392, 120);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(1955017938);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 12.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    }
                    break;
                case "spotify":
                    ae2Var = (ae2) ud2.f35477s.getValue();
                    lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 5.0f));
                    if (r00.m9108q0(new String[]{"apple", "apple_music", "applemusic"}).contains(lowerCase)) {
                        k93Var.m6065c0(1448543283);
                        vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{lowerCase}, k93Var), ob8.m7970n(lb5Var, 12.0f), null, null, 0.0f, null, k93Var, 392, 120);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(1955017938);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 12.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    }
                    break;
                case "telegram":
                    ae2Var = (ae2) ud2.f35478t.getValue();
                    lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 5.0f));
                    if (r00.m9108q0(new String[]{"apple", "apple_music", "applemusic"}).contains(lowerCase)) {
                        k93Var.m6065c0(1448543283);
                        vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{lowerCase}, k93Var), ob8.m7970n(lb5Var, 12.0f), null, null, 0.0f, null, k93Var, 392, 120);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(1955017938);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 12.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    }
                    break;
                case "applemusic":
                    ae2Var = (ae2) ud2.f35471m.getValue();
                    lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 5.0f));
                    if (r00.m9108q0(new String[]{"apple", "apple_music", "applemusic"}).contains(lowerCase)) {
                        k93Var.m6065c0(1448543283);
                        vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{lowerCase}, k93Var), ob8.m7970n(lb5Var, 12.0f), null, null, 0.0f, null, k93Var, 392, 120);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(1955017938);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 12.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    }
                    break;
                case "soundcloud":
                    ae2Var = (ae2) ud2.f35476r.getValue();
                    lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 5.0f));
                    if (r00.m9108q0(new String[]{"apple", "apple_music", "applemusic"}).contains(lowerCase)) {
                        k93Var.m6065c0(1448543283);
                        vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{lowerCase}, k93Var), ob8.m7970n(lb5Var, 12.0f), null, null, 0.0f, null, k93Var, 392, 120);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(1955017938);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 12.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    }
                    break;
                case "apple":
                    ae2Var = (ae2) ud2.f35471m.getValue();
                    lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 5.0f));
                    if (r00.m9108q0(new String[]{"apple", "apple_music", "applemusic"}).contains(lowerCase)) {
                        k93Var.m6065c0(1448543283);
                        vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{lowerCase}, k93Var), ob8.m7970n(lb5Var, 12.0f), null, null, 0.0f, null, k93Var, 392, 120);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(1955017938);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 12.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    }
                    break;
                default:
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        m83Var = new m83() { // from class: yq4
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                byte b3 = b2;
                                dc9 dc9Var = dc9.f5870a;
                                byte b4 = i;
                                j39 j39Var2 = j39Var;
                                k93 k93Var2 = (k93) obj;
                                ((Integer) obj2).getClass();
                                int i3 = b4 | 1;
                                switch (b3) {
                                    case 0:
                                        ar4.m551b(j39Var2, k93Var2, i15.m4828F(i3));
                                        break;
                                    default:
                                        ar4.m551b(j39Var2, k93Var2, i15.m4828F(i3));
                                        break;
                                }
                                return dc9Var;
                            }
                        };
                    }
            }
        }
        k93Var.m6056W();
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            m83Var = new m83() { // from class: yq4
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = b;
                    dc9 dc9Var = dc9.f5870a;
                    byte b4 = i;
                    j39 j39Var2 = j39Var;
                    k93 k93Var2 = (k93) obj;
                    ((Integer) obj2).getClass();
                    int i3 = b4 | 1;
                    switch (b3) {
                        case 0:
                            ar4.m551b(j39Var2, k93Var2, i15.m4828F(i3));
                            break;
                        default:
                            ar4.m551b(j39Var2, k93Var2, i15.m4828F(i3));
                            break;
                    }
                    return dc9Var;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m552c(uk5 uk5Var, w73 w73Var, k93 k93Var, int i) {
        String strM2880a;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(113842734);
        int i2 = i | (k93Var2.m6070f(uk5Var) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5.f19503i, 1.0f), 0.0f, 12.0f, 1);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new ui4((byte) 20);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7531R, false, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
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
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            if (uk5Var instanceof qk5) {
                k93Var2.m6065c0(723450233);
                strM2880a = ec4.m2880a((dl8) gk8.f11350G0.getValue(), new Object[0], k93Var2);
            } else {
                k93Var2.m6065c0(723452129);
                strM2880a = ec4.m2880a((dl8) oj8.f25624O0.getValue(), new Object[0], k93Var2);
            }
            k93Var2.m6090p(false);
            pw8.m8565b(strM2880a, null, f1533b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            k93Var2 = k93Var;
            o99.m7873s(w73Var, null, false, null, null, null, vv6.f37664l, k93Var2, ((i2 >> 3) & 14) | 805306368, 510);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new vq4(uk5Var, w73Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m553d(br4 br4Var, boolean z, w73 w73Var, k93 k93Var, int i) {
        String strM2880a;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(216796423);
        int i2 = i | (k93Var2.m6074h(br4Var) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128);
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(z ? 180.0f : 0.0f, x11.m11780Q(200, 0, null, 6), "history-stack-arrow", k93Var2, 3120, 20);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM2477S = ds7.m2477S(ni0.m7533T(lb5Var, 56.0f, 0.0f, 0.0f, 0.0f, 14), "history_stack_toggle_" + br4Var.m1311a());
            boolean z2 = (i2 & 112) == 32;
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z2 || objM6051Q == c0769up) {
                objM6051Q = new h20((byte) 12, z);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM2477S, false, (y73) objM6051Q);
            if (z) {
                k93Var2.m6065c0(-2112019308);
                strM2880a = ec4.m2880a((dl8) oj8.f25663l0.getValue(), new Object[0], k93Var2);
            } else {
                k93Var2.m6065c0(-2112017678);
                strM2880a = ec4.m2880a((dl8) xj8.f40458f0.getValue(), new Object[0], k93Var2);
            }
            k93Var2.m6090p(false);
            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7966j(qp4.m8834C(ob5VarM2744b, 0.0f, false, strM2880a, new tr7(0), w73Var, 3), 44.0f, 0.0f, 2), 0.0f, 0.0f, 8.0f, 0.0f, 11);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            int size = br4Var.f3176a.size();
            String str = size + " " + jd4.m5642c(size, mc4.f21243C9, mc4.f21213A9, mc4.f21228B9, new Object[0]);
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8959o = qu4.m8959o(12);
            long j = f1533b;
            pw8.m8565b(str, null, j, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 4.0f));
            pr3 pr3VarM349r = AbstractC0021ak.m349r();
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 18.0f);
            boolean zM6070f = k93Var.m6070f(jg8VarM8873b);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up) {
                objM6051Q2 = new ip0(jg8VarM8873b, (byte) 14);
                k93Var.m6083l0(objM6051Q2);
            }
            lq3.m6935a(pr3VarM349r, null, z14.m12788B(ob5VarM7970n, (y73) objM6051Q2), j, k93Var, 3120, 0);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0827w9(br4Var, z, w73Var, i, (byte) 7);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m554e(nb3 nb3Var, w73 w73Var, boolean z, w73 w73Var2, k93 k93Var, int i) {
        int i2;
        ob5 ob5VarM2743a;
        k93Var.m6067d0(1834986148);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(nb3Var) : k93Var.m6074h(nb3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7964h = ob8.m7964h(ni0.m7533T(ni0.m7531R(j15.m5440H(qp4.m8847f(ob8.m7962f(lb5Var, 1.0f))), 24.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 0.0f, 13), 46.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7964h);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z2 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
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
            int i3 = i2;
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 46.0f);
            bh1 bh1VarM2831y = e72.m2831y(-1428793470, new C0756uc(w73Var, (byte) 15), k93Var);
            int i4 = nb3.f23497d | 196608 | (i3 & 14);
            e72.m2809c(nb3Var, mt7Var, ob5VarM7970n, null, 0L, bh1VarM2831y, k93Var, i4, 24);
            ob5 ob5VarM7531R = ni0.m7531R(new if4(1.0f, true), 12.0f, 0.0f, 2);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7531R);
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
            mt7 mt7VarM8136b = ot7.m8136b(28.0f);
            ob5 ob5VarM7975s = ob8.m7975s(ob8.m7964h(lb5Var, 46.0f), 0.0f, 224.0f, 1);
            if (z) {
                k93Var.m6065c0(-1189820906);
                k93Var.m6090p(false);
                ob5VarM2743a = lb5Var;
            } else {
                k93Var.m6065c0(-1189821819);
                Object objM6051Q = k93Var.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new ui4((byte) 16);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5VarM2743a = e38.m2743a(lb5Var, (y73) objM6051Q);
                k93Var.m6090p(false);
            }
            e72.m2809c(nb3Var, mt7VarM8136b, ob5VarM7975s.mo6714D(ob5VarM2743a), w73Var2, 0L, vv6.f37662j, k93Var, i4 | (i3 & 7168), 16);
            ov6.m8195w(k93Var, true, lb5Var, 46.0f, k93Var);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0608qd((byte) 3, i, nb3Var, w73Var, w73Var2, z);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 14011. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: f */
    public static final void m555f(p000.fq4 r50, p000.y73 r51, p000.y73 r52, int r53, p000.k93 r54, int r55, int r56) {
        /*
            Method dump skipped, instruction units count: 1401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ar4.m555f(fq4, y73, y73, int, k93, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0382 A[LOOP:8: B:118:0x037c->B:120:0x0382, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:120:0x0382, please report this as an issue */
    /* JADX INFO: renamed from: g */
    public static final void m556g(fr4 fr4Var, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, y73 y73Var, y73 y73Var2, float f, ob5 ob5Var, long j, dz8 dz8Var, yi4 yi4Var, k93 k93Var, int i) {
        ob5 ob5Var2;
        long j2;
        dz8 dz8Var2;
        yi4 yi4Var2;
        k93 k93Var2;
        int i2;
        dz8 dz8VarM2183b;
        yi4 yi4VarM322a;
        ob5 ob5Var3;
        long j3;
        bs4 bs4VarM3648a;
        lb5 lb5Var;
        dz8 dz8Var3;
        Iterator it;
        bs4 bs4Var;
        String strM5641b;
        ArrayList arrayList;
        Iterator it2;
        int i3;
        ze2 ze2Var;
        Object obj;
        yi4 yi4Var3;
        f98 f98VarM6961v;
        k93 k93Var3;
        k93 k93Var4;
        k93 k93Var5 = k93Var;
        mx0 mx0Var = fv7.f10106k;
        fr4Var.getClass();
        boolean z = fr4Var.f9848c;
        boolean z2 = fr4Var.f9847b;
        long j4 = fr4Var.f9854i;
        List list = fr4Var.f9846a;
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        k93Var5.m6067d0(1660789622);
        int i4 = (i & 6) == 0 ? ((i & 8) == 0 ? k93Var5.m6070f(fr4Var) : k93Var5.m6074h(fr4Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= k93Var5.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= k93Var5.m6074h(w73Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= k93Var5.m6074h(w73Var3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= k93Var5.m6074h(w73Var4) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i4 |= k93Var5.m6074h(y73Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= k93Var5.m6074h(y73Var2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= k93Var5.m6064c(f) ? 8388608 : 4194304;
        }
        int i5 = i4 | 100663296;
        if ((i & 805306368) == 0) {
            i5 = i4 | 369098752;
        }
        if (k93Var5.m6053T(i5 & 1, (i5 & 306783379) != 306783378)) {
            k93Var5.m6058Y();
            int i6 = i & 1;
            lb5 lb5Var2 = lb5.f19503i;
            if (i6 == 0 || k93Var5.m6036B()) {
                long jM12c = c04.f3512a.mo6876m().m12c();
                i2 = i5 & (-1879048193);
                dz8.Companion.getClass();
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                zoneIdSystemDefault.getClass();
                dz8VarM2183b = cz8.m2183b(zoneIdSystemDefault);
                yi4VarM322a = aj4.m322a(0, 0, 3, k93Var5);
                ob5Var3 = lb5Var2;
                j3 = jM12c;
            } else {
                k93Var5.m6056W();
                i2 = i5 & (-1879048193);
                ob5Var3 = ob5Var;
                j3 = j;
                dz8VarM2183b = dz8Var;
                yi4VarM322a = yi4Var;
            }
            int i7 = i2;
            k93Var5.m6091q();
            boolean zM6070f = k93Var5.m6070f(list) | k93Var5.m6068e(j3) | k93Var5.m6070f(dz8VarM2183b);
            ob5 ob5Var4 = ob5Var3;
            Object objM6051Q = k93Var5.m6051Q();
            long j5 = j3;
            Object obj2 = ti1.f33974a;
            if (zM6070f || objM6051Q == obj2) {
                list.getClass();
                dz8VarM2183b.getClass();
                a04 a04Var = a04.f11k;
                bs4 bs4VarM5841a = vz4.m11174M(C0958zt.m13112r(j5), dz8VarM2183b).m5841a();
                LocalDate localDate = bs4VarM5841a.f3198i;
                cy1 cy1Var = new cy1(0, 0, 1);
                int iMo2162f = (int) (cy1Var.mo2162f() % 12);
                lb5 lb5Var3 = lb5Var2;
                if (iMo2162f != Integer.MIN_VALUE) {
                    cy1 cy1Var2 = new cy1(-((int) (cy1Var.mo2162f() / 12)), -((int) (cy1Var.mo2162f() % 12)), -1);
                    int i8 = fs4.f9917c;
                    try {
                        long j6 = cy1Var2.f5259a;
                        bs4VarM3648a = new bs4((j6 != 0 ? localDate.plusMonths(j6) : localDate).plusDays(-1L));
                    } catch (DateTimeException unused) {
                        throw new sf1("The result of adding " + localDate + " to " + bs4VarM5841a + " is out of LocalDate range.");
                    }
                } else {
                    int iMo2162f2 = (int) (cy1Var.mo2162f() / 12);
                    yy1.Companion.getClass();
                    vy1 vy1Var = yy1.f42522c;
                    vy1Var.getClass();
                    bs4 bs4VarM3648a2 = fs4.m3648a(bs4VarM5841a, -iMo2162f2, vy1Var);
                    int iMo2162f3 = (int) (cy1Var.mo2162f() % 12);
                    vy1 vy1Var2 = yy1.f42521b;
                    vy1Var2.getClass();
                    bs4 bs4VarM3648a3 = fs4.m3648a(bs4VarM3648a2, -iMo2162f3, vy1Var2);
                    ty1 ty1Var = yy1.f42520a;
                    ty1Var.getClass();
                    bs4VarM3648a = fs4.m3648a(bs4VarM3648a3, -1L, ty1Var);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : list) {
                    a04 a04Var2 = a04.f11k;
                    bs4 bs4VarM5841a2 = vz4.m11174M(C0958zt.m13112r(((eq4) obj3).f8200c), dz8VarM2183b).m5841a();
                    Object arrayList2 = linkedHashMap.get(bs4VarM5841a2);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(bs4VarM5841a2, arrayList2);
                    }
                    ((List) arrayList2).add(obj3);
                }
                ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
                Iterator it3 = linkedHashMap.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    bs4 bs4Var2 = (bs4) entry.getKey();
                    List list2 = (List) entry.getValue();
                    if (z14.m12812k(bs4Var2, bs4VarM5841a)) {
                        it = it3;
                        bs4Var = bs4VarM5841a;
                        strM5641b = jd4.m5641b(mc4.f21621bd, new Object[0]);
                    } else {
                        it = it3;
                        bs4Var = bs4VarM5841a;
                        if (z14.m12812k(bs4Var2, bs4VarM3648a)) {
                            strM5641b = jd4.m5641b(mc4.f21502Td, new Object[0]);
                        } else {
                            LocalDate localDate2 = bs4Var2.f3198i;
                            strM5641b = localDate2.getDayOfMonth() + " " + zl5.m13005E(jd4.m5641b(mc4.f21510U6, new Object[0]), jd4.m5641b(mc4.f21464R5, new Object[0]), jd4.m5641b(mc4.f21556X7, new Object[0]), jd4.m5641b(mc4.f21473S, new Object[0]), jd4.m5641b(mc4.f21631c8, new Object[0]), jd4.m5641b(mc4.f21600a7, new Object[0]), jd4.m5641b(mc4.f21540W6, new Object[0]), jd4.m5641b(mc4.f21608b0, new Object[0]), jd4.m5641b(mc4.f21634cb, new Object[0]), jd4.m5641b(mc4.f21527V8, new Object[0]), jd4.m5641b(mc4.f21467R8, new Object[0]), jd4.m5641b(mc4.f21283F4, new Object[0])).get(bs4Var2.m1316a().ordinal()) + (localDate2.getYear() != localDate.getYear() ? ov6.m8185m(localDate2.getYear(), " ") : "");
                        }
                        arrayList = new ArrayList(yb1.m12566V(list2, 10));
                        it2 = list2.iterator();
                        while (it2.hasNext()) {
                            eq4 eq4Var = (eq4) it2.next();
                            a04 a04Var3 = a04.f11k;
                            lb5 lb5Var4 = lb5Var3;
                            LocalTime localTime = vz4.m11174M(C0958zt.m13112r(eq4Var.f8200c), dz8VarM2183b).f16736i.toLocalTime();
                            localTime.getClass();
                            new us4(localTime);
                            arrayList.add(new fq4(eq4Var, nl8.m7659u0(2, String.valueOf(localTime.getHour())) + ":" + nl8.m7659u0(2, String.valueOf(localTime.getMinute()))));
                            lb5Var3 = lb5Var4;
                            it2 = it2;
                            dz8VarM2183b = dz8VarM2183b;
                        }
                        arrayList3.add(new bq4(bs4Var2, strM5641b, arrayList));
                        it3 = it;
                        bs4VarM5841a = bs4Var;
                        bs4VarM3648a = bs4VarM3648a;
                        localDate = localDate;
                    }
                    arrayList = new ArrayList(yb1.m12566V(list2, 10));
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        eq4 eq4Var2 = (eq4) it2.next();
                        a04 a04Var4 = a04.f11k;
                        lb5 lb5Var5 = lb5Var3;
                        LocalTime localTime2 = vz4.m11174M(C0958zt.m13112r(eq4Var2.f8200c), dz8VarM2183b).f16736i.toLocalTime();
                        localTime2.getClass();
                        new us4(localTime2);
                        arrayList.add(new fq4(eq4Var2, nl8.m7659u0(2, String.valueOf(localTime2.getHour())) + ":" + nl8.m7659u0(2, String.valueOf(localTime2.getMinute()))));
                        lb5Var3 = lb5Var5;
                        it2 = it2;
                        dz8VarM2183b = dz8VarM2183b;
                    }
                    arrayList3.add(new bq4(bs4Var2, strM5641b, arrayList));
                    it3 = it;
                    bs4VarM5841a = bs4Var;
                    bs4VarM3648a = bs4VarM3648a;
                    localDate = localDate;
                }
                lb5Var = lb5Var3;
                dz8Var3 = dz8VarM2183b;
                k93Var5.m6083l0(arrayList3);
                objM6051Q = arrayList3;
            } else {
                j4 = j4;
                dz8Var3 = dz8VarM2183b;
                lb5Var = lb5Var2;
            }
            List list3 = (List) objM6051Q;
            boolean zM6070f2 = k93Var5.m6070f(list3);
            Object objM6051Q2 = k93Var5.m6051Q();
            Object obj4 = objM6051Q2;
            if (zM6070f2 || objM6051Q2 == obj2) {
                ArrayList arrayList4 = new ArrayList(yb1.m12566V(list3, 10));
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    ArrayList arrayList5 = ((bq4) it4.next()).f3123c;
                    bp4 bp4VarM13037p = zl5.m13037p();
                    for (int i9 = 0; i9 < arrayList5.size(); i9 = i3) {
                        ox5 ox5VarM2089z = cr4.m2089z((fq4) arrayList5.get(i9));
                        i3 = i9 + 1;
                        if (ox5VarM2089z != null) {
                            while (i3 < arrayList5.size() && z14.m12812k(cr4.m2089z((fq4) arrayList5.get(i3)), ox5VarM2089z)) {
                                i3++;
                            }
                        }
                        bp4VarM13037p.add(new br4(xb1.m12040T0(arrayList5.subList(i9, i3))));
                    }
                    arrayList4.add(zl5.m13034m(bp4VarM13037p));
                }
                k93Var5.m6083l0(arrayList4);
                obj4 = arrayList4;
            }
            List list4 = (List) obj4;
            Object[] objArr = {Long.valueOf(j4)};
            Object objM6051Q3 = k93Var5.m6051Q();
            if (objM6051Q3 == obj2) {
                objM6051Q3 = new dc4((byte) 27);
                k93Var5.m6083l0(objM6051Q3);
            }
            ef5 ef5Var = (ef5) cp4.m2007N(objArr, (w73) objM6051Q3, k93Var5, 48);
            boolean zM6070f3 = k93Var5.m6070f((List) ef5Var.getValue());
            Object objM6051Q4 = k93Var5.m6051Q();
            if (zM6070f3 || objM6051Q4 == obj2) {
                objM6051Q4 = xb1.m12046Y0((List) ef5Var.getValue());
                k93Var5.m6083l0(objM6051Q4);
            }
            Set set = (Set) objM6051Q4;
            boolean zM6070f4 = k93Var5.m6070f(list) | k93Var5.m6070f(list4) | k93Var5.m6070f(set);
            Object objM6051Q5 = k93Var5.m6051Q();
            if (zM6070f4 || objM6051Q5 == obj2) {
                ArrayList arrayList6 = new ArrayList(yb1.m12566V(list, 10));
                int i10 = 0;
                for (Object obj5 : list) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    arrayList6.add(new ox5(m557h(((eq4) obj5).f8198a), Integer.valueOf(i10)));
                    i10 = i11;
                }
                ze2Var = null;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(s05.m9496K(arrayList6));
                Iterator it5 = list4.iterator();
                while (it5.hasNext()) {
                    for (br4 br4Var : (List) it5.next()) {
                        if (!set.contains(br4Var.m1311a())) {
                            linkedHashMap2.put(m557h(br4Var.m1311a()), s05.m9516o(m557h(((fq4) xb1.m12067r0(br4Var.f3176a)).f9802a.f8198a), linkedHashMap2));
                        }
                    }
                }
                k93Var5.m6083l0(linkedHashMap2);
                obj = linkedHashMap2;
            } else {
                ze2Var = null;
                obj = objM6051Q5;
            }
            int i12 = i7 & 14;
            ef5 ef5VarM4851u = i15.m4851u(fr4Var, k93Var5);
            ef5 ef5VarM4851u2 = i15.m4851u((Map) obj, k93Var5);
            ef5 ef5VarM4851u3 = i15.m4851u(w73Var3, k93Var5);
            boolean zM6068e = k93Var5.m6068e(j4);
            Object objM6051Q6 = k93Var5.m6051Q();
            if (zM6068e || objM6051Q6 == obj2) {
                objM6051Q6 = new jq4();
                k93Var5.m6083l0(objM6051Q6);
            }
            jq4 jq4Var = (jq4) objM6051Q6;
            boolean zM6070f5 = k93Var5.m6070f(ef5VarM4851u) | k93Var5.m6070f(yi4VarM322a) | k93Var5.m6070f(ef5VarM4851u2) | k93Var5.m6074h(jq4Var) | k93Var5.m6070f(ef5VarM4851u3);
            Object objM6051Q7 = k93Var5.m6051Q();
            if (zM6070f5 || objM6051Q7 == obj2) {
                yi4 yi4Var4 = yi4VarM322a;
                objM6051Q7 = new C0280hh(yi4Var4, ef5VarM4851u, ef5VarM4851u2, jq4Var, ef5VarM4851u3, (nn1) null, (byte) 12);
                yi4Var3 = yi4Var4;
                k93Var5.m6083l0(objM6051Q7);
            } else {
                yi4Var3 = yi4VarM322a;
            }
            ni0.m7558l(yi4Var3, jq4Var, (m83) objM6051Q7, k93Var5);
            WeakHashMap weakHashMap = nn9.f24117w;
            float fM11163d = 46.0f + z14.m12814m(s05.m9513l(k93Var5).f24123f, k93Var5).m11163d() + 18.0f;
            boolean zM6070f6 = k93Var5.m6070f(yi4Var3);
            Object objM6051Q8 = k93Var5.m6051Q();
            if (zM6070f6 || objM6051Q8 == obj2) {
                objM6051Q8 = ae8.m271b(new C0128dc(yi4Var3, (byte) 15));
                k93Var5.m6083l0(objM6051Q8);
            }
            jg8 jg8Var = (jg8) objM6051Q8;
            boolean zM6070f7 = k93Var5.m6070f(yi4Var3);
            Object objM6051Q9 = k93Var5.m6051Q();
            if (zM6070f7 || objM6051Q9 == obj2) {
                objM6051Q9 = ae8.m271b(new C0128dc(yi4Var3, (byte) 16));
                k93Var5.m6083l0(objM6051Q9);
            }
            jg8 jg8Var2 = (jg8) objM6051Q9;
            ze2 ze2Var2 = ze2Var;
            lb5 lb5Var6 = lb5Var;
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(((Boolean) jg8Var2.getValue()).booleanValue() ? 1.0f : 0.0f, x11.m11780Q(180, 0, ze2Var2, 6), "history-title", k93Var5, 3120, 20);
            jg8 jg8VarM8873b2 = AbstractC0622qr.m8873b(((Boolean) jg8Var.getValue()).booleanValue() ? 1.0f : 0.0f, x11.m11780Q(180, 0, ze2Var2, 6), "history-blur", k93Var, 3120, 20);
            dd3 dd3VarM4473a = hd3.m4473a(k93Var);
            Object objM6051Q10 = k93Var.m6051Q();
            if (objM6051Q10 == obj2) {
                objM6051Q10 = i15.m4847q(ze2Var2);
                k93Var.m6083l0(objM6051Q10);
            }
            ef5 ef5Var2 = (ef5) objM6051Q10;
            boolean zM6070f8 = k93Var.m6070f(dd3VarM4473a);
            Object objM6051Q11 = k93Var.m6051Q();
            if (zM6070f8 || objM6051Q11 == obj2) {
                objM6051Q11 = new nb3(dd3VarM4473a, new lh4(ef5Var2, (byte) 4));
                k93Var.m6083l0(objM6051Q11);
            }
            nb3 nb3Var = (nb3) objM6051Q11;
            hc7 hc7VarM235d = ac7.m235d(k93Var);
            ef5 ef5VarM11127m = vv6.m11127m(((mn4) k93Var.m6078j(os4.f26174a)).mo1185g(), k93Var);
            if ((z2 != 0 || fr4Var.f9849d) && ((en4) ef5VarM11127m.getValue()).compareTo(en4.f8027m) >= 0) {
                k93Var.m6065c0(-1436049468);
                f98VarM6961v = lq4.m6961v(f1534c, k93Var, 0);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-1435974201);
                k93Var.m6090p(false);
                f98VarM6961v = null;
            }
            ob5 ob5VarM7960d = ob8.m7960d(ob5Var4, 1.0f);
            nk3 nk3Var = e65.f7205r;
            long j7 = f1532a;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM7960d, j7, nk3Var);
            mx0 mx0Var2 = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var2, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM11969p);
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
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            f98 f98Var = f98VarM6961v;
            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var6, 1.0f);
            Object objM6051Q12 = k93Var.m6051Q();
            if (objM6051Q12 == obj2) {
                objM6051Q12 = new a53(ef5Var2, (byte) 20);
                k93Var.m6083l0(objM6051Q12);
            }
            ob5 ob5VarM7846Q = o99.m7846Q(ob5VarM7960d2, (y73) objM6051Q12);
            boolean zM6070f9 = k93Var.m6070f(yi4Var3);
            Object objM6051Q13 = k93Var.m6051Q();
            if (zM6070f9 || objM6051Q13 == obj2) {
                objM6051Q13 = new C0128dc(yi4Var3, (byte) 17);
                k93Var.m6083l0(objM6051Q13);
            }
            ob5 ob5VarM234c = ac7.m234c(v15.m10873E(ob5VarM7846Q, dd3VarM4473a, (w73) objM6051Q13), z, hc7VarM235d, !z2, w73Var2);
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var2, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM234c);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            ob5 ob5VarM2477S = ds7.m2477S(ob8.m7960d(lb5Var6, 1.0f), "listening_history_list");
            iw5 iw5VarM7566p = ni0.m7566p(24.0f, 0.0f, 24.0f, f + 28.0f, 2);
            boolean zM6064c = k93Var.m6064c(fM11163d) | (i12 == 4 || ((i7 & 8) != 0 && k93Var.m6074h(fr4Var))) | k93Var.m6074h(f98Var) | ((i7 & 57344) == 16384) | k93Var.m6074h(list3) | k93Var.m6074h(list4) | k93Var.m6074h(set) | ((i7 & 458752) == 131072) | ((i7 & 3670016) == 1048576) | k93Var.m6070f(ef5Var) | ((i7 & 7168) == 2048);
            Object objM6051Q14 = k93Var.m6051Q();
            if (zM6064c || objM6051Q14 == obj2) {
                k93Var3 = k93Var;
                rj2 rj2Var = new rj2(fr4Var, list3, fM11163d, f98Var, w73Var4, list4, set, ef5Var, y73Var, y73Var2, w73Var3);
                k93Var3.m6083l0(rj2Var);
                objM6051Q14 = rj2Var;
            } else {
                k93Var3 = k93Var;
            }
            yi4 yi4Var5 = yi4Var3;
            zl5.m13026e(ob5VarM2477S, yi4Var5, iw5VarM7566p, null, null, null, false, null, (y73) objM6051Q14, k93Var3, 6, 504);
            uz0 uz0Var = uz0.f36301a;
            if (z) {
                k93Var3.m6065c0(-673944389);
                k93 k93Var6 = k93Var3;
                yb7.f41646a.m12597a(hc7VarM235d, true, ni0.m7533T(uz0Var.m10834b(lb5Var6, mx0Var), 0.0f, fM11163d, 0.0f, 0.0f, 13), jo7.m5801h(4280295456L), bc1.f2451e, 0.0f, k93Var6, 1600560);
                k93Var4 = k93Var6;
                k93Var4.m6090p(false);
            } else {
                k93Var4 = k93Var3;
                k93Var4.m6065c0(582761272);
                k93Var4.m6090p(false);
            }
            k93Var4.m6090p(true);
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(uz0Var.m10834b(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x093b: INVOKE (r3v19 'ob5VarM7964h' ob5) = 
                  (wrap ob5:0x0933: INVOKE 
                  (wrap ob5:0x092d: INVOKE (r0v57 'uz0Var' uz0), (r4v8 ob5), (r15v0 'mx0Var' mx0) VIRTUAL call: uz0.b(ob5, mx0):ob5 A[MD:(ob5, mx0):ob5 (m), WRAPPED] (LINE:2350))
                  (1.0f float)
                 STATIC call: ob8.f(ob5, float):ob5 A[MD:(ob5, float):ob5 (m), WRAPPED] (LINE:2356))
                  (wrap float:0x0939: ARITH (r3v16 float) + (56.0f float) A[WRAPPED] (LINE:2362))
                 STATIC call: ob8.h(ob5, float):ob5 A[DECLARE_VAR, MD:(ob5, float):ob5 (m)] (LINE:2364) in method: ar4.g(fr4, w73, w73, w73, w73, y73, y73, float, ob5, long, dz8, yi4, k93, int):void, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v8 ob5
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 2536
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.ar4.m556g(fr4, w73, w73, w73, w73, y73, y73, float, ob5, long, dz8, yi4, k93, int):void");
        }

        /* JADX INFO: renamed from: h */
        public static final String m557h(String str) {
            return wv8.m11686e("history-entry:", str);
        }
    }
