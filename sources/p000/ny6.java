package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ny6 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24567i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f24568j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f24569k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f24570l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f24571m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f24572n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f24573o;

    public /* synthetic */ ny6(db3 db3Var, w73 w73Var, w73 w73Var2, lz6 lz6Var, boolean z, boolean z2) {
        this.f24570l = db3Var;
        this.f24571m = w73Var;
        this.f24572n = w73Var2;
        this.f24573o = lz6Var;
        this.f24568j = z;
        this.f24569k = z2;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        ob5 ob5VarM6765r;
        k93 k93Var;
        byte b = this.f24567i;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f24573o;
        Object obj5 = this.f24572n;
        boolean z = this.f24569k;
        Object obj6 = this.f24571m;
        boolean z2 = this.f24568j;
        Object obj7 = this.f24570l;
        boolean z3 = false;
        switch (b) {
            case 0:
                db3 db3Var = (db3) obj7;
                w73 w73Var = (w73) obj6;
                w73 w73Var2 = (w73) obj5;
                lz6 lz6Var = (lz6) obj4;
                k93 k93Var2 = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((InterfaceC0883xs) obj).getClass();
                if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean z4 = lz6Var.f20606c;
                    String str = lz6Var.f20607d;
                    if (z2 && z) {
                        z3 = true;
                    }
                    mb3.m7134a(db3Var, w73Var, w73Var2, null, z4, str, z3, k93Var2, 0);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 1:
                zw8 zw8Var = (zw8) obj7;
                String str2 = (String) obj6;
                lx8 lx8Var = (lx8) obj5;
                ef5 ef5Var = (ef5) obj4;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var3 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= k93Var3.m6070f(wz0Var) ? 4 : 2;
                }
                if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    int i = (int) (zw8.m13149a(zw8Var, str2, lx8Var, 0L, null, null, 996).f32984c >> 32);
                    int iM7603h = nl1.m7603h(wz0Var.f39464b);
                    lb5 lb5Var = lb5.f19503i;
                    if (i > iM7603h) {
                        k93Var3.m6065c0(1031338037);
                        Object objM6051Q = k93Var3.m6051Q();
                        C0769up c0769up = ti1.f33974a;
                        if (objM6051Q == c0769up) {
                            objM6051Q = new nw8((byte) 24);
                            k93Var3.m6083l0(objM6051Q);
                        }
                        ob5 ob5VarM12788B = z14.m12788B(lb5Var, (y73) objM6051Q);
                        Object objM6051Q2 = k93Var3.m6051Q();
                        if (objM6051Q2 == c0769up) {
                            objM6051Q2 = new nw8((byte) 25);
                            k93Var3.m6083l0(objM6051Q2);
                        }
                        ob5VarM6765r = ld0.m6765r(ob5VarM12788B, (y73) objM6051Q2);
                        k93Var3.m6090p(false);
                    } else {
                        k93Var3.m6065c0(1031352094);
                        k93Var3.m6090p(false);
                        ob5VarM6765r = lb5Var;
                    }
                    pw8.m8565b(str2, yb4.m12582l(ob8.m7962f(lb5Var, 1.0f).mo6714D(ob5VarM6765r), (z2 && z && ((Boolean) ef5Var.getValue()).booleanValue()) ? Integer.MAX_VALUE : 0, new pv0(28.0f, (byte) 0)), 0L, 0L, null, null, null, 0L, null, null, 0L, 1, false, 1, 0, null, lx8Var, k93Var3, 0, 28032, 102396);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            default:
                nd3 nd3Var = (nd3) obj7;
                String str3 = (String) obj6;
                C0143ds c0143ds = (C0143ds) obj5;
                Long l = (Long) obj4;
                wz0 wz0Var2 = (wz0) obj;
                k93 k93Var4 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                wz0Var2.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= k93Var4.m6070f(wz0Var2) ? 4 : 2;
                }
                if (k93Var4.m6053T(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    int iOrdinal = nd3Var.ordinal();
                    if (iOrdinal == 0) {
                        k93Var4.m6065c0(1561187187);
                        ko9.m6367c(z2 && str3 == null, z, k93Var4, 0);
                        k93Var4.m6090p(false);
                    } else if (iOrdinal == 1) {
                        k93Var4.m6065c0(1561191728);
                        ko9.m6366b(wz0Var2.m11728c(), ((gb2) C0860x5.m11839H(new gb2(wz0Var2.m11729d() * 0.66f), C0860x5.m11839H(new gb2(wz0Var2.m11728c() * 0.44f), new gb2(242.0f)))).f10801i, ko9.m6371g(c0143ds, z, 20, k93Var4, 0), ko9.m6371g(c0143ds, z, 90, k93Var4, 4), ko9.m6371g(c0143ds, z, 160, k93Var4, 4), k93Var4, 0);
                        k93Var4.m6090p(false);
                    } else {
                        if (iOrdinal != 2) {
                            throw tc5.m10163f(1561185940, k93Var4, false);
                        }
                        k93Var4.m6065c0(1561207118);
                        if (l != null) {
                            k93Var4.m6065c0(1561207986);
                            ko9.m6368d(l.longValue(), ko9.m6371g(c0143ds, z, 45, k93Var4, 0), ko9.m6371g(c0143ds, z, 125, k93Var4, 4), ko9.m6371g(c0143ds, z, 195, k93Var4, 4), k93Var4, 0);
                            k93Var = k93Var4;
                            k93Var.m6090p(false);
                        } else {
                            k93Var = k93Var4;
                            k93Var.m6065c0(1153160960);
                            k93Var.m6090p(false);
                        }
                        k93Var.m6090p(false);
                    }
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
        }
    }

    public /* synthetic */ ny6(nd3 nd3Var, boolean z, String str, boolean z2, C0143ds c0143ds, Long l) {
        this.f24570l = nd3Var;
        this.f24568j = z;
        this.f24571m = str;
        this.f24569k = z2;
        this.f24572n = c0143ds;
        this.f24573o = l;
    }

    public /* synthetic */ ny6(zw8 zw8Var, String str, lx8 lx8Var, boolean z, boolean z2, ef5 ef5Var) {
        this.f24570l = zw8Var;
        this.f24571m = str;
        this.f24572n = lx8Var;
        this.f24568j = z;
        this.f24569k = z2;
        this.f24573o = ef5Var;
    }
}
