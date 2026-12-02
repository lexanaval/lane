package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kv3 {

    /* JADX INFO: renamed from: a */
    public static final mt7 f18614a = ot7.m8136b(24.0f);

    /* JADX INFO: renamed from: a */
    public static final void m6400a(jv3 jv3Var, k93 k93Var, int i) {
        k93Var.m6067d0(-1755479401);
        byte b = 2;
        int i2 = (k93Var.m6066d(jv3Var == null ? -1 : jv3Var.ordinal()) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            jg8 jg8VarM12565a = ya8.m12565a(jv3Var != null ? jv3Var.f16820j : bc1.f2451e, x11.m11780Q(400, 0, cf2.f4164a, 2), "import-heading-color", k93Var, 384, 8);
            String strM2880a = ec4.m2880a((dl8) oj8.f25617L.getValue(), new Object[0], k93Var);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new cn3((byte) 14);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(lb5.f19503i, false, (y73) objM6051Q);
            lx8 lx8Var = new lx8(0L, qu4.m8959o(26), null, null, cp4.m1996C(k93Var), 0L, null, null, 0, 0, qu4.m8959o(34), null, 16646109);
            boolean zM6070f = k93Var.m6070f(jg8VarM12565a);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                objM6051Q2 = new gt3(jg8VarM12565a, (byte) 2);
                k93Var.m6083l0(objM6051Q2);
            }
            AbstractC0021ak.m333b(strM2880a, ob5VarM2744b, lx8Var, null, 0, false, 0, 0, (lc1) objM6051Q2, null, k93Var, 0, 760);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pt3(jv3Var, i, b);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6401b(jv3 jv3Var, jg8 jg8Var, k93 k93Var, int i) {
        jv3 jv3Var2;
        k93 k93Var2;
        k93Var.m6067d0(1290538821);
        int i2 = (k93Var.m6066d(jv3Var.ordinal()) ? 4 : 2) | i | (k93Var.m6070f(jg8Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            jv3Var2 = jv3Var;
            k93Var2 = k93Var;
            e72.m2810d(jv3Var2, ((bc1) jg8Var.getValue()).f2457a, ob8.m7970n(lb5.f19503i, jv3Var == jv3.SOUNDCLOUD ? 32.0f : 28.0f), k93Var2, i2 & 14);
        } else {
            jv3Var2 = jv3Var;
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0090cd(jv3Var2, jg8Var, i, (byte) 29);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6402c(jv3 jv3Var, boolean z, boolean z2, w73 w73Var, k93 k93Var, int i) {
        long jM5801h;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(62664994);
        int i2 = i | (k93Var2.m6066d(jv3Var.ordinal()) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6072g(z2) ? 256 : 128) | (k93Var2.m6074h(w73Var) ? 2048 : 1024);
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            if (z) {
                jM5801h = jv3Var.f16820j;
            } else {
                jM5801h = z2 ? jo7.m5801h(4282729797L) : bc1.f2451e;
            }
            ot1 ot1Var = cf2.f4164a;
            k99 k99VarM11780Q = x11.m11780Q(400, 0, ot1Var, 2);
            String strName = jv3Var.name();
            dl8 dl8Var = jv3Var.f16819i;
            jg8 jg8VarM12565a = ya8.m12565a(jM5801h, k99VarM11780Q, ml1.m7224l("import-", strName, "-foreground"), k93Var, 0, 8);
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(z ? 1.0f : 0.0f, x11.m11780Q(400, 0, ot1Var, 2), ml1.m7224l("import-", jv3Var.name(), "-selection"), k93Var, 0, 20);
            jg8 jg8VarM8873b2 = AbstractC0622qr.m8873b(z2 ? 1.0f : 0.0f, x11.m11780Q(400, 0, ot1Var, 2), ml1.m7224l("import-", jv3Var.name(), "-border"), k93Var, 0, 20);
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7964h(ob8.m7962f(lb5.f19503i, 1.0f), 74.0f), f18614a);
            int i3 = i2 & 14;
            boolean zM6070f = k93Var.m6070f(jg8VarM8873b) | (i3 == 4) | k93Var.m6070f(jg8VarM8873b2);
            Object objM6051Q = k93Var.m6051Q();
            byte b = 3;
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = new kf3(jg8VarM8873b, jv3Var, jg8VarM8873b2, b);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2498q = ds7.m2498q(ld0.m6765r(ob5VarM2814h, (y73) objM6051Q), false, ec4.m2880a((dl8) ok8.f25790l0.getValue(), new Object[]{ec4.m2880a(dl8Var, new Object[0], k93Var)}, k93Var), new tr7(3), w73Var, 9);
            boolean z3 = (i2 & 112) == 32;
            Object objM6051Q2 = k93Var.m6051Q();
            if (z3 || objM6051Q2 == c0769up) {
                objM6051Q2 = new h20((byte) 10, z);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM7531R = ni0.m7531R(e38.m2744b(ob5VarM2498q, false, (y73) objM6051Q2), 18.0f, 0.0f, 2);
            cu7 cu7VarM628a = au7.m628a(r00.f29645f, fv7.f10115t, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            String strM2880a = ec4.m2880a(dl8Var, new Object[0], k93Var);
            if4 if4Var = new if4(1.0f, true);
            lx8 lx8Var = new lx8(0L, qu4.m8959o(17), null, null, cp4.m1997D(k93Var), 0L, null, null, 0, 0, qu4.m8959o(24), null, 16646109);
            boolean zM6070f2 = k93Var.m6070f(jg8VarM12565a);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == c0769up) {
                objM6051Q3 = new gt3(jg8VarM12565a, (byte) 3);
                k93Var.m6083l0(objM6051Q3);
            }
            AbstractC0021ak.m333b(strM2880a, if4Var, lx8Var, null, 0, false, 0, 0, (lc1) objM6051Q3, null, k93Var, 0, 760);
            k93Var2 = k93Var;
            m6401b(jv3Var, jg8VarM12565a, k93Var2, i3);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new gm0((Enum) jv3Var, z, z2, w73Var, i, (byte) 4);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m6403d(int i, w73 w73Var, y73 y73Var, k93 k93Var, ob5 ob5Var) {
        ob5 ob5Var2;
        Object next;
        int iOrdinal;
        boolean z;
        w73Var.getClass();
        k93Var.m6067d0(-2095055272);
        byte b = 2;
        int i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i | 48 | (k93Var.m6074h(y73Var) ? 256 : 128);
        byte b2 = 0;
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            Object[] objArr = new Object[0];
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new zh3((byte) 18);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) cp4.m2007N(objArr, (w73) objM6051Q, k93Var, 48);
            cq2 cq2Var = jv3.f16818p;
            cq2Var.getClass();
            C0002a1 c0002a1 = new C0002a1(cq2Var, b2);
            do {
                if (!c0002a1.hasNext()) {
                    next = null;
                    break;
                }
                next = c0002a1.next();
            } while (!z14.m12812k(((jv3) next).name(), (String) ef5Var.getValue()));
            jv3 jv3Var = (jv3) next;
            if (jv3Var != null) {
                iOrdinal = jv3Var.ordinal();
                z = true;
            } else {
                iOrdinal = -1;
                z = false;
            }
            int i3 = (k93Var.m6066d(iOrdinal) ? 1 : 0) | ((i2 & 896) == 256 ? (byte) 1 : (byte) 0);
            Object objM6051Q2 = k93Var.m6051Q();
            if (i3 != 0 || objM6051Q2 == c0769up) {
                objM6051Q2 = new nt3(jv3Var, y73Var, b);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5Var2 = lb5.f19503i;
            nv3.m7736c(jv3Var, 1, w73Var, z, (w73) objM6051Q2, ob5Var2, e72.m2831y(549659098, new C0821w3(jv3Var, ef5Var, (byte) 12), k93Var), k93Var, ((i2 << 6) & 896) | 1769520);
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new kp0(w73Var, ob5Var2, y73Var, i);
        }
    }
}
