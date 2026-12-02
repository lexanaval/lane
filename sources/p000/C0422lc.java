package p000;

/* JADX INFO: renamed from: lc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0422lc implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19513i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f19514j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f19515k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f19516l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f19517m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f19518n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f19519o;

    public /* synthetic */ C0422lc(sq6 sq6Var, m83 m83Var, ef5 ef5Var, ef5 ef5Var2, w73 w73Var, ef5 ef5Var3) {
        this.f19513i = (byte) 8;
        this.f19516l = sq6Var;
        this.f19518n = m83Var;
        this.f19515k = ef5Var;
        this.f19517m = ef5Var2;
        this.f19519o = w73Var;
        this.f19514j = ef5Var3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f19513i;
        dc4 dc4Var = te4.f33812a0;
        lb5 lb5Var = lb5.f19503i;
        C0769up c0769up = ti1.f33974a;
        dc9 dc9Var = dc9.f5870a;
        final byte b2 = 1;
        Object obj3 = this.f19514j;
        Object obj4 = this.f19519o;
        Object obj5 = this.f19518n;
        Object obj6 = this.f19517m;
        Object obj7 = this.f19516l;
        Object obj8 = this.f19515k;
        switch (b) {
            case 0:
                final ef5 ef5Var = (ef5) obj8;
                C0943ze c0943ze = (C0943ze) obj7;
                j39 j39Var = (j39) obj6;
                m83 m83Var = (m83) obj5;
                final String str = (String) obj4;
                final y73 y73Var = (y73) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, lb5Var);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    boolean zM6070f = k93Var.m6070f(ef5Var) | k93Var.m6074h(c0943ze) | k93Var.m6074h(j39Var) | k93Var.m6070f(m83Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new C0533oc((Object) c0943ze, (Object) ef5Var, (Object) j39Var, (Object) m83Var, (byte) 0);
                        k93Var.m6083l0(objM6051Q);
                    }
                    o99.m7873s((w73) objM6051Q, null, false, null, null, null, ni0.f23852m, k93Var, 805306368, 510);
                    if (str != null) {
                        k93Var.m6065c0(883326804);
                        boolean zM6070f2 = k93Var.m6070f(ef5Var) | k93Var.m6070f(y73Var) | k93Var.m6070f(str);
                        Object objM6051Q2 = k93Var.m6051Q();
                        if (zM6070f2 || objM6051Q2 == c0769up) {
                            final byte b3 = 0;
                            objM6051Q2 = new w73() { // from class: pc
                                @Override // p000.w73
                                /* JADX INFO: renamed from: b */
                                public final Object mo240b() {
                                    byte b4 = b3;
                                    dc9 dc9Var2 = dc9.f5870a;
                                    ef5 ef5Var2 = ef5Var;
                                    String str2 = str;
                                    y73 y73Var2 = y73Var;
                                    switch (b4) {
                                        case 0:
                                            ef5Var2.setValue(null);
                                            y73Var2.mo37c(str2);
                                            break;
                                        default:
                                            ef5Var2.setValue(null);
                                            y73Var2.mo37c(str2);
                                            break;
                                    }
                                    return dc9Var2;
                                }
                            };
                            k93Var.m6083l0(objM6051Q2);
                        }
                        o99.m7873s((w73) objM6051Q2, null, false, null, null, null, ni0.f23853n, k93Var, 805306368, 510);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(883586274);
                        k93Var.m6090p(false);
                    }
                    k93Var.m6090p(true);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                jm0.m5744b((ul0) obj8, (hn0) obj7, (fu0) obj6, (y73) obj3, (y73) obj5, (w73) obj4, (k93) obj, i15.m4828F(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                au3.m625d((bu3) obj8, (w73) obj7, (w73) obj6, (w73) obj5, (w73) obj4, (ob5) obj3, (k93) obj, i15.m4828F(9));
                break;
            case 3:
                ((Integer) obj2).getClass();
                j15.m5446b((rw3) obj8, (y73) obj3, (y73) obj7, (y73) obj6, (ob5) obj4, (m83) obj5, (k93) obj, i15.m4828F(1));
                break;
            case 4:
                C0715t8 c0715t8 = (C0715t8) obj6;
                String str2 = (String) obj;
                str2.getClass();
                ((String) obj2).getClass();
                fy4.m3722H(c0715t8, (zo1) obj5, (ef5) obj4, (ae6) obj3, new nw4(str2, (xi5) obj7, c0715t8, (ef5) obj8, (byte) 4));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                cp4.m2022e((String) obj4, (w73) obj8, (y73) obj3, (w73) obj7, (w73) obj6, (ai6) obj5, (k93) obj, i15.m4828F(1));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                qu4.m8946b((bl6) obj8, (c98) obj7, (bz0) obj6, (w73) obj5, (w73) obj4, (w73) obj3, (k93) obj, i15.m4828F(1));
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                yy4.m12752e((xm6) obj8, (lh6) obj7, (y73) obj3, (y73) obj6, (w73) obj5, (ob5) obj4, (k93) obj, i15.m4828F(9));
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                sq6 sq6Var = (sq6) obj7;
                m83 m83Var2 = (m83) obj5;
                ef5 ef5Var2 = (ef5) obj8;
                ef5 ef5Var3 = (ef5) obj6;
                w73 w73Var = (w73) obj4;
                ef5 ef5Var4 = (ef5) obj3;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    boolean z = !((rq6) ef5Var4.getValue()).f31012e;
                    boolean zM6074h = k93Var2.m6074h(sq6Var) | k93Var2.m6074h(m83Var2) | k93Var2.m6070f(ef5Var2) | k93Var2.m6070f(ef5Var3) | k93Var2.m6070f(w73Var);
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (zM6074h || objM6051Q3 == c0769up) {
                        C0656rn c0656rn = new C0656rn((Object) sq6Var, (Object) m83Var2, w73Var, (Object) ef5Var2, ef5Var3, (byte) 9);
                        k93Var2.m6083l0(c0656rn);
                        objM6051Q3 = c0656rn;
                    }
                    o99.m7873s((w73) objM6051Q3, null, z, null, null, null, e72.m2831y(368578745, new f40(ef5Var4, (byte) 1), k93Var2), k93Var2, 805306368, 506);
                }
                break;
            case 9:
                final ef5 ef5Var5 = (ef5) obj8;
                fs6 fs6Var = (fs6) obj7;
                j39 j39Var2 = (j39) obj6;
                m83 m83Var3 = (m83) obj5;
                final String str3 = (String) obj4;
                final y73 y73Var2 = (y73) obj3;
                k93 k93Var3 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    k93Var3.m6056W();
                } else {
                    xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
                    int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l2 = k93Var3.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, lb5Var);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var3, xc1VarM11457a2);
                    tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l2);
                    tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode2));
                    tt4.m10369D(k93Var3);
                    tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P2);
                    boolean zM6070f3 = k93Var3.m6070f(ef5Var5) | k93Var3.m6074h(fs6Var) | k93Var3.m6074h(j39Var2) | k93Var3.m6070f(m83Var3);
                    Object objM6051Q4 = k93Var3.m6051Q();
                    if (zM6070f3 || objM6051Q4 == c0769up) {
                        objM6051Q4 = new C0533oc((Object) fs6Var, (Object) ef5Var5, (Object) j39Var2, (Object) m83Var3, (byte) 21);
                        k93Var3.m6083l0(objM6051Q4);
                    }
                    o99.m7873s((w73) objM6051Q4, null, false, null, null, null, kg3.f17839p, k93Var3, 805306368, 510);
                    if (str3 != null) {
                        k93Var3.m6065c0(-43830492);
                        boolean zM6070f4 = k93Var3.m6070f(ef5Var5) | k93Var3.m6070f(y73Var2) | k93Var3.m6070f(str3);
                        Object objM6051Q5 = k93Var3.m6051Q();
                        if (zM6070f4 || objM6051Q5 == c0769up) {
                            objM6051Q5 = new w73() { // from class: pc
                                @Override // p000.w73
                                /* JADX INFO: renamed from: b */
                                public final Object mo240b() {
                                    byte b4 = b2;
                                    dc9 dc9Var2 = dc9.f5870a;
                                    ef5 ef5Var6 = ef5Var5;
                                    String str4 = str3;
                                    y73 y73Var3 = y73Var2;
                                    switch (b4) {
                                        case 0:
                                            ef5Var6.setValue(null);
                                            y73Var3.mo37c(str4);
                                            break;
                                        default:
                                            ef5Var6.setValue(null);
                                            y73Var3.mo37c(str4);
                                            break;
                                    }
                                    return dc9Var2;
                                }
                            };
                            k93Var3.m6083l0(objM6051Q5);
                        }
                        o99.m7873s((w73) objM6051Q5, null, false, null, null, null, kg3.f17840q, k93Var3, 805306368, 510);
                        k93Var3.m6090p(false);
                    } else {
                        k93Var3.m6065c0(-43571022);
                        k93Var3.m6090p(false);
                    }
                    k93Var3.m6090p(true);
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                vz6.m11218f((wz6) obj8, (y73) obj3, (w73) obj7, (w73) obj6, (w73) obj5, (ob5) obj4, (k93) obj, i15.m4828F(1));
                break;
            default:
                ef5 ef5Var6 = (ef5) obj8;
                y79 y79Var = (y79) obj7;
                y79 y79Var2 = (y79) obj6;
                jg8 jg8Var = (jg8) obj5;
                bh1 bh1Var = (bh1) obj4;
                n09 n09Var = (n09) obj3;
                k93 k93Var4 = (k93) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    k93Var4.m6056W();
                } else {
                    Object objM6051Q6 = k93Var4.m6051Q();
                    if (objM6051Q6 == c0769up) {
                        objM6051Q6 = new v26(ef5Var6, (byte) 29);
                        k93Var4.m6083l0(objM6051Q6);
                    }
                    ob5 ob5VarM2470L = ds7.m2470L(lb5Var, (y73) objM6051Q6);
                    mx0 mx0Var = fv7.f10105j;
                    s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                    int iHashCode3 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l3 = k93Var4.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var4, ob5VarM2470L);
                    ni1.f23866d.getClass();
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var4, s15VarM9036c);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l3);
                    Integer numValueOf = Integer.valueOf(iHashCode3);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var4, numValueOf);
                    tt4.m10369D(k93Var4);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P3);
                    k93Var4.m6061a0(-1350495383, Integer.valueOf(((Number) jg8Var.getValue()).intValue()));
                    boolean zM6070f5 = k93Var4.m6070f(y79Var) | k93Var4.m6070f(y79Var2);
                    Object objM6051Q7 = k93Var4.m6051Q();
                    if (zM6070f5 || objM6051Q7 == c0769up) {
                        objM6051Q7 = new sw6(y79Var, y79Var2, (byte) 1);
                        k93Var4.m6083l0(objM6051Q7);
                    }
                    ob5 ob5VarM12788B = z14.m12788B(lb5Var, (y73) objM6051Q7);
                    s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                    int iHashCode4 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l4 = k93Var4.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var4, ob5VarM12788B);
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var4, s15VarM9036c2);
                    tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var4, qh1Var3, k93Var4);
                    tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P4);
                    bh1Var.mo25g(n09Var, k93Var4, 6);
                    k93Var4.m6090p(true);
                    k93Var4.m6090p(false);
                    k93Var4.m6090p(true);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0422lc(rw3 rw3Var, y73 y73Var, y73 y73Var2, y73 y73Var3, ob5 ob5Var, m83 m83Var, int i) {
        this.f19513i = (byte) 3;
        this.f19515k = rw3Var;
        this.f19514j = y73Var;
        this.f19516l = y73Var2;
        this.f19517m = y73Var3;
        this.f19519o = ob5Var;
        this.f19518n = m83Var;
    }

    public /* synthetic */ C0422lc(ef5 ef5Var, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.f19513i = b;
        this.f19515k = ef5Var;
        this.f19516l = obj;
        this.f19517m = obj2;
        this.f19518n = obj3;
        this.f19519o = obj4;
        this.f19514j = obj5;
    }

    public /* synthetic */ C0422lc(xi5 xi5Var, C0715t8 c0715t8, ef5 ef5Var, zo1 zo1Var, ef5 ef5Var2, ae6 ae6Var) {
        this.f19513i = (byte) 4;
        this.f19516l = xi5Var;
        this.f19517m = c0715t8;
        this.f19515k = ef5Var;
        this.f19518n = zo1Var;
        this.f19519o = ef5Var2;
        this.f19514j = ae6Var;
    }

    public /* synthetic */ C0422lc(xm6 xm6Var, lh6 lh6Var, y73 y73Var, y73 y73Var2, w73 w73Var, ob5 ob5Var, int i) {
        this.f19513i = (byte) 7;
        this.f19515k = xm6Var;
        this.f19516l = lh6Var;
        this.f19514j = y73Var;
        this.f19517m = y73Var2;
        this.f19518n = w73Var;
        this.f19519o = ob5Var;
    }

    public /* synthetic */ C0422lc(ul0 ul0Var, hn0 hn0Var, fu0 fu0Var, y73 y73Var, y73 y73Var2, w73 w73Var, int i) {
        this.f19513i = (byte) 1;
        this.f19515k = ul0Var;
        this.f19516l = hn0Var;
        this.f19517m = fu0Var;
        this.f19514j = y73Var;
        this.f19518n = y73Var2;
        this.f19519o = w73Var;
    }

    public /* synthetic */ C0422lc(wz6 wz6Var, y73 y73Var, w73 w73Var, w73 w73Var2, w73 w73Var3, ob5 ob5Var, int i) {
        this.f19513i = (byte) 10;
        this.f19515k = wz6Var;
        this.f19514j = y73Var;
        this.f19516l = w73Var;
        this.f19517m = w73Var2;
        this.f19518n = w73Var3;
        this.f19519o = ob5Var;
    }

    public /* synthetic */ C0422lc(Object obj, Object obj2, Object obj3, w73 w73Var, w73 w73Var2, Object obj4, int i, byte b) {
        this.f19513i = b;
        this.f19515k = obj;
        this.f19516l = obj2;
        this.f19517m = obj3;
        this.f19518n = w73Var;
        this.f19519o = w73Var2;
        this.f19514j = obj4;
    }

    public /* synthetic */ C0422lc(String str, w73 w73Var, y73 y73Var, w73 w73Var2, w73 w73Var3, ai6 ai6Var, int i) {
        this.f19513i = (byte) 5;
        this.f19519o = str;
        this.f19515k = w73Var;
        this.f19514j = y73Var;
        this.f19516l = w73Var2;
        this.f19517m = w73Var3;
        this.f19518n = ai6Var;
    }
}
