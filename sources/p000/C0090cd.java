package p000;

import java.util.List;

/* JADX INFO: renamed from: cd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0090cd implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4081i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f4082j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f4083k;

    public /* synthetic */ C0090cd(Object obj, Object obj2, byte b) {
        this.f4081i = b;
        this.f4082j = obj;
        this.f4083k = obj2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        String strM2880a;
        byte b = this.f4081i;
        dc4 dc4Var = te4.f33812a0;
        C0769up c0769up = ti1.f33974a;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f4083k;
        Object obj4 = this.f4082j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC0498ne.m7477g((List) obj4, (y73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                ((C0686sg) obj4).m9784a(fFloatValue, ((Float) obj2).floatValue());
                ((zj7) obj3).f43474i = fFloatValue;
                return dc9Var;
            case 2:
                ViewOnAttachStateChangeListenerC0283hk viewOnAttachStateChangeListenerC0283hk = (ViewOnAttachStateChangeListenerC0283hk) obj3;
                int iIntValue = ((Integer) obj).intValue();
                h38 h38Var = (h38) obj2;
                if (!((i38) obj4).f13698b.m2347c(h38Var.f12126f)) {
                    viewOnAttachStateChangeListenerC0283hk.m4586m(iIntValue, h38Var);
                    viewOnAttachStateChangeListenerC0283hk.f12931o.mo3253d(dc9Var);
                }
                return dc9Var;
            case 3:
                ((Integer) obj2).getClass();
                b04.m766d((ob5) obj4, (m83) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 4:
                ((Integer) obj2).getClass();
                o99.m7872r((rl7) obj4, (y73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                String str = (String) obj3;
                String str2 = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str2.getClass();
                str.getClass();
                d10 d10Var = ((f10) obj4).f8677b;
                mg8 mg8Var = d10Var.f5334c;
                String string = nl8.m7639L0(str2).toString();
                if (zBooleanValue || !((e10) mg8Var.getValue()).f7001a.equals(str) || !((e10) mg8Var.getValue()).f7002b.equals(string)) {
                    long j = d10Var.f5337f + 1;
                    d10Var.f5337f = j;
                    xf8 xf8Var = d10Var.f5336e;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    d10Var.f5336e = null;
                    mg8Var.m7181m(null, new e10(str, string, string.length() > 0, null, null, 24));
                    if (string.length() != 0) {
                        d10Var.f5336e = e65.m2776G(d10Var.f5332a, null, null, new C0684se(zBooleanValue, d10Var, str, string, j, (nn1) null), 3);
                    }
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                qp0.m8829g((sp0) obj4, (y73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                xr0.m12305a((lr0) obj4, (y73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                ((ko3) obj4).mo803i((bh1) obj3, (k93) obj, i15.m4828F(7));
                return dc9Var;
            case 9:
                wm8 wm8Var = (wm8) obj;
                nl1 nl1Var = (nl1) obj2;
                return ((s15) obj4).mo590e(wm8Var, wm8Var.mo1150C(new bh1(-431986394, true, new C0090cd((bh1) obj3, new wz0(wm8Var, nl1Var.f24018a), (byte) 10)), dc9Var), nl1Var.f24018a);
            case 10:
                bh1 bh1Var = (bh1) obj4;
                wz0 wz0Var = (wz0) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (k93Var.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    bh1Var.mo25g(wz0Var, k93Var, 0);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 11:
                iw5 iw5Var = (iw5) obj4;
                n83 n83Var = (n83) obj3;
                k93 k93Var2 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (k93Var2.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ob5 ob5VarM7528O = ni0.m7528O(ob8.m7957a(lb5Var, h21.f12065c, h21.f12066d), iw5Var);
                    cu7 cu7VarM628a = au7.m628a(r00.f29643d, fv7.f10115t, k93Var2, 54);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7528O);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    n83Var.mo25g(eu7.f8415a, k93Var2, 6);
                    k93Var2.m6090p(true);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 12:
                ((Integer) obj2).getClass();
                ((jn1) obj4).m5769a((in1) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 13:
                ((Integer) obj2).getClass();
                ((d02) obj4).m2188a((s58) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 14:
                vr8 vr8Var = (vr8) obj4;
                is8 is8Var = (is8) obj3;
                k93 k93Var3 = (k93) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (k93Var3.m6053T(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    boolean zM6070f = k93Var3.m6070f(vr8Var);
                    Object objM6051Q = k93Var3.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = ae8.m271b(new e60(0, vr8Var, vr8.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0, (byte) 15));
                        k93Var3.m6083l0(objM6051Q);
                    }
                    r22.m9139a(is8Var, (ur8) ((jg8) objM6051Q).getValue(), k93Var3, 0);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 15:
                ((Integer) obj2).getClass();
                r22.m9139a((is8) obj4, (ur8) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 16:
                k52 k52Var = (k52) obj4;
                String str3 = (String) obj3;
                k93 k93Var4 = (k93) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (k93Var4.m6053T(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    if (z14.m12812k(k52Var, i52.f13778a)) {
                        k93Var4.m6065c0(1416149804);
                        strM2880a = ec4.m2880a((dl8) cj8.f4423G.getValue(), new Object[0], k93Var4);
                        k93Var4.m6090p(false);
                    } else {
                        k93Var4.m6065c0(-1755429562);
                        dl8 dl8Var = (dl8) gj8.f11303z0.getValue();
                        if (str3 == null) {
                            str3 = "";
                        }
                        strM2880a = ec4.m2880a(dl8Var, new Object[]{str3}, k93Var4);
                        k93Var4.m6090p(false);
                    }
                    pw8.m8565b(strM2880a, null, jo7.m5801h(4289769648L), qu4.m8959o(14), null, null, cp4.m1997D(k93Var4), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 24960, 0, 261994);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case 17:
                ((Integer) obj2).getClass();
                yb4.m12579i((de8) obj3, (List) obj4, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 18:
                ((Integer) obj2).getClass();
                o99.m7858d((w73) obj4, (ya2) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 19:
                ((Integer) obj2).getClass();
                ((jl9) obj4).mo803i((bh1) obj3, (k93) obj, i15.m4828F(7));
                return dc9Var;
            case 20:
                ((Integer) obj2).getClass();
                ((b0a) obj4).mo803i((bh1) obj3, (k93) obj, i15.m4828F(7));
                return dc9Var;
            case 21:
                ((Integer) obj2).getClass();
                ((dz3) obj4).mo803i((bh1) obj3, (k93) obj, i15.m4828F(7));
                return dc9Var;
            case 22:
                ((Integer) obj2).getClass();
                q53.m8655f((xc6) obj3, (List) obj4, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 23:
                r39 r39Var = (r39) obj4;
                ef5 ef5Var = (ef5) obj3;
                k93 k93Var5 = (k93) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (k93Var5.m6053T(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode2 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l2 = k93Var5.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var5, ob5VarM7960d);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(dc4Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var5, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var5, n16VarM6082l2);
                    tt4.m10372G(fv7.f10076G, k93Var5, Integer.valueOf(iHashCode2));
                    tt4.m10369D(k93Var5);
                    tt4.m10372G(fv7.f10073D, k93Var5, ob5VarM11941P2);
                    t39 t39Var = (t39) ef5Var.getValue();
                    zc6 zc6Var = t39Var != null ? new zc6(t39Var.f33310a, t39Var.f33311b, t39Var.f33312c) : null;
                    boolean zM6074h = k93Var5.m6074h(r39Var);
                    Object objM6051Q2 = k93Var5.m6051Q();
                    if (zM6074h || objM6051Q2 == c0769up) {
                        w52 w52Var = new w52(1, r39Var, r39.class, "dismissNotice", "dismissNotice(Ljava/lang/String;)V", 0, (byte) 6);
                        k93Var5.m6083l0(w52Var);
                        objM6051Q2 = w52Var;
                    }
                    bv4.m1335c(zc6Var, (y73) ((x83) objM6051Q2), ni0.m7533T(ni0.m7531R(j15.m5440H(ob8.m7962f(uz0.f36301a.m10834b(lb5Var, fv7.f10106k), 1.0f)), 24.0f, 0.0f, 2), 0.0f, 24.0f, 0.0f, 0.0f, 13), k93Var5, zc6.f43150d);
                    k93Var5.m6090p(true);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case 24:
                u73 u73Var = (u73) obj4;
                ef5 ef5Var2 = (ef5) obj3;
                k93 k93Var6 = (k93) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (k93Var6.m6053T(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    lh7 lh7Var = (lh7) ef5Var2.getValue();
                    boolean zM6074h2 = k93Var6.m6074h(u73Var);
                    Object objM6051Q3 = k93Var6.m6051Q();
                    if (zM6074h2 || objM6051Q3 == c0769up) {
                        w52 w52Var2 = new w52(1, u73Var, u73.class, "chooseRecommendationFeedback", "chooseRecommendationFeedback(Lcom/skiy/lane/data/model/RecommendationFeedbackValue;)V", 0, (byte) 8);
                        k93Var6.m6083l0(w52Var2);
                        objM6051Q3 = w52Var2;
                    }
                    y73 y73Var = (y73) ((x83) objM6051Q3);
                    boolean zM6074h3 = k93Var6.m6074h(u73Var);
                    Object objM6051Q4 = k93Var6.m6051Q();
                    if (zM6074h3 || objM6051Q4 == c0769up) {
                        e03 e03Var = new e03(0, u73Var, u73.class, "resetRecommendationFeedback", "resetRecommendationFeedback()V", 0, (byte) 2);
                        k93Var6.m6083l0(e03Var);
                        objM6051Q4 = e03Var;
                    }
                    w73 w73Var = (w73) ((x83) objM6051Q4);
                    boolean zM6074h4 = k93Var6.m6074h(u73Var);
                    Object objM6051Q5 = k93Var6.m6051Q();
                    if (zM6074h4 || objM6051Q5 == c0769up) {
                        e03 e03Var2 = new e03(0, u73Var, u73.class, "retryRecommendationFeedback", "retryRecommendationFeedback()V", 0, (byte) 3);
                        k93Var6.m6083l0(e03Var2);
                        objM6051Q5 = e03Var2;
                    }
                    w73 w73Var2 = (w73) ((x83) objM6051Q5);
                    boolean zM6074h5 = k93Var6.m6074h(u73Var);
                    Object objM6051Q6 = k93Var6.m6051Q();
                    if (zM6074h5 || objM6051Q6 == c0769up) {
                        e03 e03Var3 = new e03(0, u73Var, u73.class, "closeRecommendationFeedback", "closeRecommendationFeedback()V", 0, (byte) 4);
                        k93Var6.m6083l0(e03Var3);
                        objM6051Q6 = e03Var3;
                    }
                    jh7.m5705c(lh7Var, y73Var, w73Var, w73Var2, (w73) ((x83) objM6051Q6), null, k93Var6, 0);
                } else {
                    k93Var6.m6056W();
                }
                return dc9Var;
            case 25:
                pr3 pr3Var = (pr3) obj4;
                String str4 = (String) obj3;
                k93 k93Var7 = (k93) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (k93Var7.m6053T(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    lq3.m6935a(pr3Var, str4, ob8.m7970n(lb5Var, 17.0f), bc1.f2451e, k93Var7, 3456, 0);
                } else {
                    k93Var7.m6056W();
                }
                return dc9Var;
            case 26:
                i73 i73Var = (i73) obj4;
                String str5 = (String) obj3;
                k93 k93Var8 = (k93) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (k93Var8.m6053T(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    yy4.m12750c(3072, i73Var.f13949m, k93Var8, ob8.m7970n(lb5Var, 17.0f), str5, i73Var.f13941e);
                } else {
                    k93Var8.m6056W();
                }
                return dc9Var;
            case 27:
                xl7 xl7Var = (xl7) obj4;
                jc8 jc8Var = (jc8) obj3;
                int iIntValue10 = ((Integer) obj).intValue();
                if (obj2 instanceof bi1) {
                    xl7Var.f40562f.m6248b((bi1) obj2);
                } else if (!(obj2 instanceof zq7)) {
                    if (obj2 instanceof o93) {
                        C0863x8.m11944T(jc8Var, iIntValue10, obj2);
                        xl7Var.m12237e((o93) obj2);
                    } else if (obj2 instanceof hj7) {
                        C0863x8.m11944T(jc8Var, iIntValue10, obj2);
                        ((hj7) obj2).m4576c();
                    }
                }
                return dc9Var;
            case 28:
                ((Integer) obj2).getClass();
                ht3.m4706a((it3) obj4, (jg8) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            default:
                ((Integer) obj2).getClass();
                kv3.m6401b((jv3) obj4, (jg8) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
        }
    }

    public /* synthetic */ C0090cd(Object obj, Object obj2, int i, byte b) {
        this.f4081i = b;
        this.f4082j = obj;
        this.f4083k = obj2;
    }

    public /* synthetic */ C0090cd(Object obj, List list, int i, byte b) {
        this.f4081i = b;
        this.f4083k = obj;
        this.f4082j = list;
    }
}
