package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ei3 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7741i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f7742j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f7743k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f7744l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ w73 f7745m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f7746n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f7747o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f7748p;

    public /* synthetic */ ei3(yi3 yi3Var, String str, yj3 yj3Var, y73 y73Var, boolean z, tj3 tj3Var, w73 w73Var) {
        this.f7746n = yi3Var;
        this.f7744l = str;
        this.f7747o = yj3Var;
        this.f7742j = y73Var;
        this.f7743k = z;
        this.f7748p = tj3Var;
        this.f7745m = w73Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f7741i;
        dc9 dc9Var = dc9.f5870a;
        C0769up c0769up = ti1.f33974a;
        lb5 lb5Var = lb5.f19503i;
        Object obj4 = this.f7748p;
        Object obj5 = this.f7747o;
        Object obj6 = this.f7746n;
        switch (b) {
            case 0:
                yi3 yi3Var = (yi3) obj6;
                yj3 yj3Var = (yj3) obj5;
                tj3 tj3Var = (tj3) obj4;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else {
                    qh3 qh3Var = yi3Var.f41909a.f16242g;
                    qh3Var.getClass();
                    jh3 jh3Var = yi3Var.f41909a;
                    boolean z = yj3Var.f41960a != null;
                    boolean z2 = yj3Var.f41962c && z14.m12812k(yj3Var.f41961b, qh3Var.f28814g.f43446b);
                    y73 y73Var = this.f7742j;
                    boolean zM6070f = k93Var.m6070f(y73Var) | k93Var.m6074h(qh3Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new ee1(y73Var, qh3Var, (byte) 21);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 26.0f, 24.0f, 26.0f, 0.0f, 8);
                    ih3 ih3Var = jh3.Companion;
                    tj3 tj3Var2 = tj3.f34045d;
                    yh3.m12636a(jh3Var, this.f7744l, z, z2, (w73) objM6051Q, ob5VarM7533T, this.f7743k, tj3Var, this.f7745m, k93Var, 16777216);
                }
                break;
            default:
                yi4 yi4Var = (yi4) obj6;
                List list = (List) obj5;
                bz0 bz0Var = (bz0) obj4;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    ob5 ob5VarM5470z = j15.m5470z(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 0.0f, 620.0f, 1));
                    iw5 iw5VarM7566p = ni0.m7566p(24.0f, 0.0f, 24.0f, 24.0f, 2);
                    C0964zz c0964zz = new C0964zz(12.0f, true, new fr2((byte) 3));
                    boolean zM6074h = k93Var2.m6074h(list) | k93Var2.m6070f(bz0Var);
                    y73 y73Var2 = this.f7742j;
                    boolean zM6070f2 = zM6074h | k93Var2.m6070f(y73Var2);
                    boolean z3 = this.f7743k;
                    boolean zM6072g = zM6070f2 | k93Var2.m6072g(z3);
                    String str = this.f7744l;
                    boolean zM6070f3 = zM6072g | k93Var2.m6070f(str);
                    w73 w73Var = this.f7745m;
                    boolean zM6070f4 = zM6070f3 | k93Var2.m6070f(w73Var);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (zM6070f4 || objM6051Q2 == c0769up) {
                        co1 co1Var = new co1(list, z3, str, bz0Var, y73Var2, w73Var, (byte) 2);
                        k93Var2.m6083l0(co1Var);
                        objM6051Q2 = co1Var;
                    }
                    zl5.m13026e(ob5VarM5470z, yi4Var, iw5VarM7566p, c0964zz, null, null, false, null, (y73) objM6051Q2, k93Var2, 24960, 488);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ ei3(yi4 yi4Var, List list, bz0 bz0Var, y73 y73Var, boolean z, String str, w73 w73Var) {
        this.f7746n = yi4Var;
        this.f7747o = list;
        this.f7748p = bz0Var;
        this.f7742j = y73Var;
        this.f7743k = z;
        this.f7744l = str;
        this.f7745m = w73Var;
    }
}
