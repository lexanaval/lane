package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o87 {

    /* JADX INFO: renamed from: a */
    public static final long f24998a = jo7.m5801h(4281348144L);

    /* JADX INFO: renamed from: b */
    public static final mt7 f24999b = ot7.m8136b(6.0f);

    /* JADX INFO: renamed from: c */
    public static final o98 f25000c;

    static {
        o98 o98Var = p98.f26972a;
        ay3 ay3VarM11767B = x11.m11767B(x11.m11780Q(1400, 0, cf2.f4166c, 2), null, 0L, 6);
        long j = bc1.f2451e;
        f25000c = o98.m7829a(o98Var, ay3VarM11767B, zl5.m13005E(new bc1(bc1.m1005c(0.55f, j)), new bc1(j), new bc1(bc1.m1005c(0.55f, j))), 240.0f, 22);
    }

    /* JADX INFO: renamed from: a */
    public static final void m7826a(f98 f98Var, float f, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        ob5 ob5Var2;
        ob5 ob5VarM6216A;
        k93Var.m6067d0(1960522211);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? k93Var.m6070f(f98Var) : k93Var.m6074h(f98Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6064c(f) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7960d);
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
            qz0.m9034a(C0863x8.m11968o(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 820.0f), new oo4(zl5.m13005E(new bc1(jo7.m5801h(4280558628L)), new bc1(jo7.m5801h(4279703319L)), new bc1(jo7.m5801h(4279045389L))), null, 0L, 2139095040L, 0), null, 6), k93Var, 6);
            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
            if (f98Var != null) {
                k93Var.m6065c0(-1410279271);
                ob5VarM6216A = kf2.m6216A(lb5Var, f98Var, k93Var, 70 | ((i3 << 3) & 112), 0);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-1410278575);
                k93Var.m6090p(false);
                ob5VarM6216A = lb5Var;
            }
            ob5 ob5VarMo6714D = ob5VarM7960d2.mo6714D(ob5VarM6216A);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new h67((byte) 24);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarMo6714D, (y73) objM6051Q);
            iw5 iw5VarM7566p = ni0.m7566p(0.0f, 0.0f, 0.0f, 28.0f + f, 7);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new h67((byte) 25);
                k93Var.m6083l0(objM6051Q2);
            }
            zl5.m13026e(ob5VarM2743a, null, iw5VarM7566p, null, null, null, false, null, (y73) objM6051Q2, k93Var, 817889280, 378);
            k93Var.m6090p(true);
            ob5Var2 = lb5Var;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new q10((byte) 1, f, i, ob5Var2, f98Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m7827b(ob5 ob5Var, mt7 mt7Var, k93 k93Var, int i, int i2) {
        int i3;
        int i4;
        k93Var.m6067d0(127993891);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (k93Var.m6070f(mt7Var) ? 32 : 16);
        }
        if (k93Var.m6053T(i4 & 1, (i4 & 19) != 18)) {
            if (i5 != 0) {
                mt7Var = f24999b;
            }
            xo4.m12268c(k93Var, C0863x8.m11969p(ob5Var, f24998a, mt7Var));
        } else {
            k93Var.m6056W();
        }
        mt7 mt7Var2 = mt7Var;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new c60(ob5Var, mt7Var2, i, i2, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final f98 m7828c(boolean z, k93 k93Var) {
        ef5 ef5VarM11127m = vv6.m11127m(((mn4) k93Var.m6078j(os4.f26174a)).mo1185g(), k93Var);
        if (!z || ((en4) ef5VarM11127m.getValue()).compareTo(en4.f8027m) < 0) {
            k93Var.m6065c0(-1631014828);
            k93Var.m6090p(false);
            return null;
        }
        k93Var.m6065c0(-1631090095);
        f98 f98VarM6961v = lq4.m6961v(f25000c, k93Var, 0);
        k93Var.m6090p(false);
        return f98VarM6961v;
    }
}
