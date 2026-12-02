package p000;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: renamed from: te */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0721te extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f33789m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0795ve f33790n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f33791o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f33792p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f33793q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ck7 f33794r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0721te(C0795ve c0795ve, String str, int i, long j, ck7 ck7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f33790n = c0795ve;
        this.f33791o = str;
        this.f33792p = i;
        this.f33793q = j;
        this.f33794r = ck7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((C0721te) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new C0721te(this.f33790n, this.f33791o, this.f33792p, this.f33793q, this.f33794r, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        String str;
        Object value;
        Object objMo272m;
        Object obj2;
        Object value2;
        Object value3;
        Object value4;
        C0795ve c0795ve = this.f33790n;
        mg8 mg8Var = c0795ve.f36939f;
        boolean z = this.f33789m;
        String str2 = "request";
        ck7 ck7Var = this.f33794r;
        int i = this.f33792p;
        long j = this.f33793q;
        String str3 = this.f33791o;
        try {
            if (!z) {
                yy4.m12769w(obj);
                C0016af c0016af = c0795ve.f36935b;
                Integer num = new Integer(i);
                Boolean bool = Boolean.FALSE;
                this.f33789m = true;
                objMo272m = c0016af.mo272m(str3, num, bool, this);
                ap1 ap1Var = ap1.f1423i;
                if (objMo272m == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                objMo272m = obj;
            }
            Object nq7Var = (qq7) objMo272m;
            qo1 qo1Var = this.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (!c0795ve.m11003a(j, str3)) {
                nq7 nq7Var2 = new nq7(sk5.f32500i);
                if (c0795ve.m11003a(j, str3)) {
                    y22 y22Var = c0795ve.f36953t;
                    Object obj3 = ck7Var.f4584i;
                    if (obj3 == null) {
                        z14.m12800N("request");
                        throw null;
                    }
                    if (y22Var == ((y22) obj3)) {
                        c0795ve.f36953t = null;
                        do {
                            value4 = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value4, C0943ze.m12920a((C0943ze) value4, null, null, null, false, false, false, false, null, false, false, false, 4079)));
                    }
                }
                return nq7Var2;
            }
            if ((nq7Var instanceof pq7) && ((za4) ((pq7) nq7Var).f27693a).f43083l.f41728c != i) {
                nq7Var = new nq7(new rk5("Unexpected album track page"));
            }
            if (nq7Var instanceof nq7) {
                do {
                    value3 = mg8Var.getValue();
                } while (!mg8Var.m7179k(value3, C0943ze.m12920a((C0943ze) value3, null, null, null, false, false, false, true, null, false, false, false, 3967)));
                obj2 = nq7Var;
                str = "request";
            } else {
                try {
                    if (!(nq7Var instanceof pq7)) {
                        throw new sf1();
                    }
                    c0795ve.f36946m = i;
                    while (true) {
                        Object value5 = mg8Var.getValue();
                        C0943ze c0943ze = (C0943ze) value5;
                        ArrayList arrayListM12073x0 = xb1.m12073x0(c0943ze.f43205c, ((za4) ((pq7) nq7Var).f27693a).f43083l.f41726a);
                        ArrayList arrayList = new ArrayList();
                        int size = arrayListM12073x0.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj4 = arrayListM12073x0.get(i2);
                            i2++;
                            Object obj5 = nq7Var;
                            if (!nl8.m7654p0(((j39) obj4).f15651a)) {
                                arrayList.add(obj4);
                            }
                            nq7Var = obj5;
                        }
                        obj2 = nq7Var;
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = arrayList.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj6 = arrayList.get(i3);
                            i3++;
                            String str4 = str2;
                            if (hashSet.add(o99.m7849T((j39) obj6))) {
                                arrayList2.add(obj6);
                            }
                            str2 = str4;
                        }
                        str = str2;
                        if (mg8Var.m7179k(value5, C0943ze.m12920a(c0943ze, null, null, arrayList2, false, false, i < ((za4) ((pq7) obj2).f27693a).f43083l.f41730e, false, null, false, false, false, 3899))) {
                            break;
                        }
                        nq7Var = obj2;
                        str2 = str;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (c0795ve.m11003a(j, str3)) {
                        y22 y22Var2 = c0795ve.f36953t;
                        Object obj7 = ck7Var.f4584i;
                        if (obj7 != null) {
                            if (y22Var2 == ((y22) obj7)) {
                                c0795ve.f36953t = null;
                                do {
                                    value = mg8Var.getValue();
                                } while (!mg8Var.m7179k(value, C0943ze.m12920a((C0943ze) value, null, null, null, false, false, false, false, null, false, false, false, 4079)));
                            }
                        }
                    }
                    throw th;
                }
            }
            if (c0795ve.m11003a(j, str3)) {
                y22 y22Var3 = c0795ve.f36953t;
                Object obj8 = ck7Var.f4584i;
                if (obj8 != null) {
                    if (y22Var3 == ((y22) obj8)) {
                        c0795ve.f36953t = null;
                        do {
                            value2 = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value2, C0943ze.m12920a((C0943ze) value2, null, null, null, false, false, false, false, null, false, false, false, 4079)));
                    }
                }
                z14.m12800N(str);
                throw null;
            }
            return obj2;
        } catch (Throwable th2) {
            th = th2;
            str = "request";
        }
    }
}
