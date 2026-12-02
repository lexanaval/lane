package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gk0 {

    /* JADX INFO: renamed from: a */
    public static final we2 f11316a = new we2(new xj2((byte) 7), (byte) 1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m4119a(nk0 nk0Var, t07 t07Var, boolean z, String str, String str2, final y73 y73Var, final y73 y73Var2, y73 y73Var3, w73 w73Var, k93 k93Var, int i) {
        hj7 hj7VarM6095u;
        dk0 dk0Var;
        Object obj;
        ef5 ef5Var;
        boolean z2;
        Object bh1Var;
        final byte b;
        Object obj2;
        Object c0458mb;
        yp0 yp0Var;
        final long j;
        boolean z3;
        final byte b2;
        Object obj3;
        ls0 ls0Var;
        nk0Var.getClass();
        fj0 fj0Var = nk0Var.f23965d;
        boolean z4 = nk0Var.f23968g;
        y73Var.getClass();
        y73Var2.getClass();
        y73Var3.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-1179377005);
        int i2 = i | (k93Var.m6070f(nk0Var) ? 4 : 2) | (k93Var.m6070f(t07Var) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128) | (k93Var.m6070f(str) ? 2048 : 1024) | (k93Var.m6070f(str2) ? 16384 : 8192) | (k93Var.m6074h(y73Var) ? 131072 : 65536) | (k93Var.m6074h(y73Var2) ? 1048576 : 524288) | (k93Var.m6074h(y73Var3) ? 8388608 : 4194304) | (k93Var.m6074h(w73Var) ? 67108864 : 33554432);
        if (k93Var.m6053T(i2 & 1, (i2 & 38347923) != 38347922)) {
            oj0 oj0Var = nk0Var.f23964c;
            yp0 yp0Var2 = oj0Var != null ? oj0Var.f25517c : null;
            if (yp0Var2 == null) {
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                } else {
                    dk0Var = new dk0(nk0Var, t07Var, z, str, str2, y73Var, y73Var2, y73Var3, w73Var, i, (byte) 0);
                }
            } else if (z && t07Var != null && z14.m12812k(nk0Var.f23962a, t07Var)) {
                k93Var.m6061a0(490079229, k93Var.m6042H(k93Var.m6042H(t07Var.f33186c, Long.valueOf(t07Var.f33185b)), Long.valueOf(nk0Var.f23963b)));
                boolean zM6070f = k93Var.m6070f(fj0Var);
                Object objM6051Q = k93Var.m6051Q();
                C0769up c0769up = ti1.f33974a;
                if (zM6070f || objM6051Q == c0769up) {
                    objM6051Q = fj0Var != null ? fj0.m3544a(fj0Var, tq0.m10357a(fj0Var.f9498h)) : null;
                    k93Var.m6083l0(objM6051Q);
                }
                Object obj4 = (fj0) objM6051Q;
                boolean zM6070f2 = k93Var.m6070f(obj4) | k93Var.m6072g(z4);
                Object objM6051Q2 = k93Var.m6051Q();
                Object obj5 = objM6051Q2;
                if (zM6070f2 || objM6051Q2 == c0769up) {
                    Object objM4847q = i15.m4847q(Boolean.FALSE);
                    k93Var.m6083l0(objM4847q);
                    obj5 = objM4847q;
                }
                ef5 ef5Var2 = (ef5) obj5;
                final long j2 = nk0Var.f23963b;
                String strM4634g = ho0.m4634g(yp0Var2.f42176b.f25974b);
                boolean zM6070f3 = k93Var.m6070f(obj4) | k93Var.m6072g(z4) | k93Var.m6070f(strM4634g) | k93Var.m6070f(ef5Var2) | ((i2 & 29360128) == 8388608) | k93Var.m6068e(j2);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6070f3 || objM6051Q3 == c0769up) {
                    if (obj4 == null || z4) {
                        obj = obj4;
                        ef5Var = ef5Var2;
                        z2 = true;
                        bh1Var = null;
                    } else {
                        ef5Var = ef5Var2;
                        obj = obj4;
                        z2 = true;
                        bh1Var = new bh1(-136353811, true, new C0088cb(obj, strM4634g, y73Var3, j2, ef5Var, (byte) 1));
                    }
                    k93Var.m6083l0(bh1Var);
                } else {
                    obj = obj4;
                    bh1Var = objM6051Q3;
                    ef5Var = ef5Var2;
                    z2 = true;
                }
                n83 n83Var = (n83) bh1Var;
                int i3 = i2 & 458752;
                boolean zM6068e = (i3 == 131072 ? z2 : false) | k93Var.m6068e(j2);
                Object objM6051Q4 = k93Var.m6051Q();
                if (zM6068e || objM6051Q4 == c0769up) {
                    b = 0;
                    Object obj6 = new w73() { // from class: ek0
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b3 = b;
                            dc9 dc9Var = dc9.f5870a;
                            long j3 = j2;
                            y73 y73Var4 = y73Var;
                            switch (b3) {
                                case 0:
                                    y73Var4.mo37c(Long.valueOf(j3));
                                    break;
                                default:
                                    y73Var4.mo37c(Long.valueOf(j3));
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    k93Var.m6083l0(obj6);
                    obj2 = obj6;
                } else {
                    b = 0;
                    obj2 = objM6051Q4;
                }
                w73 w73Var2 = (w73) obj2;
                int i4 = (((i3 == 131072 ? (byte) 1 : b) | (k93Var.m6068e(j2) ? 1 : 0)) == true ? 1 : 0) | ((i2 & 234881024) == 67108864 ? (char) 1 : (char) 0);
                Object objM6051Q5 = k93Var.m6051Q();
                if (i4 != 0 || objM6051Q5 == c0769up) {
                    yp0Var = yp0Var2;
                    j = j2;
                    z3 = true;
                    c0458mb = new C0458mb(y73Var, j, w73Var, (byte) 1);
                    k93Var.m6083l0(c0458mb);
                } else {
                    yp0Var = yp0Var2;
                    c0458mb = objM6051Q5;
                    j = j2;
                    z3 = true;
                }
                w73 w73Var3 = (w73) c0458mb;
                boolean z5 = (nk0Var.f23966e || !(obj == null || z4 || ((Boolean) ef5Var.getValue()).booleanValue())) ? z3 : false;
                String str3 = nk0Var.f23967f;
                boolean zM6068e2 = ((i2 & 3670016) == 1048576) | k93Var.m6068e(j);
                Object objM6051Q6 = k93Var.m6051Q();
                if (zM6068e2 || objM6051Q6 == c0769up) {
                    b2 = 1;
                    Object obj7 = new w73() { // from class: ek0
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b3 = b2;
                            dc9 dc9Var = dc9.f5870a;
                            long j3 = j;
                            y73 y73Var4 = y73Var2;
                            switch (b3) {
                                case 0:
                                    y73Var4.mo37c(Long.valueOf(j3));
                                    break;
                                default:
                                    y73Var4.mo37c(Long.valueOf(j3));
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    k93Var.m6083l0(obj7);
                    obj3 = obj7;
                } else {
                    b2 = 1;
                    obj3 = objM6051Q6;
                }
                yb4.m12571a(yp0Var, str, str2, w73Var2, w73Var3, z5, str3, (w73) obj3, n83Var, (!((Boolean) ef5Var.getValue()).booleanValue() || obj == null || z4) ? b2 : 0, (fj0Var == null || (ls0Var = fj0Var.f9498h) == null) ? null : ls0Var.f20316m, k93Var, (i2 >> 6) & 1008);
                k93Var.m6090p(false);
            } else {
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                } else {
                    dk0Var = new dk0(nk0Var, t07Var, z, str, str2, y73Var, y73Var2, y73Var3, w73Var, i, (byte) 1);
                }
            }
            hj7VarM6095u.f12920d = dk0Var;
        }
        k93Var.m6056W();
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            dk0Var = new dk0(nk0Var, t07Var, z, str, str2, y73Var, y73Var2, y73Var3, w73Var, i, (byte) 2);
            hj7VarM6095u.f12920d = dk0Var;
        }
    }
}
