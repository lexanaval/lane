package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fo0 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9689i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f9690j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9691k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f9692l;

    public /* synthetic */ fo0(Object obj, Object obj2, Object obj3, byte b) {
        this.f9689i = b;
        this.f9690j = obj;
        this.f9691k = obj2;
        this.f9692l = obj3;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f9689i;
        byte b2 = 12;
        C0769up c0769up = ti1.f33974a;
        int i = 4;
        dc9 dc9Var = dc9.f5870a;
        byte b3 = 2;
        Object obj5 = this.f9692l;
        Object obj6 = this.f9691k;
        Object obj7 = this.f9690j;
        switch (b) {
            case 0:
                w73 w73Var = (w73) obj7;
                w73 w73Var2 = (w73) obj6;
                w73 w73Var3 = (w73) obj5;
                ob5 ob5Var = (ob5) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                k93 k93Var = (k93) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ob5Var.getClass();
                int i2 = (iIntValue & 6) == 0 ? (k93Var.m6070f(ob5Var) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i2 |= k93Var.m6072g(zBooleanValue) ? 32 : 16;
                }
                if (!k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    k93Var.m6056W();
                } else {
                    ho0.m4629b(w73Var, w73Var2, w73Var3, zBooleanValue, ob5Var, k93Var, ((i2 << 6) & 7168) | ((i2 << 12) & 57344));
                }
                break;
            case 1:
                yi4 yi4Var = (yi4) obj7;
                bp0 bp0Var = (bp0) obj6;
                y73 y73Var = (y73) obj5;
                gb2 gb2Var = (gb2) obj;
                gb2 gb2Var2 = (gb2) obj2;
                k93 k93Var2 = (k93) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                int i3 = (iIntValue2 & 6) == 0 ? iIntValue2 | (k93Var2.m6064c(gb2Var.f10801i) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i3 |= k93Var2.m6064c(gb2Var2.f10801i) ? 32 : 16;
                }
                if (!k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
                    k93Var2.m6056W();
                } else {
                    ob5 ob5VarM2477S = ds7.m2477S(ob8.m7960d(lb5.f19503i, 1.0f), "badge_guide_list");
                    iw5 iw5VarM7566p = ni0.m7566p(0.0f, gb2Var.f10801i, 0.0f, gb2Var2.f10801i, 5);
                    boolean zM6074h = k93Var2.m6074h(bp0Var) | k93Var2.m6070f(y73Var);
                    Object objM6051Q = k93Var2.m6051Q();
                    if (zM6074h || objM6051Q == c0769up) {
                        objM6051Q = new C0483n(bp0Var, y73Var, b2);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    zl5.m13026e(ob5VarM2477S, yi4Var, iw5VarM7566p, null, null, null, false, null, (y73) objM6051Q, k93Var2, 6, 504);
                }
                break;
            case 2:
                xi5 xi5Var = (xi5) obj7;
                ef5 ef5Var = (ef5) obj6;
                gb2 gb2Var3 = (gb2) obj5;
                k93 k93Var3 = (k93) obj3;
                ((Integer) obj4).getClass();
                ((C0143ds) obj).getClass();
                ((bi5) obj2).getClass();
                boolean zM6074h2 = k93Var3.m6074h(xi5Var);
                Object objM6051Q2 = k93Var3.m6051Q();
                if (zM6074h2 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new cx4(xi5Var, b3);
                    k93Var3.m6083l0(objM6051Q2);
                }
                w73 w73Var4 = (w73) objM6051Q2;
                boolean zM6070f = k93Var3.m6070f(ef5Var);
                Object objM6051Q3 = k93Var3.m6051Q();
                if (zM6070f || objM6051Q3 == c0769up) {
                    objM6051Q3 = new lh4(ef5Var, (byte) 21);
                    k93Var3.m6083l0(objM6051Q3);
                }
                y95.m12539q(w73Var4, (w73) objM6051Q3, gb2Var3.f10801i, null, null, null, null, k93Var3, 0);
                break;
            default:
                z57 z57Var = (z57) obj7;
                n57 n57Var = (n57) obj6;
                ef5 ef5Var2 = (ef5) obj5;
                int iIntValue3 = ((Integer) obj).intValue();
                ob5 ob5Var2 = (ob5) obj2;
                k93 k93Var4 = (k93) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ob5Var2.getClass();
                int i4 = (iIntValue4 & 6) == 0 ? (k93Var4.m6066d(iIntValue3) ? (byte) 4 : (byte) 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i4 |= k93Var4.m6070f(ob5Var2) ? 32 : 16;
                }
                if (!k93Var4.m6053T(i4 & 1, (i4 & 147) != 146)) {
                    k93Var4.m6056W();
                } else {
                    List list = x57.f39773e;
                    if (iIntValue3 >= list.size()) {
                        k93Var4.m6065c0(933979969);
                        boolean zM6074h3 = k93Var4.m6074h(z57Var) | k93Var4.m6074h(n57Var);
                        Object objM6051Q4 = k93Var4.m6051Q();
                        if (zM6074h3 || objM6051Q4 == c0769up) {
                            objM6051Q4 = new qw4((Object) z57Var, (Object) n57Var, (Object) ef5Var2, (byte) 18);
                            k93Var4.m6083l0(objM6051Q4);
                        }
                        w73 w73Var5 = (w73) objM6051Q4;
                        ob5 ob5VarM2477S2 = ds7.m2477S(ob5Var2, "frame_custom_gradient");
                        Object objM6051Q5 = k93Var4.m6051Q();
                        if (objM6051Q5 == c0769up) {
                            objM6051Q5 = new yy6((byte) 25);
                            k93Var4.m6083l0(objM6051Q5);
                        }
                        qp4.m8843b(w73Var5, kg3.m6292o(e38.m2744b(ob5VarM2477S2, false, (y73) objM6051Q5), 1.0f, bc1.m1005c(0.1f, bc1.f2451e), ot7.f26218a), false, null, null, zl5.f43546g, k93Var4, 196608, 28);
                        k93Var4.m6090p(false);
                    } else {
                        k93Var4.m6065c0(933726761);
                        x57.m11890l(z57Var, new ch0(eh0.f7672m, (List) list.get(iIntValue3), i), ec4.m2880a((dl8) bk8.f2883q.getValue(), new Object[]{Integer.valueOf(iIntValue3 + 1)}, k93Var4), n57Var, ob5Var2, k93Var4, z57.f42930u | 64 | ((i4 << 9) & 57344));
                        k93Var4.m6090p(false);
                    }
                }
                break;
        }
        return dc9Var;
    }
}
