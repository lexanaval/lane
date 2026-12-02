package p000;

import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d20 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5374i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f5375j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f5376k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f5377l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f5378m;

    public /* synthetic */ d20(lo0 lo0Var, String str, ob5 ob5Var, w73 w73Var, int i) {
        this.f5374i = (byte) 4;
        this.f5376k = lo0Var;
        this.f5375j = str;
        this.f5378m = ob5Var;
        this.f5377l = w73Var;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x016a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0181  */
    /* JADX WARN: Code duplicated, block: B:63:0x0183  */
    /* JADX WARN: Code duplicated, block: B:65:0x0186  */
    /* JADX WARN: Code duplicated, block: B:66:0x0190  */
    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        char c;
        char c2;
        String str;
        String lowerCase;
        byte b = this.f5374i;
        C0769up c0769up = ti1.f33974a;
        String str2 = null;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f5378m;
        Object obj4 = this.f5377l;
        Object obj5 = this.f5376k;
        Object obj6 = this.f5375j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ds7.m2482a((String) obj6, (String) obj5, (w73) obj4, (y60) obj3, (k93) obj, i15.m4828F(4097));
                break;
            case 1:
                j39 j39Var = (j39) obj5;
                String str3 = (String) obj6;
                lh6 lh6Var = (lh6) obj4;
                y73 y73Var = (y73) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    boolean z = lh6Var != null && lh6Var.m6821a(j39Var);
                    boolean zM6070f = k93Var.m6070f(y73Var) | k93Var.m6074h(j39Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new f30(y73Var, j39Var, (byte) 0);
                        k93Var.m6083l0(objM6051Q);
                    }
                    i60.m4887k(j39Var, str3, z, null, null, (w73) objM6051Q, k93Var, j39.f15649n, 24);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                a25.m48b((rr0) obj6, (w73) obj4, (y73) obj5, (bs0) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                gn0.m4169e((kl0) obj6, (List) obj5, (ob5) obj3, (w73) obj4, (k93) obj, i15.m4828F(385));
                break;
            case 4:
                ((Integer) obj2).getClass();
                gn0.m4170f((lo0) obj5, (String) obj6, (ob5) obj3, (w73) obj4, (k93) obj, i15.m4828F(9));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                qp0.m8823a((sp0) obj6, (w73) obj4, (y73) obj5, (ob5) obj3, (k93) obj, i15.m4828F(1));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ob5 ob5Var = (ob5) obj6;
                ef5 ef5Var = (ef5) obj5;
                bh1 bh1Var = (bh1) obj4;
                sv0 sv0Var = (sv0) obj3;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0864x9(ef5Var, (byte) 20);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    ob5 ob5VarM2470L = ds7.m2470L(ob5Var, (y73) objM6051Q2);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, true);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2470L);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(te4.f33812a0);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    bh1Var.mo5o(k93Var2, 0);
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (objM6051Q3 == c0769up) {
                        objM6051Q3 = new zq0(ef5Var, (byte) 4);
                        k93Var2.m6083l0(objM6051Q3);
                    }
                    sv0Var.m9932b(6, (w73) objM6051Q3, k93Var2);
                    k93Var2.m6090p(true);
                }
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                wa2.m11442a((za2) obj6, (w73) obj4, (w73) obj5, (ob5) obj3, (k93) obj, i15.m4828F(1));
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                el2 el2Var = (el2) obj6;
                t07 t07Var = (t07) obj5;
                sh2 sh2Var = (sh2) obj4;
                long jLongValue = ((Long) obj).longValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ((iy5) obj3).m5329i(jLongValue);
                el2Var.getClass();
                t07Var.getClass();
                sh2Var.getClass();
                wk2 wk2Var = (wk2) el2Var.f7925l.f32186i.getValue();
                fh2 fh2Var = wk2Var.f38861b;
                if ((fh2Var != null ? fh2Var.f9421a : null) == sh2Var && z14.m12812k(wk2Var.f38860a, t07Var) && el2Var.m2996v(el2Var.f7934u, t07Var)) {
                    if (zBooleanValue && !wk2Var.f38865f) {
                        mg8 mg8Var = el2Var.f7924k;
                        wk2 wk2VarM11574a = wk2.m11574a(wk2Var, null, 95);
                        mg8Var.getClass();
                        mg8Var.m7181m(null, wk2VarM11574a);
                    }
                    e65.m2776G(r00.m9066R(el2Var), null, null, new C0792vb(el2Var, t07Var, sh2Var, jLongValue, zBooleanValue, (nn1) null), 3);
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                o99.m7869o((g53) obj6, (se7) obj5, (eh6) obj3, (w73) obj4, (k93) obj, i15.m4828F(513));
                break;
            case 10:
                ((Integer) obj2).getClass();
                o99.m7868n((xc6) obj6, (ih6) obj5, (ob5) obj4, (bh1) obj3, (k93) obj, i15.m4828F(3073));
                break;
            case 11:
                ((Integer) obj2).getClass();
                xa3.m12002b((za3) obj6, (w73) obj4, (w73) obj5, (ob5) obj3, (k93) obj, i15.m4828F(9));
                break;
            case 12:
                ((Integer) obj2).getClass();
                hz0.m4761S((jv3) obj5, (String) obj6, (w73) obj4, (w73) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                C0823w5.m11370e((jv3) obj6, (w73) obj4, (w73) obj5, (y73) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                ht3.m4708c((jv3) obj6, (w73) obj4, (ob5) obj5, (y73) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                au3.m622a((bu3) obj6, (w73) obj4, (w73) obj5, (w73) obj3, (k93) obj, i15.m4828F(9));
                break;
            case 16:
                ((Integer) obj2).getClass();
                fv3.m3678c((pv3) obj6, (w73) obj4, (w73) obj5, (ob5) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                e65.m2783c((String) obj6, (m83) obj5, (w73) obj4, (y73) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                hz0.m4763U((y64) obj6, (ob5) obj5, (xh4) obj4, (mh4) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                zj4.m12984b((w73) obj4, (w73) obj6, (w73) obj5, (w73) obj3, (k93) obj, i15.m4828F(439));
                break;
            case 20:
                ((Integer) obj2).getClass();
                rk4.m9311b((sk4) obj5, (String) obj6, (y73) obj4, (ob5) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                bv4.m1333a((w73) obj4, (y73) obj6, (y73) obj5, (jo5) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                zn5.m13068c((in5) obj6, (y73) obj5, (y73) obj4, (y73) obj3, (k93) obj, i15.m4828F(9));
                break;
            case 23:
                ((Integer) obj2).getClass();
                y95.m12532j((it5) obj6, (o01) obj5, (i80) obj3, (w73) obj4, (k93) obj, i15.m4828F(9));
                break;
            case 24:
                ((Integer) obj2).getClass();
                gd6.m4044f((hd6) obj6, (w73) obj4, (w73) obj5, (w73) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                gd6.m4043e((hd6) obj6, (w73) obj4, (w73) obj5, (ob5) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 26:
                hi6 hi6Var = (hi6) obj6;
                gs1 gs1Var = (gs1) obj5;
                ef5 ef5Var2 = (ef5) obj4;
                ef5 ef5Var3 = (ef5) obj3;
                byte[] bArr = (byte[]) obj;
                String str4 = (String) obj2;
                if (hi6Var.f12850a && bArr != null) {
                    if (bArr.length >= 3) {
                        c2 = 1;
                        if (bArr[0] == -1) {
                            c = 2;
                            if (bArr[1] == -40 && bArr[2] == -1) {
                                str = "image/jpeg";
                            }
                            if (str == null) {
                                str2 = str;
                            } else if (str4 != null) {
                                lowerCase = str4.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                if (r00.m9108q0(new String[]{"image/jpeg", "image/png", "image/gif"}).contains(lowerCase)) {
                                    str2 = lowerCase;
                                }
                            }
                            if (str2 == null) {
                                b45 b45Var = new b45(bArr, str2);
                                hi6Var.f12851b = b45Var;
                                gs1Var.m4265b(b45Var, cs1.SQUARE_1_1, new eg6(hi6Var, ef5Var3, (byte) 3));
                            } else {
                                ((w73) ef5Var2.getValue()).mo240b();
                            }
                        } else {
                            c = 2;
                        }
                    } else {
                        c = 2;
                        c2 = 1;
                    }
                    str = (bArr.length >= 8 && bArr[0] == -119 && bArr[c2] == 80 && bArr[c] == 78 && bArr[3] == 71) ? "image/png" : (bArr.length >= 6 && bArr[0] == 71 && bArr[c2] == 73 && bArr[c] == 70) ? "image/gif" : null;
                    if (str == null) {
                        str2 = str;
                    } else if (str4 != null) {
                        lowerCase = str4.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (r00.m9108q0(new String[]{"image/jpeg", "image/png", "image/gif"}).contains(lowerCase)) {
                            str2 = lowerCase;
                        }
                    }
                    if (str2 == null) {
                        b45 b45Var2 = new b45(bArr, str2);
                        hi6Var.f12851b = b45Var2;
                        gs1Var.m4265b(b45Var2, cs1.SQUARE_1_1, new eg6(hi6Var, ef5Var3, (byte) 3));
                    } else {
                        ((w73) ef5Var2.getValue()).mo240b();
                    }
                }
                break;
            case 27:
                ((Integer) obj2).getClass();
                du4.m2542b((ik6) obj6, (w73) obj4, (y73) obj5, (jo5) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                mk6.m7212c((ok6) obj6, (y73) obj5, (w73) obj4, (y73) obj3, (k93) obj, i15.m4828F(1));
                break;
            default:
                jf5 jf5Var = (jf5) obj6;
                az6 az6Var = (az6) obj5;
                w73 w73Var = (w73) obj4;
                fz6 fz6Var = (fz6) obj3;
                k93 k93Var3 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    k93Var3.m6056W();
                } else {
                    tp2 tp2VarM8099d = op2.m8099d(x11.m11780Q(350, 0, null, 6), 2);
                    k99 k99VarM11780Q = x11.m11780Q(450, 0, null, 6);
                    Object objM6051Q4 = k93Var3.m6051Q();
                    if (objM6051Q4 == c0769up) {
                        objM6051Q4 = new mu6((byte) 23);
                        k93Var3.m6083l0(objM6051Q4);
                    }
                    tp2 tp2VarM10355a = tp2VarM8099d.m10355a(op2.m8103h(k99VarM11780Q, (y73) objM6051Q4));
                    ks2 ks2VarM8100e = op2.m8100e(x11.m11780Q(250, 0, null, 6), 2);
                    k99 k99VarM11780Q2 = x11.m11780Q(350, 0, null, 6);
                    Object objM6051Q5 = k93Var3.m6051Q();
                    if (objM6051Q5 == c0769up) {
                        objM6051Q5 = new mu6((byte) 24);
                        k93Var3.m6083l0(objM6051Q5);
                    }
                    hz0.m4749I(jf5Var, ob8.m7960d(lb5.f19503i, 1.0f), tp2VarM10355a, ks2VarM8100e.m6384a(op2.m8105j(k99VarM11780Q2, (y73) objM6051Q5)), null, e72.m2831y(2057439154, new C0645rc(az6Var, w73Var, fz6Var, (byte) 29), k93Var3), k93Var3, 200112, 16);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ d20(w73 w73Var, i83 i83Var, i83 i83Var2, Object obj, int i, byte b) {
        this.f5374i = b;
        this.f5377l = w73Var;
        this.f5375j = i83Var;
        this.f5376k = i83Var2;
        this.f5378m = obj;
    }

    public /* synthetic */ d20(j39 j39Var, String str, lh6 lh6Var, y73 y73Var) {
        this.f5374i = (byte) 1;
        this.f5376k = j39Var;
        this.f5375j = str;
        this.f5377l = lh6Var;
        this.f5378m = y73Var;
    }

    public /* synthetic */ d20(Object obj, w73 w73Var, Object obj2, Object obj3, int i, byte b) {
        this.f5374i = b;
        this.f5375j = obj;
        this.f5377l = w73Var;
        this.f5376k = obj2;
        this.f5378m = obj3;
    }

    public /* synthetic */ d20(Object obj, Object obj2, Object obj3, w73 w73Var, int i, byte b) {
        this.f5374i = b;
        this.f5375j = obj;
        this.f5376k = obj2;
        this.f5378m = obj3;
        this.f5377l = w73Var;
    }

    public /* synthetic */ d20(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f5374i = b;
        this.f5375j = obj;
        this.f5376k = obj2;
        this.f5377l = obj3;
        this.f5378m = obj4;
    }

    public /* synthetic */ d20(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.f5374i = b;
        this.f5375j = obj;
        this.f5376k = obj2;
        this.f5377l = obj3;
        this.f5378m = obj4;
    }

    public /* synthetic */ d20(Object obj, String str, i83 i83Var, Object obj2, int i, byte b) {
        this.f5374i = b;
        this.f5376k = obj;
        this.f5375j = str;
        this.f5377l = i83Var;
        this.f5378m = obj2;
    }
}
