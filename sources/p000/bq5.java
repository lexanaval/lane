package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bq5 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3124i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f3125j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ List f3126k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f3127l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f3128m;

    public /* synthetic */ bq5(List list, Object obj, boolean z, Object obj2, byte b) {
        this.f3124i = b;
        this.f3126k = list;
        this.f3127l = obj;
        this.f3125j = z;
        this.f3128m = obj2;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f3124i;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = this.f3127l;
        List list = this.f3126k;
        Object obj6 = this.f3128m;
        switch (b) {
            case 0:
                pg4 pg4Var = (pg4) obj;
                int iIntValue = ((Number) obj2).intValue();
                k93 k93Var = (k93) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? (k93Var.m6070f(pg4Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= k93Var.m6066d(iIntValue) ? 32 : 16;
                }
                if (!k93Var.m6053T(i & 1, (i & 147) != 146)) {
                    k93Var.m6056W();
                } else {
                    j39 j39Var = (j39) list.get(iIntValue);
                    k93Var.m6065c0(-807278283);
                    jp8.m5824a(j39Var, null, e72.m2831y(1582597245, new aq5(j39Var, (lh6) obj5, this.f3125j, (y73) obj6), k93Var), k93Var, j39.f15649n | 384, 2);
                    k93Var.m6090p(false);
                }
                break;
            default:
                pg4 pg4Var2 = (pg4) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                oi7 oi7Var = (oi7) obj6;
                int i2 = (iIntValue4 & 6) == 0 ? (k93Var2.m6070f(pg4Var2) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= k93Var2.m6066d(iIntValue3) ? 32 : 16;
                }
                if (!k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    k93Var2.m6056W();
                } else {
                    ei7 ei7Var = (ei7) ((ArrayList) list).get(iIntValue3);
                    k93Var2.m6065c0(-1807374857);
                    ob5 ob5VarM7531R = ni0.m7531R(lb5.f19503i, 20.0f, 0.0f, 2);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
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
                    String str = ei7Var.f7784b;
                    boolean zContains = ((ni7) obj5).f23888d.f4369b.contains(ei7Var.f7783a);
                    boolean zM6070f = k93Var2.m6070f(oi7Var) | k93Var2.m6074h(ei7Var);
                    Object objM6051Q = k93Var2.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new m67(oi7Var, ei7Var, (byte) 5);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ji7.m5714a(str, zContains, this.f3125j, (y73) objM6051Q, k93Var2, 0);
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
