package p000;

import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zv4 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43972i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f43973j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ gb2 f43974k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ xi5 f43975l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0715t8 f43976m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ef5 f43977n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f43978o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f43979p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f43980q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f43981r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f43982s;

    public /* synthetic */ zv4(gb2 gb2Var, gb2 gb2Var2, C0715t8 c0715t8, xi5 xi5Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, ef5 ef5Var6) {
        this.f43974k = gb2Var;
        this.f43981r = gb2Var2;
        this.f43976m = c0715t8;
        this.f43975l = xi5Var;
        this.f43973j = ef5Var;
        this.f43977n = ef5Var2;
        this.f43978o = ef5Var3;
        this.f43979p = ef5Var4;
        this.f43980q = ef5Var5;
        this.f43982s = ef5Var6;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b;
        float fMo1367a;
        Object obj5;
        final ef5 ef5Var;
        zo6 zo6Var;
        xi5 xi5Var;
        C0715t8 c0715t8;
        byte b2 = this.f43972i;
        dc9 dc9Var = dc9.f5870a;
        byte b3 = 2;
        C0769up c0769up = ti1.f33974a;
        ef5 ef5Var2 = this.f43979p;
        ef5 ef5Var3 = this.f43978o;
        ef5 ef5Var4 = this.f43977n;
        Object obj6 = this.f43982s;
        Object obj7 = this.f43981r;
        gb2 gb2Var = this.f43974k;
        ef5 ef5Var5 = this.f43973j;
        switch (b2) {
            case 0:
                gb2 gb2Var2 = (gb2) obj7;
                ef5 ef5Var6 = (ef5) obj6;
                k93 k93Var = (k93) obj3;
                ((Integer) obj4).getClass();
                ((C0143ds) obj).getClass();
                ((bi5) obj2).getClass();
                boolean zBooleanValue = ((Boolean) ef5Var4.getValue()).booleanValue();
                sk4 sk4Var = (sk4) ef5Var3.getValue();
                um4 um4Var = sk4Var != null ? sk4Var.f32491a : null;
                float f = gb2Var.f10801i;
                float f2 = gb2Var2.f10801i;
                C0715t8 c0715t9 = this.f43976m;
                boolean zM6074h = k93Var.m6074h(c0715t9);
                xi5 xi5Var2 = this.f43975l;
                boolean zM6074h2 = zM6074h | k93Var.m6074h(xi5Var2);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6074h2 || objM6051Q == c0769up) {
                    objM6051Q = new pw4(xi5Var2, c0715t9, ef5Var2, (byte) 0);
                    k93Var.m6083l0(objM6051Q);
                }
                y73 y73Var = (y73) objM6051Q;
                boolean zM6074h3 = k93Var.m6074h(c0715t9) | k93Var.m6074h(xi5Var2);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6074h3 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new pw4(xi5Var2, c0715t9, ef5Var2, (byte) 1);
                    k93Var.m6083l0(objM6051Q2);
                }
                y73 y73Var2 = (y73) objM6051Q2;
                boolean zM6074h4 = k93Var.m6074h(c0715t9) | k93Var.m6074h(xi5Var2);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6074h4 || objM6051Q3 == c0769up) {
                    objM6051Q3 = new pw4(xi5Var2, c0715t9, ef5Var2, (byte) 2);
                    k93Var.m6083l0(objM6051Q3);
                }
                y73 y73Var3 = (y73) objM6051Q3;
                boolean zM6070f = k93Var.m6070f(ef5Var5) | k93Var.m6074h(xi5Var2);
                Object objM6051Q4 = k93Var.m6051Q();
                if (zM6070f || objM6051Q4 == c0769up) {
                    objM6051Q4 = new xx4(xi5Var2, ef5Var5, (byte) 0);
                    k93Var.m6083l0(objM6051Q4);
                }
                w73 w73Var = (w73) ((x83) objM6051Q4);
                boolean zM6074h5 = k93Var.m6074h(c0715t9) | k93Var.m6074h(xi5Var2);
                Object objM6051Q5 = k93Var.m6051Q();
                if (zM6074h5 || objM6051Q5 == c0769up) {
                    b = 0;
                    objM6051Q5 = new qw4(xi5Var2, c0715t9, ef5Var2, b);
                    k93Var.m6083l0(objM6051Q5);
                } else {
                    b = 0;
                }
                w73 w73Var2 = (w73) objM6051Q5;
                Object objM6051Q6 = k93Var.m6051Q();
                if (objM6051Q6 == c0769up) {
                    objM6051Q6 = new rw4(this.f43980q, ef5Var3, ef5Var6, b);
                    k93Var.m6083l0(objM6051Q6);
                }
                y73 y73Var4 = (y73) objM6051Q6;
                boolean zM6074h6 = k93Var.m6074h(xi5Var2);
                Object objM6051Q7 = k93Var.m6051Q();
                if (zM6074h6 || objM6051Q7 == c0769up) {
                    objM6051Q7 = new jw4(xi5Var2, (byte) 11);
                    k93Var.m6083l0(objM6051Q7);
                }
                j15.m5447c(f, f2, y73Var, y73Var2, y73Var3, w73Var, w73Var2, um4Var, y73Var4, null, (w73) objM6051Q7, zBooleanValue, k93Var, 100663296);
                break;
            default:
                final uz4 uz4Var = (uz4) obj7;
                m83 m83Var = (m83) obj6;
                bi5 bi5Var = (bi5) obj2;
                k93 k93Var2 = (k93) obj3;
                ((Integer) obj4).getClass();
                ((C0143ds) obj).getClass();
                bi5Var.getClass();
                final zo6 zo6Var2 = (zo6) i15.m4827E(bi5Var, fk7.m3566a(zo6.class));
                String str = bi5Var.f2695n;
                boolean zM6070f2 = k93Var2.m6070f(ef5Var5) | k93Var2.m6074h(bi5Var);
                Object objM6051Q8 = k93Var2.m6051Q();
                if (zM6070f2 || objM6051Q8 == c0769up) {
                    objM6051Q8 = new mw4(bi5Var, ef5Var5, b3);
                    k93Var2.m6083l0(objM6051Q8);
                }
                ni0.m7542b(str, (y73) objM6051Q8, k93Var2);
                final rh7 rh7VarM3782v0 = fy4.m3782v0(EnumC0527o6.f24869m, zo6Var2.f43686a, zo6Var2.f43688c, zo6Var2.f43689d);
                String str2 = zo6Var2.f43686a;
                boolean zBooleanValue2 = ((Boolean) ef5Var2.getValue()).booleanValue();
                String str3 = zo6Var2.f43687b;
                bi5 bi5Var2 = (bi5) ef5Var3.getValue();
                boolean zM12812k = z14.m12812k(bi5Var2 != null ? bi5Var2.f2695n : null, str);
                if (z14.m12812k((String) ef5Var5.getValue(), str)) {
                    k93Var2.m6065c0(1884212177);
                    WeakHashMap weakHashMap = nn9.f24117w;
                    fMo1367a = z14.m12814m(s05.m9513l(k93Var2).f24122e, k93Var2).mo1367a();
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(1884213133);
                    k93Var2.m6090p(false);
                    fMo1367a = gb2Var.f10801i;
                }
                final xi5 xi5Var3 = this.f43975l;
                boolean zM6074h7 = k93Var2.m6074h(xi5Var3);
                Object objM6051Q9 = k93Var2.m6051Q();
                if (zM6074h7 || objM6051Q9 == c0769up) {
                    objM6051Q9 = new vw4(xi5Var3, (byte) 5);
                    k93Var2.m6083l0(objM6051Q9);
                }
                w73 w73Var3 = (w73) objM6051Q9;
                boolean zM6074h8 = k93Var2.m6074h(xi5Var3);
                Object objM6051Q10 = k93Var2.m6051Q();
                if (zM6074h8 || objM6051Q10 == c0769up) {
                    objM6051Q10 = new kw4(xi5Var3, (byte) 13);
                    k93Var2.m6083l0(objM6051Q10);
                }
                y73 y73Var5 = (y73) objM6051Q10;
                final C0715t8 c0715t10 = this.f43976m;
                boolean zM6074h9 = k93Var2.m6074h(c0715t10) | k93Var2.m6074h(xi5Var3) | k93Var2.m6074h(zo6Var2);
                Object objM6051Q11 = k93Var2.m6051Q();
                ef5 ef5Var7 = this.f43980q;
                if (zM6074h9 || objM6051Q11 == c0769up) {
                    final byte b4 = 0;
                    ef5Var = ef5Var7;
                    obj5 = new y73() { // from class: ww4
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj8) {
                            byte b5 = b4;
                            dc9 dc9Var2 = dc9.f5870a;
                            ef5 ef5Var8 = ef5Var;
                            C0715t8 c0715t11 = c0715t10;
                            xi5 xi5Var4 = xi5Var3;
                            zo6 zo6Var3 = zo6Var2;
                            String str4 = (String) obj8;
                            switch (b5) {
                                case 0:
                                    str4.getClass();
                                    fy4.m3720F(xi5Var4, c0715t11, ef5Var8, str4, new C0563p5(EnumC0309i9.f14081m, zo6Var3.f43686a));
                                    break;
                                default:
                                    str4.getClass();
                                    fy4.m3719E(xi5Var4, c0715t11, ef5Var8, str4, new C0563p5(EnumC0309i9.f14081m, zo6Var3.f43686a));
                                    break;
                            }
                            return dc9Var2;
                        }
                    };
                    zo6Var = zo6Var2;
                    xi5Var = xi5Var3;
                    c0715t8 = c0715t10;
                    k93Var2.m6083l0(obj5);
                } else {
                    ef5Var = ef5Var7;
                    xi5Var = xi5Var3;
                    c0715t8 = c0715t10;
                    obj5 = objM6051Q11;
                    zo6Var = zo6Var2;
                }
                y73 y73Var6 = (y73) obj5;
                boolean zM6074h10 = k93Var2.m6074h(uz4Var) | k93Var2.m6074h(rh7VarM3782v0);
                Object objM6051Q12 = k93Var2.m6051Q();
                if (zM6074h10 || objM6051Q12 == c0769up) {
                    objM6051Q12 = new q83() { // from class: xw4
                        @Override // p000.q83
                        /* JADX INFO: renamed from: s */
                        public final Object mo1172s(Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Serializable serializable) {
                            final List list = (List) obj8;
                            final int iIntValue = ((Integer) obj9).intValue();
                            final String str4 = (String) obj10;
                            final g96 g96Var = (g96) obj11;
                            final es6 es6Var = (es6) obj12;
                            final String str5 = (String) serializable;
                            list.getClass();
                            es6Var.getClass();
                            final uz4 uz4Var2 = uz4Var;
                            final rh7 rh7Var = rh7VarM3782v0;
                            uz4Var2.m10845y(new w73() { // from class: dz4
                                @Override // p000.w73
                                /* JADX INFO: renamed from: b */
                                public final Object mo240b() {
                                    r96 r96Var;
                                    String string;
                                    l86 l86Var = uz4Var2.f36312d;
                                    String str6 = str4;
                                    String str7 = null;
                                    if (str6 != null) {
                                        String strM7661w0 = nl8.m7661w0(str6, "downloaded:playlist:");
                                        String str8 = str5;
                                        if (str8 != null && (string = nl8.m7639L0(str8).toString()) != null) {
                                            String lowerCase = string.toLowerCase(Locale.ROOT);
                                            lowerCase.getClass();
                                            if (!nl8.m7654p0(lowerCase)) {
                                                str7 = lowerCase;
                                            }
                                        }
                                        r96Var = new r96(strM7661w0, es6Var, str7);
                                    } else {
                                        r96Var = null;
                                    }
                                    l86.m6593H(l86Var, list, iIntValue, str6, r96Var, null, null, rh7Var, g96Var, 448);
                                    return dc9.f5870a;
                                }
                            });
                            return dc9.f5870a;
                        }
                    };
                    k93Var2.m6083l0(objM6051Q12);
                }
                q83 q83Var = (q83) objM6051Q12;
                boolean zM6074h11 = k93Var2.m6074h(c0715t8) | k93Var2.m6074h(xi5Var) | k93Var2.m6074h(zo6Var);
                Object objM6051Q13 = k93Var2.m6051Q();
                if (zM6074h11 || objM6051Q13 == c0769up) {
                    final byte b5 = 1;
                    final xi5 xi5Var4 = xi5Var;
                    final zo6 zo6Var3 = zo6Var;
                    final C0715t8 c0715t11 = c0715t8;
                    y73 y73Var7 = new y73() { // from class: ww4
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj8) {
                            byte b6 = b5;
                            dc9 dc9Var2 = dc9.f5870a;
                            ef5 ef5Var8 = ef5Var;
                            C0715t8 c0715t12 = c0715t11;
                            xi5 xi5Var5 = xi5Var4;
                            zo6 zo6Var4 = zo6Var3;
                            String str4 = (String) obj8;
                            switch (b6) {
                                case 0:
                                    str4.getClass();
                                    fy4.m3720F(xi5Var5, c0715t12, ef5Var8, str4, new C0563p5(EnumC0309i9.f14081m, zo6Var4.f43686a));
                                    break;
                                default:
                                    str4.getClass();
                                    fy4.m3719E(xi5Var5, c0715t12, ef5Var8, str4, new C0563p5(EnumC0309i9.f14081m, zo6Var4.f43686a));
                                    break;
                            }
                            return dc9Var2;
                        }
                    };
                    k93Var2.m6083l0(y73Var7);
                    objM6051Q13 = y73Var7;
                }
                y73 y73Var8 = (y73) objM6051Q13;
                boolean zM6074h12 = k93Var2.m6074h(xi5Var);
                Object objM6051Q14 = k93Var2.m6051Q();
                byte b6 = 14;
                if (zM6074h12 || objM6051Q14 == c0769up) {
                    objM6051Q14 = new kw4(xi5Var, (byte) 14);
                    k93Var2.m6083l0(objM6051Q14);
                }
                y73 y73Var9 = (y73) objM6051Q14;
                boolean zM6070f3 = k93Var2.m6070f(ef5Var4);
                Object objM6051Q15 = k93Var2.m6051Q();
                if (zM6070f3 || objM6051Q15 == c0769up) {
                    objM6051Q15 = new lh4(ef5Var4, b6);
                    k93Var2.m6083l0(objM6051Q15);
                }
                w73 w73Var4 = (w73) objM6051Q15;
                boolean zM6070f4 = k93Var2.m6070f(ef5Var3) | k93Var2.m6074h(bi5Var) | k93Var2.m6070f(ef5Var5);
                Object objM6051Q16 = k93Var2.m6051Q();
                if (zM6070f4 || objM6051Q16 == c0769up) {
                    objM6051Q16 = new kf3((Object) bi5Var, (Object) ef5Var3, (Object) ef5Var5, (byte) 12);
                    k93Var2.m6083l0(objM6051Q16);
                }
                hq6.m4678j(str2, fMo1367a, w73Var3, y73Var5, y73Var6, q83Var, null, null, null, null, str3, null, null, zBooleanValue2, null, m83Var, y73Var8, y73Var9, null, w73Var4, (y73) objM6051Q16, zM12812k, k93Var2, 0);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ zv4(ef5 ef5Var, gb2 gb2Var, xi5 xi5Var, C0715t8 c0715t8, uz4 uz4Var, m83 m83Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5) {
        this.f43973j = ef5Var;
        this.f43974k = gb2Var;
        this.f43975l = xi5Var;
        this.f43976m = c0715t8;
        this.f43981r = uz4Var;
        this.f43982s = m83Var;
        this.f43977n = ef5Var2;
        this.f43978o = ef5Var3;
        this.f43979p = ef5Var4;
        this.f43980q = ef5Var5;
    }
}
