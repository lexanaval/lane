package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fu3 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f10021m;

    /* JADX INFO: renamed from: n */
    public byte f10022n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long f10023o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f10024p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f10025q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f10026r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu3(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f10021m = b;
        this.f10025q = obj;
        this.f10026r = obj2;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f10021m;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f10026r;
        Object obj5 = this.f10025q;
        switch (b) {
            case 0:
                long jLongValue = ((Number) obj2).longValue();
                fu3 fu3Var = new fu3((hu3) obj5, (pv3) obj4, (nn1) obj3, (byte) 0);
                fu3Var.f10024p = (t07) obj;
                fu3Var.f10023o = jLongValue;
                return fu3Var.mo7w(dc9Var);
            default:
                long j = ((nq5) obj2).f24231a;
                fu3 fu3Var2 = new fu3((ee5) obj5, (dc8) obj4, (nn1) obj3, (byte) 1);
                fu3Var2.f10024p = (b37) obj;
                fu3Var2.f10023o = j;
                return fu3Var2.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object objMo37c;
        float fM4727h;
        Object objM857e;
        byte b = this.f10021m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f10026r;
        ap1 ap1Var = ap1.f1423i;
        Object obj3 = this.f10025q;
        d37 d37Var = null;
        switch (b) {
            case 0:
                hu3 hu3Var = (hu3) obj3;
                t07 t07Var = (t07) this.f10024p;
                long j = this.f10023o;
                byte b2 = this.f10022n;
                if (b2 != 0) {
                    if (b2 == 1) {
                        yy4.m12769w(obj);
                        objMo37c = obj;
                    } else {
                        if (b2 == 2) {
                            yy4.m12769w(obj);
                            return dc9Var;
                        }
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                C0887xw c0887xw = hu3Var.f13334e;
                this.f10024p = t07Var;
                this.f10023o = j;
                this.f10022n = (byte) 1;
                objMo37c = c0887xw.mo37c(this);
                if (objMo37c != ap1Var) {
                }
                return ap1Var;
                qq7 qq7Var = (qq7) objMo37c;
                qo1 qo1Var = this.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                boolean zM4710u = hu3Var.m4710u(j, t07Var);
                mg8 mg8Var = hu3Var.f13335f;
                if (!zM4710u) {
                    return dc9Var;
                }
                if (qq7Var instanceof nq7) {
                    xt3 xt3Var = new xt3((bu3) null, jd4.m5641b(mc4.f21967y4, new Object[0]), 3);
                    mg8Var.getClass();
                    mg8Var.m7181m(null, xt3Var);
                    return dc9Var;
                }
                if (!(qq7Var instanceof pq7)) {
                    fr2.m3615n();
                    return null;
                }
                if (((Boolean) ((pq7) qq7Var).f27693a).booleanValue()) {
                    hu3Var.m4709t(null);
                    return dc9Var;
                }
                pv3 pv3Var = (pv3) obj2;
                long j2 = pv3Var.f27927i;
                if (j2 <= 15) {
                    hu3Var.m4709t(new Integer(15));
                    return dc9Var;
                }
                List list = pv3Var.f27926h;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = ((h46) it.next()).f12165b;
                    if (str == null || nl8.m7654p0(str)) {
                        str = null;
                    }
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                xt3 xt3Var2 = new xt3(new bu3(j2, xb1.m12033M0(xb1.m12040T0(xb1.m12044X0(arrayList)), 18), null, null, true, false, null), (String) null, 5);
                mg8Var.getClass();
                mg8Var.m7181m(null, xt3Var2);
                this.f10024p = null;
                this.f10023o = j;
                this.f10022n = (byte) 2;
                if (hu3Var.m4713x(t07Var, j, this) != ap1Var) {
                    return dc9Var;
                }
                return ap1Var;
            default:
                ee5 ee5Var = (ee5) obj3;
                byte b3 = this.f10022n;
                try {
                    if (b3 == 0) {
                        yy4.m12769w(obj);
                        b37 b37Var = (b37) this.f10024p;
                        long j3 = this.f10023o;
                        d37 d37Var2 = new d37(j3);
                        try {
                            ee5Var.m2886b(d37Var2);
                            dc8 dc8Var = (dc8) obj2;
                            if (dc8Var.f5863m == bv5.f3294i) {
                                fM4727h = Float.intBitsToFloat((int) (j3 & 4294967295L));
                            } else {
                                fM4727h = dc8Var.f5860j ? dc8Var.f5858h.m4727h() - Float.intBitsToFloat((int) (j3 >> 32)) : Float.intBitsToFloat((int) (j3 >> 32));
                            }
                            dc8Var.f5867q.m4325i(fM4727h - dc8Var.f5866p.m4324h());
                            this.f10024p = d37Var2;
                            this.f10022n = (byte) 1;
                            objM857e = b37Var.m857e(this);
                            if (objM857e != ap1Var) {
                                d37Var = d37Var2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            d37Var = d37Var2;
                            if (d37Var == null) {
                                throw th;
                            }
                            c37 c37Var = new c37(d37Var);
                            this.f10024p = th;
                            this.f10022n = (byte) 3;
                            if (ee5Var.m2885a(c37Var, this) != ap1Var) {
                                throw th;
                            }
                        }
                        return ap1Var;
                    }
                    if (b3 != 1) {
                        if (b3 == 2) {
                            yy4.m12769w(obj);
                            return dc9Var;
                        }
                        if (b3 != 3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th2 = (Throwable) this.f10024p;
                        yy4.m12769w(obj);
                        throw th2;
                    }
                    d37Var = (d37) this.f10024p;
                    yy4.m12769w(obj);
                    objM857e = obj;
                    ee5Var.m2886b(((Boolean) objM857e).booleanValue() ? new e37(d37Var) : new c37(d37Var));
                    return dc9Var;
                } catch (Throwable th3) {
                    th = th3;
                }
                break;
        }
    }
}
