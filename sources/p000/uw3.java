package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uw3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f36210m;

    /* JADX INFO: renamed from: n */
    public boolean f36211n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f36212o;

    /* JADX INFO: renamed from: p */
    public Object f36213p;

    /* JADX INFO: renamed from: q */
    public long f36214q;

    /* JADX INFO: renamed from: r */
    public /* synthetic */ Object f36215r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f36216s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f36217t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f36218u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw3(id0 id0Var, String str, long j, hq5 hq5Var, j39 j39Var, rp5 rp5Var, l86 l86Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f36210m = (byte) 1;
        this.f36212o = id0Var;
        this.f36213p = str;
        this.f36214q = j;
        this.f36215r = hq5Var;
        this.f36216s = j39Var;
        this.f36217t = rp5Var;
        this.f36218u = l86Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36210m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((uw3) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 1:
                return ((uw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((uw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((uw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((uw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f36210m;
        Object obj2 = this.f36218u;
        Object obj3 = this.f36217t;
        Object obj4 = this.f36216s;
        Object obj5 = this.f36212o;
        switch (b) {
            case 0:
                uw3 uw3Var = new uw3((id0) obj5, (ig9) obj4, (vw3) obj3, (t17) obj2, nn1Var);
                uw3Var.f36215r = obj;
                return uw3Var;
            case 1:
                return new uw3((id0) obj5, (String) this.f36213p, this.f36214q, (hq5) this.f36215r, (j39) obj4, (rp5) obj3, (l86) obj2, nn1Var);
            case 2:
                return new uw3((l86) this.f36213p, (j39) this.f36215r, (h76) obj5, (i76) obj4, (cb6) obj3, this.f36214q, (ArrayList) obj2, nn1Var);
            case 3:
                return new uw3((bj6) this.f36213p, (ni6) this.f36215r, this.f36214q, (hj6) obj5, (List) obj4, (Set) obj3, (xj7) obj2, nn1Var, (byte) 3);
            default:
                return new uw3((bj6) this.f36213p, (ni6) this.f36215r, this.f36214q, (jk4) obj5, (ArrayList) obj4, (uj6) obj3, (List) obj2, nn1Var, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x018f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0192  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c2  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        String strM5004m;
        Object objM5099z;
        long j;
        Object objM4661d;
        h76 h76Var;
        cb6 cb6Var;
        long j2;
        Object objM6567n;
        Map mapSingletonMap;
        int i;
        int i2;
        Set setM12063n0;
        Set set;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        byte b = this.f36210m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f36218u;
        Object obj3 = this.f36217t;
        Object obj4 = this.f36216s;
        Object obj5 = this.f36212o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                id0 id0Var = (id0) obj5;
                String str = (String) this.f36215r;
                boolean z = this.f36211n;
                if (!z) {
                    yy4.m12769w(obj);
                    strM5004m = id0Var.m5004m();
                    long jM5005n = id0Var.m5005n();
                    this.f36215r = str;
                    this.f36213p = strM5004m;
                    this.f36214q = jM5005n;
                    this.f36211n = true;
                    objM5099z = ((ig9) obj4).m5099z(str, true, this);
                    if (objM5099z == ap1Var) {
                        return ap1Var;
                    }
                    j = jM5005n;
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    long j3 = this.f36214q;
                    strM5004m = (String) this.f36213p;
                    yy4.m12769w(obj);
                    j = j3;
                    objM5099z = obj;
                }
                vw3 vw3Var = (vw3) obj3;
                t17 t17Var = (t17) obj2;
                if (((qq7) objM5099z) instanceof pq7) {
                    e65.m2776G(r00.m9066R(vw3Var), null, null, new C0455m8(strM5004m, id0Var, j, t17Var, str, (nn1) null, (byte) 5), 3);
                }
                return objM5099z;
            case 1:
                l86 l86Var = (l86) obj2;
                id0 id0Var2 = (id0) obj5;
                boolean z2 = this.f36211n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        objM4661d = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                if (z14.m12812k(id0Var2.m5004m(), (String) this.f36213p) && id0Var2.m5005n() == this.f36214q) {
                    d54 d54Var = new d54(2, (rp5) obj3, rp5.class, "checkFile", "checkFile(Lcom/skiy/lane/data/model/TrackData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 23);
                    yh2 yh2Var = new yh2(l86Var, (byte) 2);
                    this.f36211n = true;
                    objM4661d = ((hq5) this.f36215r).m4661d((j39) obj4, d54Var, yh2Var, this);
                    if (objM4661d == ap1Var) {
                        return ap1Var;
                    }
                }
                return dc9Var;
                op5 op5Var = (op5) objM4661d;
                if (z14.m12812k(op5Var, np5.f24190a)) {
                    l86Var.m6667x0();
                } else if (op5Var instanceof mp5) {
                    mp5 mp5Var = (mp5) op5Var;
                    l86.m6593H(l86Var, mp5Var.f22596a, mp5Var.f22597b, "downloaded:music", null, null, null, null, null, 2040);
                } else if (op5Var != null) {
                    fr2.m3615n();
                    return null;
                }
                return dc9Var;
            case 2:
                h76 h76Var2 = (h76) obj5;
                j39 j39Var = (j39) this.f36215r;
                long j4 = this.f36214q;
                cb6 cb6Var2 = (cb6) obj3;
                i76 i76Var = (i76) obj4;
                l86 l86Var2 = (l86) this.f36213p;
                boolean z3 = this.f36211n;
                if (!z3) {
                    yy4.m12769w(obj);
                    if (l86.m6598V(l86Var2, i76Var, cb6Var2, j4)) {
                        l58 l58Var = l86Var2.f19351a;
                        String str2 = h76Var2.f12329b;
                        ni2 ni2Var = new ni2(l86Var2, h76Var2, cb6Var2, i76Var, this.f36214q, null);
                        l86Var2 = l86Var2;
                        h76Var = h76Var2;
                        cb6Var = cb6Var2;
                        this.f36211n = true;
                        l58Var.getClass();
                        j2 = j4;
                        objM6567n = l58Var.m6567n(j39Var.f15651a, str2, true, ni2Var, this);
                        if (objM6567n == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        dc9Var = dc9Var;
                    }
                    return dc9Var;
                }
                if (!z3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                cb6Var = cb6Var2;
                h76Var = h76Var2;
                j2 = j4;
                objM6567n = obj;
                qq7 qq7Var = (qq7) objM6567n;
                qo1 qo1Var = this.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (l86.m6598V(l86Var2, i76Var, cb6Var, j2) && (qq7Var instanceof pq7)) {
                    Map map = l86Var2.f19390t0;
                    v86 v86VarM6942a = lq4.m6942a(j39Var, (n56) ((pq7) qq7Var).f27693a, e19.f7035j);
                    map.getClass();
                    if (map.isEmpty()) {
                        mapSingletonMap = Collections.singletonMap(h76Var, v86VarM6942a);
                        mapSingletonMap.getClass();
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                        linkedHashMap.put(h76Var, v86VarM6942a);
                        mapSingletonMap = linkedHashMap;
                    }
                    l86Var2.f19390t0 = mapSingletonMap;
                    l86.m6599W(l86Var2, (ArrayList) obj2, i76Var, cb6Var, this.f36214q);
                }
                return dc9Var;
            case 3:
                ni6 ni6Var = (ni6) this.f36215r;
                List list = (List) obj4;
                bj6 bj6Var = (bj6) this.f36213p;
                boolean z4 = this.f36211n;
                try {
                    if (!z4) {
                        yy4.m12769w(obj);
                        this.f36211n = true;
                        if (bj6Var.m1205o(ni6Var, new u42((byte) 10), this) == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z4) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    break;
                } catch (Exception unused) {
                }
                boolean zM1193b = bj6Var.m1193b(ni6Var, this.f36214q);
                mg8 mg8Var = bj6Var.f2752p;
                LinkedHashMap linkedHashMap2 = bj6Var.f2759w;
                if (!zM1193b) {
                    return dc9Var;
                }
                boolean z5 = ((hj6) obj5) == hj6.f12914i;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (z14.m12812k(linkedHashMap2.get(lq4.m6950j((j39) it.next())), Boolean.valueOf(z5)) && (i = i + 1) < 0) {
                            zl5.m13017Q();
                            throw null;
                        }
                    }
                } else {
                    i = 0;
                }
                Set set2 = (Set) obj3;
                if ((set2 instanceof Collection) && set2.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it2 = set2.iterator();
                    int i3 = 0;
                    while (it2.hasNext()) {
                        if (!z14.m12812k(linkedHashMap2.get((s39) it2.next()), Boolean.TRUE) && (i3 = i3 + 1) < 0) {
                            zl5.m13017Q();
                            throw null;
                        }
                    }
                    i2 = i3;
                }
                uj6 uj6Var = (uj6) mg8Var.getValue();
                String strM5641b = (!z5 || uj6Var.f35794o || i + i2 >= list.size() || uj6Var.f35793n != null) ? uj6Var.f35793n : jd4.m5641b(mc4.f21422O8, new Object[0]);
                boolean z6 = i == list.size() && !uj6Var.f35794o && strM5641b == null;
                if (!z6) {
                    if (z5) {
                        Set set3 = uj6Var.f35783d;
                        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                        for (Object obj6 : set3) {
                            if (!z14.m12812k(linkedHashMap2.get((s39) obj6), Boolean.TRUE)) {
                                linkedHashSet3.add(obj6);
                            }
                        }
                        set = linkedHashSet3;
                    } else {
                        setM12063n0 = xb1.m12063n0(uj6Var.f35783d, uj6Var.f35784e);
                    }
                    linkedHashSet = uj6Var.f35797r;
                    if (z6) {
                        linkedHashSet2 = linkedHashSet;
                    } else {
                        linkedHashSet2 = null;
                    }
                    uj6 uj6VarM10725a = uj6.m10725a(uj6Var, false, null, null, set, null, false, i, i2, null, 0L, 0L, 0L, strM5641b, false, null, linkedHashSet2, 114743);
                    mg8Var.getClass();
                    mg8Var.m7181m(null, uj6VarM10725a);
                    bj6Var.f2735G = null;
                    if (((xj7) obj2).f40405i) {
                        return dc9Var;
                    }
                    bj6Var.f2744h.mo240b();
                    return dc9Var;
                }
                setM12063n0 = uj6Var.f35783d;
                set = setM12063n0;
                linkedHashSet = uj6Var.f35797r;
                if (z6) {
                    linkedHashSet2 = linkedHashSet;
                } else {
                    linkedHashSet2 = null;
                }
                uj6 uj6VarM10725a2 = uj6.m10725a(uj6Var, false, null, null, set, null, false, i, i2, null, 0L, 0L, 0L, strM5641b, false, null, linkedHashSet2, 114743);
                mg8Var.getClass();
                mg8Var.m7181m(null, uj6VarM10725a2);
                bj6Var.f2735G = null;
                if (((xj7) obj2).f40405i) {
                    return dc9Var;
                }
                bj6Var.f2744h.mo240b();
                return dc9Var;
            default:
                boolean z7 = this.f36211n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                uj6 uj6Var2 = (uj6) obj3;
                List list2 = uj6Var2.f35782c;
                this.f36211n = true;
                return ((bj6) this.f36213p).m1206p((ni6) this.f36215r, this.f36214q, (jk4) obj5, (ArrayList) obj4, uj6Var2.f35795p, uj6Var2.f35796q, (List) obj2, list2, this) == ap1Var ? ap1Var : dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw3(id0 id0Var, ig9 ig9Var, vw3 vw3Var, t17 t17Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f36210m = (byte) 0;
        this.f36212o = id0Var;
        this.f36216s = ig9Var;
        this.f36217t = vw3Var;
        this.f36218u = t17Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw3(l86 l86Var, j39 j39Var, h76 h76Var, i76 i76Var, cb6 cb6Var, long j, ArrayList arrayList, nn1 nn1Var) {
        super(2, nn1Var);
        this.f36210m = (byte) 2;
        this.f36213p = l86Var;
        this.f36215r = j39Var;
        this.f36212o = h76Var;
        this.f36216s = i76Var;
        this.f36217t = cb6Var;
        this.f36214q = j;
        this.f36218u = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uw3(bj6 bj6Var, ni6 ni6Var, long j, Object obj, List list, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f36210m = b;
        this.f36213p = bj6Var;
        this.f36215r = ni6Var;
        this.f36214q = j;
        this.f36212o = obj;
        this.f36216s = list;
        this.f36217t = obj2;
        this.f36218u = obj3;
    }
}
