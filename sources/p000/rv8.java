package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rv8 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31221i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f31222j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f31223k;

    public /* synthetic */ rv8(Object obj, i83 i83Var, int i, byte b) {
        this.f31221i = b;
        this.f31222j = obj;
        this.f31223k = i83Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f31221i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f31223k;
        Object obj4 = this.f31222j;
        switch (b) {
            case 0:
                pv8 pv8Var = (pv8) obj4;
                sr8 sr8Var = (sr8) obj;
                Context context = (Context) obj2;
                boolean zM8548m = pv8Var.m8548m();
                p79 p79Var = pv8Var.f27965a;
                b56.m916a(sr8Var, context, zM8548m, p79Var.m8327d().f37527k, new dx8(p79Var.m8327d().f37528l), pv8Var.f27970f, new iv7(pv8Var, (zo1) obj3, context, (byte) 9));
                break;
            case 1:
                ((Integer) obj2).getClass();
                pw8.m8564a((lx8) obj4, (bh1) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 2:
                ef5 ef5Var = (ef5) obj4;
                bh1 bh1Var = (bh1) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    Object objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = new v26(ef5Var, (byte) 28);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM2470L = ds7.m2470L(lb5.f19503i, (y73) objM6051Q);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2470L);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    ml1.m7230r(0, bh1Var, k93Var, true);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((d65) obj4).mo803i((bh1) obj3, (k93) obj, i15.m4828F(7));
                break;
            default:
                ((Integer) obj2).getClass();
                jp9.m5827c((ep9) obj4, (y73) obj3, (k93) obj, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ rv8(Object obj, Object obj2, byte b) {
        this.f31221i = b;
        this.f31222j = obj;
        this.f31223k = obj2;
    }
}
