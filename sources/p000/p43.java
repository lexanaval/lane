package p000;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p43 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26802i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f26803j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f26804k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y73 f26805l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f26806m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f26807n;

    public p43(List list, Map map, boolean z, Set set, y73 y73Var) {
        this.f26803j = list;
        this.f26806m = map;
        this.f26804k = z;
        this.f26807n = set;
        this.f26805l = y73Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        k93 k93Var;
        byte b = this.f26802i;
        dc9 dc9Var = dc9.f5870a;
        C0769up c0769up = ti1.f33974a;
        Object obj5 = this.f26807n;
        Object obj6 = this.f26806m;
        boolean z = this.f26804k;
        List list = this.f26803j;
        y73 y73Var = this.f26805l;
        switch (b) {
            case 0:
                pg4 pg4Var = (pg4) obj;
                int iIntValue = ((Number) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? iIntValue2 | (k93Var2.m6070f(pg4Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= k93Var2.m6066d(iIntValue) ? 32 : 16;
                }
                if (!k93Var2.m6053T(i & 1, (i & 147) != 146)) {
                    k93Var2.m6056W();
                } else {
                    c43 c43Var = (c43) list.get(iIntValue);
                    k93Var2.m6065c0(-371342140);
                    v27 v27Var = (v27) ((Map) obj6).get(c43Var.f3686a);
                    if (v27Var == null) {
                        k93Var2.m6065c0(-371317156);
                        k93Var2.m6090p(false);
                        k93Var = k93Var2;
                    } else {
                        k93Var2.m6065c0(-371317155);
                        boolean z2 = z && ((Set) obj5).contains(c43Var.f3686a);
                        boolean zM6070f = k93Var2.m6070f(y73Var) | k93Var2.m6074h(c43Var);
                        Object objM6051Q = k93Var2.m6051Q();
                        if (zM6070f || objM6051Q == c0769up) {
                            objM6051Q = new o43(y73Var, c43Var, (byte) 0);
                            k93Var2.m6083l0(objM6051Q);
                        }
                        hz0.m4756N(c43Var, v27Var, z2, (w73) objM6051Q, k93Var2, 0);
                        k93Var = k93Var2;
                        k93Var.m6090p(false);
                    }
                    k93Var.m6090p(false);
                }
                break;
            default:
                pg4 pg4Var2 = (pg4) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                k93 k93Var3 = (k93) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? iIntValue4 | (k93Var3.m6070f(pg4Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= k93Var3.m6066d(iIntValue3) ? 32 : 16;
                }
                if (!k93Var3.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    k93Var3.m6056W();
                } else {
                    yp0 yp0Var = (yp0) list.get(iIntValue3);
                    k93Var3.m6065c0(-101789768);
                    cj0 cj0Var = yp0Var.f42176b.f25983k;
                    Integer num = cj0Var.f4383f;
                    Integer num2 = cj0Var.f4384g;
                    ob5 ob5VarM7964h = ob8.m7964h(ob8.m7974r(lb5.f19503i, ((num == null || num2 == null || num2.intValue() <= 0) ? 1.0f : nv4.m7751j(cj0Var.f4383f.intValue() / num2.intValue(), 0.8f, 1.85f)) * 104.0f), 104.0f);
                    boolean z3 = z && ((Boolean) ((ef5) obj6).getValue()).booleanValue() && !((Boolean) ((ef5) obj5).getValue()).booleanValue();
                    boolean zM6070f2 = k93Var3.m6070f(y73Var) | k93Var3.m6074h(yp0Var);
                    Object objM6051Q2 = k93Var3.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new k67(y73Var, yp0Var, (byte) 1);
                        k93Var3.m6083l0(objM6051Q2);
                    }
                    o67.m7806d(yp0Var, ob5VarM7964h, z3, (w73) objM6051Q2, k93Var3, 0, 0);
                    k93Var3.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }

    public p43(List list, boolean z, y73 y73Var, ef5 ef5Var, ef5 ef5Var2) {
        this.f26803j = list;
        this.f26804k = z;
        this.f26805l = y73Var;
        this.f26806m = ef5Var;
        this.f26807n = ef5Var2;
    }
}
