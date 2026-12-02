package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v60 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f36643m;

    /* JADX INFO: renamed from: n */
    public boolean f36644n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f36645o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f36646p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f36647q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f36648r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v60(Object obj, String str, int i, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f36643m = b;
        this.f36648r = obj;
        this.f36645o = str;
        this.f36646p = i;
        this.f36647q = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36643m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((v60) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f36643m;
        Object obj2 = this.f36648r;
        switch (b) {
            case 0:
                return new v60((y60) obj2, this.f36645o, this.f36646p, this.f36647q, nn1Var, (byte) 0);
            default:
                return new v60((vm7) obj2, this.f36645o, this.f36646p, this.f36647q, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM1580f;
        Object value;
        n60 n60Var;
        s30 s30VarM9569b;
        Object value2;
        Object objMo25g;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        byte b = this.f36643m;
        qo1 qo1Var = this.f27540j;
        String str = this.f36645o;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f36648r;
        int i = this.f36646p;
        long j = this.f36647q;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                y60 y60Var = (y60) obj2;
                boolean z = this.f36644n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        objM1580f = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                c50 c50Var = y60Var.f41394b;
                this.f36644n = true;
                objM1580f = c50Var.m1580f(i, 50, this, str);
                if (objM1580f == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objM1580f;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (y60Var.m12450v(j)) {
                    mg8 mg8Var = y60Var.f41396d;
                    do {
                        value = mg8Var.getValue();
                        n60Var = (n60) value;
                        s30 s30Var = n60Var.f23310c;
                        if (qq7Var instanceof pq7) {
                            s30VarM9569b = s30Var.m9570a((kx5) ((pq7) qq7Var).f27693a);
                        } else {
                            if (!(qq7Var instanceof nq7)) {
                                fr2.m3615n();
                                return null;
                            }
                            s30VarM9569b = s30.m9569b(s30Var, false, true, 3);
                        }
                    } while (!mg8Var.m7179k(value, n60.m7419a(n60Var, null, null, s30VarM9569b, false, null, null, false, null, false, false, null, 0L, false, 16379)));
                }
                return dc9Var;
            default:
                vm7 vm7Var = (vm7) obj2;
                mg8 mg8Var2 = vm7Var.f37306e;
                boolean z2 = this.f36644n;
                try {
                    if (!z2) {
                        yy4.m12769w(obj);
                        io5 io5Var = vm7Var.f37304c;
                        Integer num = new Integer(i);
                        this.f36644n = true;
                        objMo25g = io5Var.mo25g(str, num, this);
                        if (objMo25g == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objMo25g = obj;
                    }
                    qq7 qq7Var2 = (qq7) objMo25g;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    long j2 = vm7Var.f37308g;
                    if (j2 == j) {
                        if (qq7Var2 instanceof nq7) {
                            do {
                                value5 = mg8Var2.getValue();
                            } while (!mg8Var2.m7179k(value5, xm7.m12240a((xm7) value5, null, null, null, null, false, false, false, false, false, cr4.m2068d((uk5) ((nq7) qq7Var2).f24238a), jd4.m5641b(mc4.f21491T2, new Object[0]), null, 5119)));
                        } else {
                            if (!(qq7Var2 instanceof pq7)) {
                                throw new sf1();
                            }
                            cl6 cl6Var = (cl6) ((pq7) qq7Var2).f27693a;
                            kx5 kx5Var = cl6Var.f4618b;
                            if (kx5Var.f18782c != i) {
                                do {
                                    value3 = mg8Var2.getValue();
                                } while (!mg8Var2.m7179k(value3, xm7.m12240a((xm7) value3, null, null, null, null, false, false, false, false, false, false, jd4.m5641b(mc4.f21491T2, new Object[0]), null, 6143)));
                            } else {
                                vm7Var.f37314m = i;
                                boolean zM12591u = yb4.m12591u(cl6Var.f4617a);
                                while (true) {
                                    Object value7 = mg8Var2.getValue();
                                    xm7 xm7Var = (xm7) value7;
                                    jk4 jk4Var = cl6Var.f4617a;
                                    Map map = xm7Var.f40613d;
                                    List list = kx5Var.f18780a;
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj3 : list) {
                                        cl6 cl6Var2 = cl6Var;
                                        if (!nl8.m7654p0(((j39) obj3).f15651a)) {
                                            arrayList.add(obj3);
                                        }
                                        cl6Var = cl6Var2;
                                    }
                                    cl6 cl6Var3 = cl6Var;
                                    int iM9521t = s05.m9521t(yb1.m12566V(arrayList, 10));
                                    if (iM9521t < 16) {
                                        iM9521t = 16;
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t);
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        int i3 = size;
                                        Object obj4 = arrayList.get(i2);
                                        i2++;
                                        linkedHashMap.put(((j39) obj4).f15651a, obj4);
                                        size = i3;
                                        zM12591u = zM12591u;
                                    }
                                    boolean z3 = zM12591u;
                                    if (!mg8Var2.m7179k(value7, xm7.m12240a(xm7Var, jk4Var, null, null, s05.m9527z(map, linkedHashMap), false, false, i < kx5Var.f18784e, false, false, !z3, !z3 ? jd4.m5641b(mc4.f21667ee, new Object[0]) : xm7Var.f40621l, null, 5046))) {
                                        cl6Var = cl6Var3;
                                        zM12591u = z3;
                                    }
                                }
                            }
                        }
                        if (vm7Var.f37308g == j) {
                            do {
                                value4 = mg8Var2.getValue();
                            } while (!mg8Var2.m7179k(value4, xm7.m12240a((xm7) value4, null, null, null, null, false, false, false, false, false, false, null, null, 8159)));
                        }
                    } else if (j2 == j) {
                        do {
                            value6 = mg8Var2.getValue();
                        } while (!mg8Var2.m7179k(value6, xm7.m12240a((xm7) value6, null, null, null, null, false, false, false, false, false, false, null, null, 8159)));
                    }
                    return dc9Var;
                } catch (Throwable th) {
                    if (vm7Var.f37308g == j) {
                        do {
                            value2 = mg8Var2.getValue();
                        } while (!mg8Var2.m7179k(value2, xm7.m12240a((xm7) value2, null, null, null, null, false, false, false, false, false, false, null, null, 8159)));
                    }
                    throw th;
                }
        }
    }
}
