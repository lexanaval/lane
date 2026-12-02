package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f47 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8801i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f8802j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f8803k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f8804l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f8805m;

    public /* synthetic */ f47(jf5 jf5Var, n19 n19Var, q19 q19Var, w73 w73Var) {
        this.f8801i = (byte) 8;
        this.f8802j = jf5Var;
        this.f8803k = n19Var;
        this.f8805m = q19Var;
        this.f8804l = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        zm7 zm7Var;
        k93 k93Var;
        byte b = this.f8801i;
        C0769up c0769up = ti1.f33974a;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f8804l;
        Object obj4 = this.f8805m;
        Object obj5 = this.f8803k;
        Object obj6 = this.f8802j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                i47.m4869a((z37) obj6, (ArrayList) obj5, (w73) obj3, (y73) obj4, (k93) obj, i15.m4828F(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                x57.m11888j((wg0) obj6, (n57) obj5, (ob5) obj3, (ob5) obj4, (k93) obj, i15.m4828F(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                s05.m9506e((w73) obj3, (ob5) obj6, (w73) obj5, (w73) obj4, (k93) obj, i15.m4828F(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                i15.m4834d((w73) obj3, (b87) obj6, (gs1) obj5, (w73) obj4, (k93) obj, i15.m4828F(1));
                break;
            case 4:
                y77 y77Var = (y77) obj6;
                o77 o77Var = (o77) obj5;
                ob5 ob5Var = (ob5) obj3;
                jy7 jy7Var = (jy7) obj4;
                k93 k93Var2 = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    u77.m10652c(y77Var, o77Var, ob5Var, jy7Var, k93Var2, y77.f41458v);
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                zm7 zm7Var2 = (zm7) obj6;
                w73 w73Var = (w73) obj3;
                ef5 ef5Var = (ef5) obj5;
                ef5 ef5Var2 = (ef5) obj4;
                k93 k93Var3 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var3.m6056W();
                } else {
                    xm7 xm7Var = (xm7) ef5Var.getValue();
                    lh6 lh6Var = (lh6) ef5Var2.getValue();
                    boolean zM6074h = k93Var3.m6074h(zm7Var2);
                    Object objM6051Q = k93Var3.m6051Q();
                    if (zM6074h || objM6051Q == c0769up) {
                        zm7Var = zm7Var2;
                        zh6 zh6Var = new zh6(2, zm7Var, zm7.class, "move", "move(Ljava/lang/String;I)V", 0, (byte) 24);
                        k93Var3.m6083l0(zh6Var);
                        objM6051Q = zh6Var;
                    } else {
                        zm7Var = zm7Var2;
                    }
                    w83 w83Var = (x83) objM6051Q;
                    boolean zM6074h2 = k93Var3.m6074h(zm7Var);
                    Object objM6051Q2 = k93Var3.m6051Q();
                    if (zM6074h2 || objM6051Q2 == c0769up) {
                        tz6 tz6Var = new tz6(1, zm7Var, zm7.class, "remove", "remove(Ljava/lang/String;)V", 0, (byte) 16);
                        k93Var3.m6083l0(tz6Var);
                        objM6051Q2 = tz6Var;
                    }
                    w83 w83Var2 = (x83) objM6051Q2;
                    boolean zM6074h3 = k93Var3.m6074h(zm7Var);
                    Object objM6051Q3 = k93Var3.m6051Q();
                    if (zM6074h3 || objM6051Q3 == c0769up) {
                        v57 v57Var = new v57(0, zm7Var, zm7.class, "loadMore", "loadMore()V", 0, (byte) 27);
                        k93Var3.m6083l0(v57Var);
                        objM6051Q3 = v57Var;
                    }
                    w83 w83Var3 = (x83) objM6051Q3;
                    boolean zM6074h4 = k93Var3.m6074h(zm7Var);
                    Object objM6051Q4 = k93Var3.m6051Q();
                    if (zM6074h4 || objM6051Q4 == c0769up) {
                        v57 v57Var2 = new v57(0, zm7Var, zm7.class, "retry", "retry()V", 0, (byte) 28);
                        k93Var3.m6083l0(v57Var2);
                        objM6051Q4 = v57Var2;
                    }
                    w83 w83Var4 = (x83) objM6051Q4;
                    boolean zM6074h5 = k93Var3.m6074h(zm7Var);
                    Object objM6051Q5 = k93Var3.m6051Q();
                    if (zM6074h5 || objM6051Q5 == c0769up) {
                        k93Var = k93Var3;
                        v57 v57Var3 = new v57(0, zm7Var, zm7.class, "save", "save()V", 0, (byte) 29);
                        k93Var.m6083l0(v57Var3);
                        objM6051Q5 = v57Var3;
                    } else {
                        k93Var = k93Var3;
                    }
                    um7.m10767c(xm7Var, (m83) w83Var, (y73) w83Var2, (w73) w83Var3, (w73) w83Var4, (w73) ((x83) objM6051Q5), w73Var, null, lh6Var, k93Var, xm7.f40609n);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                EnumC0218ft enumC0218ft = (EnumC0218ft) obj6;
                ef5 ef5Var3 = (ef5) obj5;
                vw3 vw3Var = (vw3) obj3;
                it7 it7Var = (it7) obj4;
                k93 k93Var4 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!k93Var4.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    k93Var4.m6056W();
                } else {
                    Boolean bool = (Boolean) ef5Var3.getValue();
                    ob5 ob5VarM11969p = C0863x8.m11969p(cp4.m2017X(ob8.m7960d(lb5Var, 1.0f), 0.0f), jo7.m5801h(4279308561L), e65.f7205r);
                    boolean zM6066d = k93Var4.m6066d(enumC0218ft.ordinal());
                    Object objM6051Q6 = k93Var4.m6051Q();
                    if (zM6066d || objM6051Q6 == c0769up) {
                        objM6051Q6 = new C0889xy(enumC0218ft, (byte) 6);
                        k93Var4.m6083l0(objM6051Q6);
                    }
                    iz1.m5355b(bool, ob5VarM11969p, (y73) objM6051Q6, null, "root_navigation_transition", null, e72.m2831y(-2030472502, new sj0(vw3Var, it7Var, (byte) 4), k93Var4), k93Var4, 1597488, 40);
                }
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ef5 ef5Var4 = (ef5) obj6;
                cu8 cu8Var = (cu8) obj5;
                iw5 iw5Var = (iw5) obj3;
                bh1 bh1Var = (bh1) obj4;
                k93 k93Var5 = (k93) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!k93Var5.m6053T(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    k93Var5.m6056W();
                } else {
                    ob5 ob5VarM11837F = C0860x5.m11837F(lb5Var, "Container");
                    wt8 wt8Var = new wt8(ef5Var4, ef5.class, "value", "getValue()Ljava/lang/Object;", 0);
                    vz4.m11201o(cu8Var);
                    ob5 ob5VarM6766s = ld0.m6766s(ob5VarM11837F, new kf3(wt8Var, iw5Var, fv7.f10117v, (byte) 22));
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, true);
                    int iHashCode = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l = k93Var5.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var5, ob5VarM6766s);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(te4.f33812a0);
                    } else {
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var5, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var5, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var5, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var5);
                    tt4.m10372G(fv7.f10073D, k93Var5, ob5VarM11941P);
                    ml1.m7230r(0, bh1Var, k93Var5, true);
                }
                break;
            default:
                jf5 jf5Var = (jf5) obj6;
                n19 n19Var = (n19) obj5;
                q19 q19Var = (q19) obj4;
                w73 w73Var2 = (w73) obj3;
                k93 k93Var6 = (k93) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!k93Var6.m6053T(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    k93Var6.m6056W();
                } else {
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    tp2 tp2VarM8099d = op2.m8099d(x11.m11780Q(220, 0, null, 6), 2);
                    k99 k99VarM11780Q = x11.m11780Q(280, 0, null, 6);
                    Object objM6051Q7 = k93Var6.m6051Q();
                    if (objM6051Q7 == c0769up) {
                        objM6051Q7 = new nw8((byte) 10);
                        k93Var6.m6083l0(objM6051Q7);
                    }
                    tp2 tp2VarM10355a = tp2VarM8099d.m10355a(op2.m8103h(k99VarM11780Q, (y73) objM6051Q7));
                    ks2 ks2VarM8100e = op2.m8100e(x11.m11780Q(180, 0, null, 6), 2);
                    k99 k99VarM11780Q2 = x11.m11780Q(220, 0, null, 6);
                    Object objM6051Q8 = k93Var6.m6051Q();
                    if (objM6051Q8 == c0769up) {
                        objM6051Q8 = new nw8((byte) 11);
                        k93Var6.m6083l0(objM6051Q8);
                    }
                    hz0.m4749I(jf5Var, ob5VarM7960d, tp2VarM10355a, ks2VarM8100e.m6384a(op2.m8105j(k99VarM11780Q2, (y73) objM6051Q8)), null, e72.m2831y(-1888101210, new e47(n19Var, q19Var, w73Var2, (byte) 4), k93Var6), k93Var6, 200112, 16);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ f47(w73 w73Var, Object obj, Object obj2, w73 w73Var2, int i, byte b) {
        this.f8801i = b;
        this.f8804l = w73Var;
        this.f8802j = obj;
        this.f8803k = obj2;
        this.f8805m = w73Var2;
    }

    public /* synthetic */ f47(zm7 zm7Var, w73 w73Var, ef5 ef5Var, ef5 ef5Var2) {
        this.f8801i = (byte) 5;
        this.f8802j = zm7Var;
        this.f8804l = w73Var;
        this.f8803k = ef5Var;
        this.f8805m = ef5Var2;
    }

    public /* synthetic */ f47(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f8801i = b;
        this.f8802j = obj;
        this.f8803k = obj2;
        this.f8804l = obj3;
        this.f8805m = obj4;
    }

    public /* synthetic */ f47(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.f8801i = b;
        this.f8802j = obj;
        this.f8803k = obj2;
        this.f8804l = obj3;
        this.f8805m = obj4;
    }
}
