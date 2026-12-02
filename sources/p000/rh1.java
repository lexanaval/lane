package p000;

import java.net.SocketTimeoutException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rh1 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30473i;

    public /* synthetic */ rh1(byte b) {
        this.f30473i = b;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f30473i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = true;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    pw8.m8565b(ec4.m2880a((dl8) oj8.f25681u0.getValue(), new Object[0], k93Var), null, jp9.f16650c, 0L, null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 384, 0, 262010);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 58.0f);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7964h);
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
                    la7.m6675a(ob8.m7970n(lb5Var, 21.0f), jp9.f16650c, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                    k93Var2.m6090p(true);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                ((qg2) obj).getClass();
                return dc9Var;
            case 3:
                u15 u15Var = (u15) obj;
                o15 o15Var = (o15) obj2;
                nl1 nl1Var = (nl1) obj3;
                u15Var.getClass();
                o15Var.getClass();
                boolean zM7598c = nl1.m7598c(nl1Var.f24018a);
                long j = nl1Var.f24018a;
                int iM5435C = zM7598c ? j15.m5435C(nl1.m7602g(j) * 0.95f) : nl1.m7602g(j);
                long j2 = nl1Var.f24018a;
                l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(j2, 0, 0, Math.min(nl1.m7604i(j2), iM5435C), iM5435C, 3));
                return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 6));
            case 4:
                Throwable th = (Throwable) obj3;
                ((uo3) obj).getClass();
                ((ho3) obj2).getClass();
                th.getClass();
                i90 i90Var = mo3.f22550a;
                Throwable thM5349S = iz1.m5349S(th);
                if ((thM5349S instanceof no3) || (thM5349S instanceof dk1) || (thM5349S instanceof SocketTimeoutException) || (th instanceof CancellationException)) {
                }
                return Boolean.valueOf(z);
            default:
                v02 v02Var = (v02) obj3;
                ((uo3) obj).getClass();
                ((go3) obj2).getClass();
                v02Var.getClass();
                int i = v02Var.m10861e().f9762i;
                if (500 > i || i >= 600) {
                }
                return Boolean.valueOf(z);
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
