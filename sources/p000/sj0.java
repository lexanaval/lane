package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sj0 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32422i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f32423j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f32424k;

    public /* synthetic */ sj0(Object obj, Object obj2, byte b) {
        this.f32422i = b;
        this.f32423j = obj;
        this.f32424k = obj2;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.f32422i;
        lb5 lb5Var = lb5.f19503i;
        C0769up c0769up = ti1.f33974a;
        boolean z = true;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = this.f32424k;
        Object obj6 = this.f32423j;
        switch (b) {
            case 0:
                w73 w73Var = (w73) obj6;
                w73 w73Var2 = (w73) obj5;
                ob5 ob5Var = (ob5) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                k93 k93Var = (k93) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ob5Var.getClass();
                if ((iIntValue & 6) == 0) {
                    i = iIntValue | (k93Var.m6070f(ob5Var) ? 4 : 2);
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= k93Var.m6072g(zBooleanValue) ? 32 : 16;
                }
                int i3 = i;
                if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
                    yj0.m12654a(w73Var, w73Var2, zBooleanValue, ob5Var, k93Var, ((i3 << 3) & 896) | ((i3 << 9) & 7168));
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                yi4 yi4Var = (yi4) obj6;
                y73 y73Var = (y73) obj5;
                gb2 gb2Var = (gb2) obj;
                gb2 gb2Var2 = (gb2) obj2;
                k93 k93Var2 = (k93) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i2 = iIntValue2 | (k93Var2.m6064c(gb2Var.f10801i) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= k93Var2.m6064c(gb2Var2.f10801i) ? 32 : 16;
                }
                if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    lx5 lx5VarM4698b = hr3.m4698b((ae2) ud2.f35459a.getValue(), k93Var2, 0);
                    ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 352.0f);
                    Object objM6051Q = k93Var2.m6051Q();
                    if (objM6051Q == c0769up) {
                        objM6051Q = new x50((byte) 29);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM12788B = z14.m12788B(ob5VarM7964h, (y73) objM6051Q);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        objM6051Q2 = new op0((byte) 0);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    vv6.m11118d(lx5VarM4698b, null, ld0.m6765r(ob5VarM12788B, (y73) objM6051Q2), null, tm1.f34371a, 0.0f, null, k93Var2, 24632, 104);
                    ob5 ob5VarM2477S = ds7.m2477S(ob8.m7960d(lb5Var, 1.0f), "badge_guide_list");
                    iw5 iw5VarM7566p = ni0.m7566p(0.0f, gb2Var.f10801i, 0.0f, gb2Var2.f10801i, 5);
                    boolean zM6070f = k93Var2.m6070f(y73Var);
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (zM6070f || objM6051Q3 == c0769up) {
                        objM6051Q3 = new C0534od(y73Var, (byte) 4);
                        k93Var2.m6083l0(objM6051Q3);
                    }
                    zl5.m13026e(ob5VarM2477S, yi4Var, iw5VarM7566p, null, null, null, false, null, (y73) objM6051Q3, k93Var2, 6, 504);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                uz4 uz4Var = (uz4) obj6;
                List list = (List) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                String str = (String) obj3;
                List list2 = (List) obj4;
                list.getClass();
                str.getClass();
                list2.getClass();
                uz4Var.m10845y(new C0290hr(list2, uz4Var, list, iIntValue3, str, (rh7) obj5));
                return dc9Var;
            case 3:
                ef5 ef5Var = (ef5) obj6;
                ef5 ef5Var2 = (ef5) obj5;
                zc6 zc6Var = (zc6) obj2;
                k93 k93Var3 = (k93) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((C0143ds) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= (iIntValue4 & 64) == 0 ? k93Var3.m6070f(zc6Var) : k93Var3.m6074h(zc6Var) ? 32 : 16;
                }
                if (!k93Var3.m6053T(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    k93Var3.m6056W();
                } else if (zc6Var != null) {
                    k93Var3.m6065c0(-919164353);
                    boolean zEquals = zc6Var.f43151a.equals((String) ef5Var.getValue());
                    if ((iIntValue4 & 112) != 32 && ((iIntValue4 & 64) == 0 || !k93Var3.m6074h(zc6Var))) {
                        z = false;
                    }
                    boolean zM6070f2 = z | k93Var3.m6070f(ef5Var) | k93Var3.m6070f(ef5Var2);
                    Object objM6051Q4 = k93Var3.m6051Q();
                    if (zM6070f2 || objM6051Q4 == c0769up) {
                        objM6051Q4 = new qw4((byte) 8, ef5Var, zc6Var, ef5Var2);
                        k93Var3.m6083l0(objM6051Q4);
                    }
                    bv4.m1334b(zc6Var, zEquals, (w73) objM6051Q4, k93Var3, j39.f15649n | ((iIntValue4 >> 3) & 14));
                    k93Var3.m6090p(false);
                } else {
                    k93Var3.m6065c0(-918946206);
                    k93Var3.m6090p(false);
                }
                return dc9Var;
            default:
                vw3 vw3Var = (vw3) obj6;
                it7 it7Var = (it7) obj5;
                Boolean bool = (Boolean) obj2;
                k93 k93Var4 = (k93) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((C0143ds) obj).getClass();
                if ((iIntValue5 & 48) == 0) {
                    iIntValue5 |= k93Var4.m6070f(bool) ? 32 : 16;
                }
                if (!k93Var4.m6053T(iIntValue5 & 1, (iIntValue5 & 145) != 144)) {
                    k93Var4.m6056W();
                } else if (bool == null) {
                    k93Var4.m6065c0(-1368919400);
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l = k93Var4.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, ob5VarM7960d);
                    ni1.f23866d.getClass();
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(te4.f33812a0);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var4, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var4, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var4, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var4);
                    tt4.m10372G(fv7.f10073D, k93Var4, ob5VarM11941P);
                    vv6.m11118d(hr3.m4698b((ae2) ud2.f35480v.getValue(), k93Var4, 0), null, null, null, null, 0.0f, null, k93Var4, 56, 124);
                    k93Var4.m6090p(true);
                    k93Var4.m6090p(false);
                } else if (bool.equals(Boolean.TRUE)) {
                    k93Var4.m6065c0(513525334);
                    xi5 xi5VarM12261A = xo4.m12261A(new tj5[0], k93Var4);
                    tv4 tv4Var = tv4.INSTANCE;
                    boolean zM6074h = k93Var4.m6074h(vw3Var);
                    Object objM6051Q5 = k93Var4.m6051Q();
                    if (zM6074h || objM6051Q5 == c0769up) {
                        objM6051Q5 = new j17(vw3Var, (byte) 13);
                        k93Var4.m6083l0(objM6051Q5);
                    }
                    cp4.m2021d(xi5VarM12261A, tv4Var, null, null, null, null, null, null, null, (y73) objM6051Q5, k93Var4, 48, 2044);
                    k93Var4.m6090p(false);
                } else {
                    if (!bool.equals(Boolean.FALSE)) {
                        throw tc5.m10163f(-1368920147, k93Var4, false);
                    }
                    k93Var4.m6065c0(513808178);
                    xi5 xi5VarM12261A2 = xo4.m12261A(new tj5[0], k93Var4);
                    vb0 vb0Var = vb0.INSTANCE;
                    boolean zM6074h2 = k93Var4.m6074h(xi5VarM12261A2) | k93Var4.m6074h(it7Var);
                    Object objM6051Q6 = k93Var4.m6051Q();
                    if (zM6074h2 || objM6051Q6 == c0769up) {
                        objM6051Q6 = new eg6(xi5VarM12261A2, it7Var, (byte) 28);
                        k93Var4.m6083l0(objM6051Q6);
                    }
                    cp4.m2021d(xi5VarM12261A2, vb0Var, null, null, null, null, null, null, null, (y73) objM6051Q6, k93Var4, 48, 2044);
                    k93Var4.m6090p(false);
                }
                return dc9Var;
        }
    }
}
