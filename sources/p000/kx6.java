package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kx6 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18785i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jf5 f18786j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f18787k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f18788l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ef5 f18789m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ w73 f18790n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f18791o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ x83 f18792p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ x83 f18793q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ef5 f18794r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ w73 f18795s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ w73 f18796t;

    public /* synthetic */ kx6(jf5 jf5Var, boolean z, ef5 ef5Var, ef5 ef5Var2, w73 w73Var, int i, x83 x83Var, x83 x83Var2, ef5 ef5Var3, w73 w73Var2, w73 w73Var3, byte b) {
        this.f18785i = b;
        this.f18786j = jf5Var;
        this.f18787k = z;
        this.f18788l = ef5Var;
        this.f18789m = ef5Var2;
        this.f18790n = w73Var;
        this.f18791o = i;
        this.f18792p = x83Var;
        this.f18793q = x83Var2;
        this.f18794r = ef5Var3;
        this.f18795s = w73Var2;
        this.f18796t = w73Var3;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f18785i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((InterfaceC0883xs) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else {
                    C0863x8.m11953b(ob8.m7960d(lb5.f19503i, 1.0f), null, e72.m2831y(717467680, new kx6(this.f18786j, this.f18787k, this.f18788l, this.f18789m, this.f18790n, this.f18791o, this.f18792p, this.f18793q, this.f18794r, this.f18795s, this.f18796t, (byte) 1), k93Var), k93Var, 3078, 6);
                }
                break;
            default:
                wz0 wz0Var = (wz0) obj;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= k93Var2.m6070f(wz0Var) ? 4 : 2;
                }
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    k93Var2.m6056W();
                } else {
                    ef5 ef5Var = this.f18788l;
                    boolean zM6070f = k93Var2.m6070f(((rx6) ef5Var.getValue()).f31286b.f10194b);
                    Object objM6051Q = k93Var2.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (zM6070f || objM6051Q == c0769up) {
                        fj0 fj0VarM3544a = ((rx6) ef5Var.getValue()).f31286b.f10194b;
                        if (fj0VarM3544a != null) {
                            ls0 ls0Var = fj0VarM3544a.f9498h;
                            double d = ls0Var.f20312i;
                            if (0.01d <= d) {
                                if (d <= 16.0d) {
                                    double d2 = d * 1.3d;
                                    fj0VarM3544a = fj0.m3544a(fj0VarM3544a, ls0.m6988a(ls0Var, d2 <= 16.0d ? d2 : 16.0d, 7935));
                                }
                            }
                            objM6051Q = fj0VarM3544a;
                        } else {
                            objM6051Q = null;
                        }
                        k93Var2.m6083l0(objM6051Q);
                    }
                    fj0 fj0Var = (fj0) objM6051Q;
                    boolean zM6070f2 = k93Var2.m6070f((rx6) ef5Var.getValue()) | k93Var2.m6070f(fj0Var);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up) {
                        rx6 rx6Var = (rx6) ef5Var.getValue();
                        fx6 fx6Var = ((rx6) ef5Var.getValue()).f31286b;
                        objM6051Q2 = rx6.m9442a(rx6Var, null, new fx6(fx6Var.f10193a, fj0Var, fx6Var.f10195c, fx6Var.f10196d), null, 5);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    final rx6 rx6Var2 = (rx6) objM6051Q2;
                    final ef5 ef5Var2 = this.f18789m;
                    boolean zBooleanValue = ((Boolean) ef5Var2.getValue()).booleanValue();
                    final boolean z = this.f18787k;
                    final w73 w73Var = this.f18790n;
                    final int i = this.f18791o;
                    final x83 x83Var = this.f18792p;
                    final x83 x83Var2 = this.f18793q;
                    final ef5 ef5Var3 = this.f18794r;
                    bh1 bh1VarM2831y = e72.m2831y(-428826670, new o83() { // from class: hx6
                        @Override // p000.o83
                        /* JADX INFO: renamed from: m */
                        public final Object mo272m(Object obj4, Object obj5, Object obj6, Object obj7) {
                            int i2;
                            sq0 sq0Var = (sq0) obj4;
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            k93 k93Var3 = (k93) obj6;
                            int iIntValue3 = ((Integer) obj7).intValue();
                            if ((iIntValue3 & 6) == 0) {
                                i2 = ((iIntValue3 & 8) == 0 ? k93Var3.m6070f(sq0Var) : k93Var3.m6074h(sq0Var) ? 4 : 2) | iIntValue3;
                            } else {
                                i2 = iIntValue3;
                            }
                            if ((iIntValue3 & 48) == 0) {
                                i2 |= k93Var3.m6072g(zBooleanValue2) ? 32 : 16;
                            }
                            if (k93Var3.m6053T(i2 & 1, (i2 & 147) != 146)) {
                                yb4.m12572b(tq0.f34520a.mo1659a(sq0Var), e72.m2831y(-1868573550, new jx6(z, rx6Var2, w73Var, i, x83Var, x83Var2, zBooleanValue2, ef5Var2, ef5Var3), k93Var3), k93Var3, 48);
                            } else {
                                k93Var3.m6056W();
                            }
                            return dc9.f5870a;
                        }
                    }, k93Var2);
                    ej0 ej0Var = fj0.Companion;
                    vz4.m11191e(fj0Var, this.f18786j, z, zBooleanValue, null, bh1VarM2831y, k93Var2, 196608);
                    if (((Boolean) ef5Var3.getValue()).booleanValue() && z) {
                        k93Var2.m6065c0(-1971572879);
                        Object objM6051Q3 = k93Var2.m6051Q();
                        if (objM6051Q3 == c0769up) {
                            objM6051Q3 = new pp6(ef5Var3, (byte) 9);
                            k93Var2.m6083l0(objM6051Q3);
                        }
                        w73 w73Var2 = (w73) objM6051Q3;
                        gb2 gb2Var = new gb2((wz0Var.m11728c() * 0.92f) - 56.0f);
                        gb2 gb2Var2 = new gb2(240.0f);
                        if (gb2Var.compareTo(gb2Var2) < 0) {
                            gb2Var = gb2Var2;
                        }
                        k15.m5947d(w73Var2, gb2Var.f10801i, e72.m2831y(-1532699183, new C0858x3(w73Var, this.f18795s, this.f18796t, (byte) 1), k93Var2), k93Var2, 390);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(-1971126014);
                        k93Var2.m6090p(false);
                    }
                }
                break;
        }
        return dc9Var;
    }
}
