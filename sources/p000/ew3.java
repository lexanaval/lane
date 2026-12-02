package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ew3 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8489i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f8490j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f8491k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f8492l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f8493m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f8494n;

    public /* synthetic */ ew3(xi5 xi5Var, aw3 aw3Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3) {
        this.f8489i = (byte) 1;
        this.f8493m = xi5Var;
        this.f8494n = aw3Var;
        this.f8490j = ef5Var;
        this.f8491k = ef5Var2;
        this.f8492l = ef5Var3;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0220  */
    /* JADX WARN: Code duplicated, block: B:80:0x0233  */
    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        final C0715t8 c0715t8;
        Object obj5;
        boolean zM6070f;
        Object obj6;
        byte b = this.f8489i;
        C0769up c0769up = ti1.f33974a;
        dc9 dc9Var = dc9.f5870a;
        final byte b2 = 1;
        b2 = 1;
        Object obj7 = this.f8494n;
        Object obj8 = this.f8493m;
        Object obj9 = this.f8492l;
        Object obj10 = this.f8491k;
        Object obj11 = this.f8490j;
        switch (b) {
            case 0:
                final ef5 ef5Var = (ef5) obj11;
                final ef5 ef5Var2 = (ef5) obj10;
                final ef5 ef5Var3 = (ef5) obj9;
                final ef5 ef5Var4 = (ef5) obj8;
                ef5 ef5Var5 = (ef5) obj7;
                final mw3 mw3Var = (mw3) obj2;
                k93 k93Var = (k93) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((C0143ds) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= (iIntValue & 64) == 0 ? k93Var.m6070f(mw3Var) : k93Var.m6074h(mw3Var) ? 32 : 16;
                }
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 145) != 144)) {
                    k93Var.m6056W();
                } else if (mw3Var == null) {
                    k93Var.m6065c0(-843694093);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-844157295);
                    boolean zM12812k = z14.m12812k(mw3Var.f22859a, (String) ef5Var.getValue());
                    int i = iIntValue & 112;
                    boolean zM6070f2 = (i == 32 || ((iIntValue & 64) != 0 && k93Var.m6074h(mw3Var))) | k93Var.m6070f(ef5Var) | k93Var.m6070f(ef5Var2);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f2 || objM6051Q == c0769up) {
                        final byte b3 = 0;
                        objM6051Q = new w73() { // from class: fw3
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                byte b4 = b3;
                                dc9 dc9Var2 = dc9.f5870a;
                                ef5 ef5Var6 = ef5Var2;
                                ef5 ef5Var7 = ef5Var;
                                mw3 mw3Var2 = mw3Var;
                                switch (b4) {
                                    case 0:
                                        String str = mw3Var2.f22859a;
                                        if (z14.m12812k(str, (String) ef5Var7.getValue())) {
                                            ((y73) ef5Var6.getValue()).mo37c(str);
                                        }
                                        break;
                                    case 1:
                                        String str2 = mw3Var2.f22859a;
                                        if (z14.m12812k(str2, (String) ef5Var7.getValue())) {
                                            ((y73) ef5Var6.getValue()).mo37c(str2);
                                        }
                                        break;
                                    default:
                                        String str3 = mw3Var2.f22859a;
                                        if (z14.m12812k(str3, (String) ef5Var7.getValue())) {
                                            ((y73) ef5Var6.getValue()).mo37c(str3);
                                        }
                                        break;
                                }
                                return dc9Var2;
                            }
                        };
                        k93Var.m6083l0(objM6051Q);
                    }
                    w73 w73Var = (w73) objM6051Q;
                    boolean zM6070f3 = (i == 32 || ((iIntValue & 64) != 0 && k93Var.m6074h(mw3Var))) | k93Var.m6070f(ef5Var) | k93Var.m6070f(ef5Var3);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6070f3 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new w73() { // from class: fw3
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                byte b4 = b2;
                                dc9 dc9Var2 = dc9.f5870a;
                                ef5 ef5Var6 = ef5Var3;
                                ef5 ef5Var7 = ef5Var;
                                mw3 mw3Var2 = mw3Var;
                                switch (b4) {
                                    case 0:
                                        String str = mw3Var2.f22859a;
                                        if (z14.m12812k(str, (String) ef5Var7.getValue())) {
                                            ((y73) ef5Var6.getValue()).mo37c(str);
                                        }
                                        break;
                                    case 1:
                                        String str2 = mw3Var2.f22859a;
                                        if (z14.m12812k(str2, (String) ef5Var7.getValue())) {
                                            ((y73) ef5Var6.getValue()).mo37c(str2);
                                        }
                                        break;
                                    default:
                                        String str3 = mw3Var2.f22859a;
                                        if (z14.m12812k(str3, (String) ef5Var7.getValue())) {
                                            ((y73) ef5Var6.getValue()).mo37c(str3);
                                        }
                                        break;
                                }
                                return dc9Var2;
                            }
                        };
                        k93Var.m6083l0(objM6051Q2);
                    }
                    w73 w73Var2 = (w73) objM6051Q2;
                    boolean zM6070f4 = (i == 32 || ((iIntValue & 64) != 0 && k93Var.m6074h(mw3Var))) | k93Var.m6070f(ef5Var) | k93Var.m6070f(ef5Var4);
                    Object objM6051Q3 = k93Var.m6051Q();
                    if (zM6070f4 || objM6051Q3 == c0769up) {
                        final byte b4 = 2;
                        objM6051Q3 = new w73() { // from class: fw3
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                byte b5 = b4;
                                dc9 dc9Var2 = dc9.f5870a;
                                ef5 ef5Var6 = ef5Var4;
                                ef5 ef5Var7 = ef5Var;
                                mw3 mw3Var2 = mw3Var;
                                switch (b5) {
                                    case 0:
                                        String str = mw3Var2.f22859a;
                                        if (z14.m12812k(str, (String) ef5Var7.getValue())) {
                                            ((y73) ef5Var6.getValue()).mo37c(str);
                                        }
                                        break;
                                    case 1:
                                        String str2 = mw3Var2.f22859a;
                                        if (z14.m12812k(str2, (String) ef5Var7.getValue())) {
                                            ((y73) ef5Var6.getValue()).mo37c(str2);
                                        }
                                        break;
                                    default:
                                        String str3 = mw3Var2.f22859a;
                                        if (z14.m12812k(str3, (String) ef5Var7.getValue())) {
                                            ((y73) ef5Var6.getValue()).mo37c(str3);
                                        }
                                        break;
                                }
                                return dc9Var2;
                            }
                        };
                        k93Var.m6083l0(objM6051Q3);
                    }
                    w73 w73Var3 = (w73) objM6051Q3;
                    boolean zM6070f5 = k93Var.m6070f(ef5Var5);
                    if (i != 32 && ((iIntValue & 64) == 0 || !k93Var.m6074h(mw3Var))) {
                        b2 = 0;
                    }
                    int i2 = (zM6070f5 ? 1 : 0) | b2;
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (i2 != 0 || objM6051Q4 == c0769up) {
                        objM6051Q4 = new sa3(mw3Var, ef5Var5, (byte) 11);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    j15.m5445a(mw3Var, zM12812k, w73Var, w73Var2, w73Var3, (y73) objM6051Q4, k93Var, (iIntValue >> 3) & 14);
                    k93Var.m6090p(false);
                }
                break;
            case 1:
                xi5 xi5Var = (xi5) obj8;
                aw3 aw3Var = (aw3) obj7;
                ef5 ef5Var6 = (ef5) obj11;
                ef5 ef5Var7 = (ef5) obj10;
                ef5 ef5Var8 = (ef5) obj9;
                bi5 bi5Var = (bi5) obj2;
                k93 k93Var2 = (k93) obj3;
                ((Integer) obj4).getClass();
                ((C0143ds) obj).getClass();
                bi5Var.getClass();
                jv3 jv3VarValueOf = jv3.valueOf(((dt3) i15.m4827E(bi5Var, fk7.m3566a(dt3.class))).f6674a);
                Object[] objArr = new Object[0];
                Object objM6051Q5 = k93Var2.m6051Q();
                Object obj12 = objM6051Q5;
                if (objM6051Q5 == c0769up) {
                    xr4 xr4Var = new xr4((byte) 13);
                    k93Var2.m6083l0(xr4Var);
                    obj12 = xr4Var;
                }
                ef5 ef5Var9 = (ef5) cp4.m2007N(objArr, (w73) obj12, k93Var2, 48);
                boolean zM6074h = k93Var2.m6074h(xi5Var);
                Object objM6051Q6 = k93Var2.m6051Q();
                Object obj13 = objM6051Q6;
                if (zM6074h || objM6051Q6 == c0769up) {
                    jw4 jw4Var = new jw4(xi5Var, (byte) 12);
                    k93Var2.m6083l0(jw4Var);
                    obj13 = jw4Var;
                }
                w73 w73Var4 = (w73) obj13;
                boolean zM6074h2 = k93Var2.m6074h(aw3Var) | k93Var2.m6066d(jv3VarValueOf.ordinal()) | k93Var2.m6070f(ef5Var6) | k93Var2.m6074h(xi5Var) | k93Var2.m6070f(ef5Var9);
                Object objM6051Q7 = k93Var2.m6051Q();
                if (zM6074h2 || objM6051Q7 == c0769up) {
                    objM6051Q7 = new sr0(aw3Var, jv3VarValueOf, xi5Var, ef5Var6, ef5Var9, ef5Var7, (byte) 6);
                    k93Var2.m6083l0(objM6051Q7);
                }
                ht3.m4708c(jv3VarValueOf, w73Var4, null, (y73) objM6051Q7, k93Var2, 0);
                if (!((Boolean) ef5Var9.getValue()).booleanValue()) {
                    k93Var2.m6065c0(320601261);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(320091931);
                    w97 w97Var = ((cz4) ef5Var8.getValue()).f5290a;
                    s97 s97Var = w97Var instanceof s97 ? (s97) w97Var : null;
                    String str = s97Var != null ? s97Var.f31817a : null;
                    boolean zM6070f6 = k93Var2.m6070f(ef5Var9);
                    Object objM6051Q8 = k93Var2.m6051Q();
                    Object obj14 = objM6051Q8;
                    if (zM6070f6 || objM6051Q8 == c0769up) {
                        lh4 lh4Var = new lh4(ef5Var9, (byte) 9);
                        k93Var2.m6083l0(lh4Var);
                        obj14 = lh4Var;
                    }
                    w73 w73Var5 = (w73) obj14;
                    boolean zM6074h3 = k93Var2.m6074h(xi5Var) | k93Var2.m6066d(jv3VarValueOf.ordinal());
                    Object objM6051Q9 = k93Var2.m6051Q();
                    Object obj15 = objM6051Q9;
                    if (zM6074h3 || objM6051Q9 == c0769up) {
                        nt3 nt3Var = new nt3(xi5Var, jv3VarValueOf, (byte) 22);
                        k93Var2.m6083l0(nt3Var);
                        obj15 = nt3Var;
                    }
                    hz0.m4761S(jv3VarValueOf, str, w73Var5, (w73) obj15, k93Var2, 0);
                    k93Var2.m6090p(false);
                }
                break;
            case 2:
                final xi5 xi5Var2 = (xi5) obj10;
                uz4 uz4Var = (uz4) obj9;
                C0715t8 c0715t9 = (C0715t8) obj8;
                m83 m83Var = (m83) obj7;
                final ef5 ef5Var10 = (ef5) obj11;
                bi5 bi5Var2 = (bi5) obj2;
                k93 k93Var3 = (k93) obj3;
                ((Integer) obj4).getClass();
                ((C0143ds) obj).getClass();
                bi5Var2.getClass();
                final z20 z20Var = (z20) i15.m4827E(bi5Var2, fk7.m3566a(z20.class));
                boolean zM6070f7 = k93Var3.m6070f(bi5Var2);
                Object objM6051Q10 = k93Var3.m6051Q();
                Object obj16 = objM6051Q10;
                if (zM6070f7 || objM6051Q10 == c0769up) {
                    bi5 bi5VarM12193a = xi5Var2.m12193a(fk7.m3566a(f50.class));
                    k93Var3.m6083l0(bi5VarM12193a);
                    obj16 = bi5VarM12193a;
                }
                bi5 bi5Var3 = (bi5) obj16;
                f50 f50Var = (f50) i15.m4827E(bi5Var3, fk7.m3566a(f50.class));
                rh7 rh7VarM3782v0 = fy4.m3782v0(EnumC0527o6.f24867k, z20Var.f42729a, f50Var.f8831b, f50Var.f8832c);
                y60 y60Var = (y60) x11.m11772I(fk7.m3566a(y60.class), bi5Var3.mo1183e(), null, kf2.m6234n(bi5Var3), c84.m1626a(k93Var3), null);
                String str2 = z20Var.f42729a;
                String str3 = z20Var.f42730b;
                boolean zM6074h4 = k93Var3.m6074h(xi5Var2);
                Object objM6051Q11 = k93Var3.m6051Q();
                Object obj17 = objM6051Q11;
                if (zM6074h4 || objM6051Q11 == c0769up) {
                    jw4 jw4Var2 = new jw4(xi5Var2, (byte) 15);
                    k93Var3.m6083l0(jw4Var2);
                    obj17 = jw4Var2;
                }
                w73 w73Var6 = (w73) obj17;
                boolean zM6074h5 = k93Var3.m6074h(uz4Var) | k93Var3.m6074h(z20Var) | k93Var3.m6074h(rh7VarM3782v0);
                Object objM6051Q12 = k93Var3.m6051Q();
                Object obj18 = objM6051Q12;
                if (zM6074h5 || objM6051Q12 == c0769up) {
                    C0618qn c0618qn = new C0618qn(uz4Var, z20Var, rh7VarM3782v0, (byte) 22);
                    k93Var3.m6083l0(c0618qn);
                    obj18 = c0618qn;
                }
                m83 m83Var2 = (m83) obj18;
                boolean zM6074h6 = k93Var3.m6074h(c0715t9) | k93Var3.m6074h(xi5Var2) | k93Var3.m6074h(z20Var);
                Object objM6051Q13 = k93Var3.m6051Q();
                if (zM6074h6 || objM6051Q13 == c0769up) {
                    final byte b5 = 0;
                    c0715t8 = c0715t9;
                    y73 y73Var = new y73() { // from class: tw4
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj19) {
                            byte b6 = b5;
                            dc9 dc9Var2 = dc9.f5870a;
                            ef5 ef5Var11 = ef5Var10;
                            C0715t8 c0715t10 = c0715t8;
                            xi5 xi5Var3 = xi5Var2;
                            z20 z20Var2 = z20Var;
                            String str4 = (String) obj19;
                            switch (b6) {
                                case 0:
                                    str4.getClass();
                                    fy4.m3719E(xi5Var3, c0715t10, ef5Var11, str4, new C0563p5(EnumC0309i9.f14083o, z20Var2.f42729a));
                                    break;
                                default:
                                    str4.getClass();
                                    String str5 = z20Var2.f42729a;
                                    if (!str4.equals(str5)) {
                                        fy4.m3720F(xi5Var3, c0715t10, ef5Var11, str4, new C0563p5(EnumC0309i9.f14083o, str5));
                                    } else {
                                        xi5Var3.m12195d();
                                    }
                                    break;
                            }
                            return dc9Var2;
                        }
                    };
                    k93Var3.m6083l0(y73Var);
                    obj5 = y73Var;
                } else {
                    c0715t8 = c0715t9;
                    obj5 = objM6051Q13;
                }
                y73 y73Var2 = (y73) obj5;
                boolean zM6074h7 = k93Var3.m6074h(z20Var) | k93Var3.m6074h(xi5Var2) | k93Var3.m6074h(c0715t8);
                Object objM6051Q14 = k93Var3.m6051Q();
                Object obj19 = objM6051Q14;
                if (zM6074h7 || objM6051Q14 == c0769up) {
                    final byte b6 = 1;
                    y73 y73Var3 = new y73() { // from class: tw4
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj110) {
                            byte b7 = b6;
                            dc9 dc9Var2 = dc9.f5870a;
                            ef5 ef5Var11 = ef5Var10;
                            C0715t8 c0715t10 = c0715t8;
                            xi5 xi5Var3 = xi5Var2;
                            z20 z20Var2 = z20Var;
                            String str4 = (String) obj110;
                            switch (b7) {
                                case 0:
                                    str4.getClass();
                                    fy4.m3719E(xi5Var3, c0715t10, ef5Var11, str4, new C0563p5(EnumC0309i9.f14083o, z20Var2.f42729a));
                                    break;
                                default:
                                    str4.getClass();
                                    String str5 = z20Var2.f42729a;
                                    if (!str4.equals(str5)) {
                                        fy4.m3720F(xi5Var3, c0715t10, ef5Var11, str4, new C0563p5(EnumC0309i9.f14083o, str5));
                                    } else {
                                        xi5Var3.m12195d();
                                    }
                                    break;
                            }
                            return dc9Var2;
                        }
                    };
                    k93Var3.m6083l0(y73Var3);
                    obj19 = y73Var3;
                }
                p30.m8301b(str2, str3, w73Var6, m83Var2, y73Var2, (y73) obj19, m83Var, y60Var, null, null, k93Var3, 16777216);
                break;
            case 3:
                xi5 xi5Var3 = (xi5) obj11;
                el2 el2Var = (el2) obj10;
                t07 t07Var = (t07) obj9;
                String str4 = (String) obj8;
                qn4 qn4Var = (qn4) obj7;
                bi5 bi5Var4 = (bi5) obj2;
                k93 k93Var4 = (k93) obj3;
                ((Integer) obj4).intValue();
                ((C0143ds) obj).getClass();
                bi5Var4.getClass();
                oh2 oh2Var = (oh2) i15.m4827E(bi5Var4, fk7.m3566a(oh2.class));
                boolean zM6074h8 = k93Var4.m6074h(xi5Var3) | k93Var4.m6074h(bi5Var4);
                Object objM6051Q15 = k93Var4.m6051Q();
                Object obj20 = objM6051Q15;
                if (zM6074h8 || objM6051Q15 == c0769up) {
                    lw4 lw4Var = new lw4(xi5Var3, bi5Var4, (byte) 0);
                    k93Var4.m6083l0(lw4Var);
                    obj20 = lw4Var;
                }
                w73 w73Var7 = (w73) obj20;
                ef5 ef5VarM3832u = fy5.m3832u(el2Var.f7925l, k93Var4, 0);
                fh2 fh2Var = ((wk2) ef5VarM3832u.getValue()).f38861b;
                j07 j07Var = ((wk2) ef5VarM3832u.getValue()).f38862c;
                if (t07Var == null || !z14.m12812k(str4, oh2Var.f25385a) || !z14.m12812k(((wk2) ef5VarM3832u.getValue()).f38860a, t07Var) || fh2Var == null || j07Var == null) {
                    k93Var4.m6065c0(391639191);
                    zM6070f = k93Var4.m6070f(w73Var7);
                    Object objM6051Q16 = k93Var4.m6051Q();
                    obj6 = objM6051Q16;
                    if (zM6070f || objM6051Q16 == c0769up) {
                        wr0 wr0Var = new wr0(w73Var7, null, (byte) 1);
                        k93Var4.m6083l0(wr0Var);
                        obj6 = wr0Var;
                    }
                    ni0.m7556k((m83) obj6, k93Var4, bi5Var4);
                    k93Var4.m6090p(false);
                } else {
                    wk2 wk2Var = (wk2) ef5VarM3832u.getValue();
                    wk2Var.getClass();
                    Object obj21 = wk2Var.f38866g;
                    if (obj21 != null && ((wk2) el2Var.f7924k.getValue()).f38866g == obj21 && el2Var.m2997w(wk2Var)) {
                        k93Var4.m6065c0(391735043);
                        boolean z = oh2Var.f25386b;
                        boolean z2 = oh2Var.f25387c;
                        boolean zM6074h9 = k93Var4.m6074h(xi5Var3) | k93Var4.m6074h(bi5Var4);
                        Object objM6051Q17 = k93Var4.m6051Q();
                        Object obj22 = objM6051Q17;
                        if (zM6074h9 || objM6051Q17 == c0769up) {
                            lw4 lw4Var2 = new lw4(xi5Var3, bi5Var4, (byte) 1);
                            k93Var4.m6083l0(lw4Var2);
                            obj22 = lw4Var2;
                        }
                        w73 w73Var8 = (w73) obj22;
                        boolean zM6074h10 = k93Var4.m6074h(xi5Var3) | k93Var4.m6074h(bi5Var4);
                        Object objM6051Q18 = k93Var4.m6051Q();
                        Object obj23 = objM6051Q18;
                        if (zM6074h10 || objM6051Q18 == c0769up) {
                            lw4 lw4Var3 = new lw4(xi5Var3, bi5Var4, (byte) 2);
                            k93Var4.m6083l0(lw4Var3);
                            obj23 = lw4Var3;
                        }
                        w73 w73Var9 = (w73) obj23;
                        boolean zM6074h11 = k93Var4.m6074h(xi5Var3) | k93Var4.m6074h(bi5Var4);
                        Object objM6051Q19 = k93Var4.m6051Q();
                        Object obj24 = objM6051Q19;
                        if (zM6074h11 || objM6051Q19 == c0769up) {
                            lw4 lw4Var4 = new lw4(xi5Var3, bi5Var4, (byte) 3);
                            k93Var4.m6083l0(lw4Var4);
                            obj24 = lw4Var4;
                        }
                        w73 w73Var10 = (w73) obj24;
                        boolean zM6074h12 = k93Var4.m6074h(qn4Var);
                        Object objM6051Q20 = k93Var4.m6051Q();
                        Object obj25 = objM6051Q20;
                        if (zM6074h12 || objM6051Q20 == c0769up) {
                            xh2 xh2Var = new xh2(qn4Var, (byte) 24);
                            k93Var4.m6083l0(xh2Var);
                            obj25 = xh2Var;
                        }
                        kg3.m6284g(el2Var, t07Var, fh2Var, j07Var, z, z2, w73Var8, w73Var9, w73Var10, (w73) obj25, k93Var4, 8 | (j07.f15466m << 9));
                        k93Var4.m6090p(false);
                    } else {
                        k93Var4.m6065c0(391639191);
                        zM6070f = k93Var4.m6070f(w73Var7);
                        Object objM6051Q110 = k93Var4.m6051Q();
                        obj6 = objM6051Q110;
                        if (zM6070f) {
                            wr0 wr0Var2 = new wr0(w73Var7, null, (byte) 1);
                            k93Var4.m6083l0(wr0Var2);
                            obj6 = wr0Var2;
                        } else {
                            wr0 wr0Var3 = new wr0(w73Var7, null, (byte) 1);
                            k93Var4.m6083l0(wr0Var3);
                            obj6 = wr0Var3;
                        }
                        ni0.m7556k((m83) obj6, k93Var4, bi5Var4);
                        k93Var4.m6090p(false);
                    }
                }
                break;
            default:
                it5 it5Var = (it5) obj11;
                o01 o01Var = (o01) obj10;
                i80 i80Var = (i80) obj9;
                w73 w73Var11 = (w73) obj8;
                List list = (List) obj7;
                C0143ds c0143ds = (C0143ds) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                k93 k93Var5 = (k93) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                c0143ds.getClass();
                InterfaceC0883xs interfaceC0883xs = c0143ds.f6605a;
                int i3 = (iIntValue3 & 6) == 0 ? ((iIntValue3 & 8) == 0 ? k93Var5.m6070f(c0143ds) : k93Var5.m6074h(c0143ds) ? 4 : 2) | iIntValue3 : iIntValue3;
                if ((iIntValue3 & 48) == 0) {
                    i3 |= k93Var5.m6066d(iIntValue2) ? 32 : 16;
                }
                if (!k93Var5.m6053T(i3 & 1, (i3 & 147) != 146)) {
                    k93Var5.m6056W();
                } else if (iIntValue2 == 1) {
                    k93Var5.m6065c0(-1812130722);
                    y95.m12532j(it5Var, o01Var, i80Var, w73Var11, k93Var5, 8);
                    k93Var5.m6090p(false);
                } else if (iIntValue2 == 2) {
                    k93Var5.m6065c0(-1812127662);
                    y95.m12534l(it5Var, k93Var5, 8);
                    k93Var5.m6090p(false);
                } else if (iIntValue2 == 3) {
                    k93Var5.m6065c0(-1812125681);
                    y95.m12537o(list, o01Var, interfaceC0883xs.mo2450a().f2274a.mo5295h1() == ep2.f8160j && !interfaceC0883xs.mo2450a().m962g(), k93Var5, 0);
                    k93Var5.m6090p(false);
                } else {
                    k93Var5.m6065c0(-341003449);
                    k93Var5.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ ew3(xi5 xi5Var, uz4 uz4Var, C0715t8 c0715t8, m83 m83Var, ef5 ef5Var) {
        this.f8489i = (byte) 2;
        this.f8491k = xi5Var;
        this.f8492l = uz4Var;
        this.f8493m = c0715t8;
        this.f8494n = m83Var;
        this.f8490j = ef5Var;
    }

    public /* synthetic */ ew3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.f8489i = b;
        this.f8490j = obj;
        this.f8491k = obj2;
        this.f8492l = obj3;
        this.f8493m = obj4;
        this.f8494n = obj5;
    }
}
