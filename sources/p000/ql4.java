package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ql4 {

    /* JADX INFO: renamed from: a */
    public final cs7 f28944a;

    /* JADX INFO: renamed from: b */
    public final ep3 f28945b;

    /* JADX INFO: renamed from: c */
    public final ep3 f28946c;

    public ql4(cs7 cs7Var) {
        this.f28944a = cs7Var;
        byte b = 2;
        byte b2 = 11;
        this.f28945b = new ep3(new C0823w5(b), new C0860x5((byte) 1), b2);
        this.f28946c = new ep3(new C0823w5((byte) 3), new C0860x5(b), b2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static Object m8746a(ql4 ql4Var, String str, pn1 pn1Var) {
        ol4 ol4Var;
        rl4 rl4Var;
        if (pn1Var instanceof ol4) {
            ol4Var = (ol4) pn1Var;
            int i = ol4Var.f25837q;
            if ((i & Integer.MIN_VALUE) != 0) {
                ol4Var.f25837q = i - Integer.MIN_VALUE;
            } else {
                ol4Var = new ol4(ql4Var, pn1Var);
            }
        } else {
            ol4Var = new ol4(ql4Var, pn1Var);
        }
        Object objM2475Q = ol4Var.f25835o;
        int i2 = ol4Var.f25837q;
        byte b = 2;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objM2475Q);
            ol4Var.f25832l = ql4Var;
            ol4Var.f25833m = str;
            ol4Var.f25837q = 1;
            objM2475Q = ds7.m2475Q(ol4Var, new li4(str, (byte) 3), ql4Var.f28944a, true, false);
            if (objM2475Q != ap1Var) {
            }
            return ap1Var;
        }
        if (i2 == 1) {
            str = ol4Var.f25833m;
            ql4Var = ol4Var.f25832l;
            yy4.m12769w(objM2475Q);
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rl4Var = ol4Var.f25834n;
            yy4.m12769w(objM2475Q);
        }
        return new ii8(rl4Var, (List) objM2475Q);
        rl4 rl4Var2 = (rl4) objM2475Q;
        if (rl4Var2 == null) {
            return null;
        }
        ol4Var.f25832l = null;
        ol4Var.f25833m = null;
        ol4Var.f25834n = rl4Var2;
        ol4Var.f25837q = 2;
        Object objM2475Q2 = ds7.m2475Q(ol4Var, new li4(str, b), ql4Var.f28944a, true, false);
        if (objM2475Q2 != ap1Var) {
            objM2475Q = objM2475Q2;
            rl4Var = rl4Var2;
            return new ii8(rl4Var, (List) objM2475Q);
        }
        return ap1Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static Object m8747b(ql4 ql4Var, rl4 rl4Var, ArrayList arrayList, pn1 pn1Var) {
        pl4 pl4Var;
        ql4 ql4Var2;
        ArrayList arrayList2;
        Object objM2475Q;
        if (pn1Var instanceof pl4) {
            pl4Var = (pl4) pn1Var;
            int i = pl4Var.f27456q;
            if ((i & Integer.MIN_VALUE) != 0) {
                pl4Var.f27456q = i - Integer.MIN_VALUE;
            } else {
                pl4Var = new pl4(ql4Var, pn1Var);
            }
        } else {
            pl4Var = new pl4(ql4Var, pn1Var);
        }
        Object obj = pl4Var.f27454o;
        int i2 = pl4Var.f27456q;
        Object obj2 = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            pl4Var.f27451l = ql4Var;
            pl4Var.f27452m = rl4Var;
            pl4Var.f27453n = arrayList;
            pl4Var.f27456q = 1;
            Object objM2475Q2 = ds7.m2475Q(pl4Var, new sa3(ql4Var, rl4Var, (byte) 26), ql4Var.f28944a, false, true);
            if (objM2475Q2 != ap1Var) {
                objM2475Q2 = obj2;
            }
            if (objM2475Q2 != ap1Var) {
            }
            return ap1Var;
        }
        if (i2 == 1) {
            arrayList = pl4Var.f27453n;
            rl4Var = pl4Var.f27452m;
            ql4Var = pl4Var.f27451l;
            yy4.m12769w(obj);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList2 = pl4Var.f27453n;
            ql4Var2 = pl4Var.f27451l;
            yy4.m12769w(obj);
        }
        pl4Var.f27451l = null;
        pl4Var.f27452m = null;
        pl4Var.f27453n = null;
        pl4Var.f27456q = 3;
        objM2475Q = ds7.m2475Q(pl4Var, new sa3(ql4Var2, arrayList2, (byte) 27), ql4Var2.f28944a, false, true);
        if (objM2475Q == ap1Var) {
            obj2 = objM2475Q;
        }
        if (obj2 != ap1Var) {
            return ap1Var;
        }
        return obj2;
        String str = rl4Var.f30699a;
        pl4Var.f27451l = ql4Var;
        pl4Var.f27452m = null;
        pl4Var.f27453n = arrayList;
        pl4Var.f27456q = 2;
        Object objM2475Q3 = ds7.m2475Q(pl4Var, new li4(str, (byte) 4), ql4Var.f28944a, false, true);
        if (objM2475Q3 != ap1Var) {
            objM2475Q3 = obj2;
        }
        if (objM2475Q3 != ap1Var) {
            ql4Var2 = ql4Var;
            arrayList2 = arrayList;
            pl4Var.f27451l = null;
            pl4Var.f27452m = null;
            pl4Var.f27453n = null;
            pl4Var.f27456q = 3;
            objM2475Q = ds7.m2475Q(pl4Var, new sa3(ql4Var2, arrayList2, (byte) 27), ql4Var2.f28944a, false, true);
            if (objM2475Q == ap1Var) {
                obj2 = objM2475Q;
            }
            if (obj2 != ap1Var) {
                return obj2;
            }
        }
        return ap1Var;
    }
}
