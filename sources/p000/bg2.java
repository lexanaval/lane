package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bg2 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public vv7 f2596m;

    /* JADX INFO: renamed from: n */
    public fh2 f2597n;

    /* JADX INFO: renamed from: o */
    public ci2 f2598o;

    /* JADX INFO: renamed from: p */
    public LinkedHashMap f2599p;

    /* JADX INFO: renamed from: q */
    public boolean f2600q;

    /* JADX INFO: renamed from: r */
    public /* synthetic */ Object f2601r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ dg2 f2602s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ t07 f2603t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f2604u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ long f2605v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg2(dg2 dg2Var, t07 t07Var, int i, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2602s = dg2Var;
        this.f2603t = t07Var;
        this.f2604u = i;
        this.f2605v = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((bg2) mo6u((nn1) obj2, (hz5) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        bg2 bg2Var = new bg2(this.f2602s, this.f2603t, this.f2604u, this.f2605v, nn1Var);
        bg2Var.f2601r = obj;
        return bg2Var;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x010a  */
    /* JADX WARN: Code duplicated, block: B:48:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x012b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0140 A[LOOP:2: B:53:0x013a->B:55:0x0140, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x015a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0177  */
    /* JADX WARN: Code duplicated, block: B:63:0x0195  */
    /* JADX WARN: Code duplicated, block: B:72:0x0222 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0223  */
    /* JADX WARN: Code duplicated, block: B:93:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x023f A[SYNTHETIC] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Throwable th;
        String strM9460J;
        HashSet hashSet;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        Iterator it2;
        LinkedHashMap linkedHashMap;
        bg2 bg2Var;
        vv7 vv7Var;
        Object objMo25g;
        ap1 ap1Var;
        ci2 ci2Var;
        fh2 fh2Var;
        LinkedHashMap linkedHashMap2;
        String str;
        mi8 mi8Var;
        xk7 xk7Var;
        String str2;
        Object next;
        dg2 dg2Var = this.f2602s;
        ku2 ku2Var = dg2Var.f6098c;
        hz5 hz5Var = (hz5) this.f2601r;
        boolean z = this.f2600q;
        if (!z) {
            yy4.m12769w(obj);
            xk7 xk7Var2 = dg2.f6094i;
            String strM2387b = dg2Var.m2387b(this.f2603t);
            hz5 hz5VarM4804e = hz5Var.m4804e("echo-editions").m4804e(strM2387b);
            int i = this.f2604u;
            hz5 hz5VarM4804e2 = hz5VarM4804e.m4804e(String.valueOf(i));
            hz5 hz5VarM4804e3 = hz5VarM4804e2.m4804e("edition.json");
            long jM2386a = dg2Var.m2386a(hz5VarM4804e3);
            if (1 <= jM2386a && jM2386a < 8388609) {
                l54 l54Var = dg2Var.f6103h;
                ue7 ue7VarM10902m = v15.m10902m(ku2Var.mo3977K(hz5VarM4804e3));
                try {
                    s01 s01Var = ue7VarM10902m.f35567j;
                    s01Var.m9465Y(ue7VarM10902m.f35566i);
                    strM9460J = s01Var.m9460J();
                    try {
                        ue7VarM10902m.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    try {
                        ue7VarM10902m.close();
                    } catch (Throwable th4) {
                        kf2.m6228h(th3, th4);
                    }
                    th = th3;
                    strM9460J = null;
                }
                if (th != null) {
                    throw th;
                }
                vv7 vv7Var2 = (vv7) l54Var.m2762b(vv7.Companion.serializer(), strM9460J);
                String str3 = vv7Var2.f37680a;
                Map map = vv7Var2.f37684e;
                String str4 = vv7Var2.f37681b;
                fh2 fh2Var2 = vv7Var2.f37682c;
                List list = vv7Var2.f37683d;
                if (z14.m12812k(str3, strM2387b)) {
                    fh2Var2.getClass();
                    if (kf2.m6245y(fh2Var2, i) == null && dg2.f6094i.m12222d(str4)) {
                        sh2 sh2Var = fh2Var2.f9421a;
                        ak2 ak2Var = fh2Var2.f9422b;
                        ci2 ci2Var2 = new ci2(new jj2(sh2Var, ak2Var.f959a, ak2Var.f964f));
                        if (!list.isEmpty()) {
                            if (list.isEmpty()) {
                                hashSet = new HashSet();
                                arrayList = new ArrayList();
                                it = list.iterator();
                                while (it.hasNext()) {
                                    next = it.next();
                                    Iterator it3 = it;
                                    if (hashSet.add(((vh2) next).f37079a)) {
                                        arrayList.add(next);
                                    }
                                    it = it3;
                                }
                                if (arrayList.size() == list.size()) {
                                    arrayList2 = new ArrayList(yb1.m12566V(list, 10));
                                    it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(((vh2) it2.next()).f37080b);
                                    }
                                    if (xb1.m12046Y0(arrayList2).equals(map.keySet())) {
                                        linkedHashMap = new LinkedHashMap(s05.m9521t(map.size()));
                                        for (Map.Entry entry : map.entrySet()) {
                                            Object key = entry.getKey();
                                            str = (String) entry.getKey();
                                            mi8Var = (mi8) entry.getValue();
                                            if (!nl8.m7654p0(str)) {
                                                xk7Var = dg2.f6095j;
                                                str2 = mi8Var.f22290a;
                                                vv7 vv7Var3 = vv7Var2;
                                                long j = mi8Var.f22291b;
                                                if (!xk7Var.m12222d(str2)) {
                                                }
                                            }
                                        }
                                        vv7 vv7Var4 = vv7Var2;
                                        n83 n83Var = dg2Var.f6101f;
                                        hz5 hz5VarM4804e4 = hz5VarM4804e2.m4804e(str4);
                                        bg2Var = this;
                                        bg2Var.f2601r = null;
                                        vv7Var = vv7Var4;
                                        bg2Var.f2596m = vv7Var;
                                        bg2Var.f2597n = fh2Var2;
                                        bg2Var.f2598o = ci2Var2;
                                        bg2Var.f2599p = linkedHashMap;
                                        bg2Var.f2600q = true;
                                        objMo25g = n83Var.mo25g(ku2Var, hz5VarM4804e4, bg2Var);
                                        ap1Var = ap1.f1423i;
                                        if (objMo25g == ap1Var) {
                                            return ap1Var;
                                        }
                                        ci2Var = ci2Var2;
                                        fh2Var = fh2Var2;
                                        linkedHashMap2 = linkedHashMap;
                                    }
                                }
                            } else {
                                Iterator it4 = list.iterator();
                                while (it4.hasNext()) {
                                    if (!ci2Var2.f4338f.contains(((vh2) it4.next()).f37079a)) {
                                    }
                                }
                                hashSet = new HashSet();
                                arrayList = new ArrayList();
                                it = list.iterator();
                                while (it.hasNext()) {
                                    next = it.next();
                                    Iterator it5 = it;
                                    if (hashSet.add(((vh2) next).f37079a)) {
                                        arrayList.add(next);
                                    }
                                    it = it5;
                                }
                                if (arrayList.size() == list.size()) {
                                    arrayList2 = new ArrayList(yb1.m12566V(list, 10));
                                    it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(((vh2) it2.next()).f37080b);
                                    }
                                    if (xb1.m12046Y0(arrayList2).equals(map.keySet())) {
                                        linkedHashMap = new LinkedHashMap(s05.m9521t(map.size()));
                                        while (r6.hasNext()) {
                                            Object key2 = entry.getKey();
                                            str = (String) entry.getKey();
                                            mi8Var = (mi8) entry.getValue();
                                            if (!nl8.m7654p0(str)) {
                                                xk7Var = dg2.f6095j;
                                                str2 = mi8Var.f22290a;
                                                vv7 vv7Var5 = vv7Var2;
                                                long j2 = mi8Var.f22291b;
                                                if (!xk7Var.m12222d(str2) && j2 > 0) {
                                                    if (dg2Var.m2386a(hz5Var.m4804e("echo").m4804e(strM2387b).m4804e(str2 + ".audio")) == j2) {
                                                        linkedHashMap.put(key2, new w69(wv8.m11687f("lane-echo-cache:", strM2387b, "/", str2), str, 0L, mi8Var.f22294e, mi8Var.f22295f, mi8Var.f22292c, mi8Var.f22293d, mi8Var.f22296g, 2820));
                                                        vv7Var2 = vv7Var5;
                                                    }
                                                }
                                            }
                                        }
                                        vv7 vv7Var6 = vv7Var2;
                                        n83 n83Var2 = dg2Var.f6101f;
                                        hz5 hz5VarM4804e5 = hz5VarM4804e2.m4804e(str4);
                                        bg2Var = this;
                                        bg2Var.f2601r = null;
                                        vv7Var = vv7Var6;
                                        bg2Var.f2596m = vv7Var;
                                        bg2Var.f2597n = fh2Var2;
                                        bg2Var.f2598o = ci2Var2;
                                        bg2Var.f2599p = linkedHashMap;
                                        bg2Var.f2600q = true;
                                        objMo25g = n83Var2.mo25g(ku2Var, hz5VarM4804e5, bg2Var);
                                        ap1Var = ap1.f1423i;
                                        if (objMo25g == ap1Var) {
                                            return ap1Var;
                                        }
                                        ci2Var = ci2Var2;
                                        fh2Var = fh2Var2;
                                        linkedHashMap2 = linkedHashMap;
                                    }
                                }
                            }
                        }
                        return null;
                    }
                }
            }
            return null;
        }
        if (!z) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        LinkedHashMap linkedHashMap3 = this.f2599p;
        ci2 ci2Var3 = this.f2598o;
        fh2Var = this.f2597n;
        vv7Var = this.f2596m;
        yy4.m12769w(obj);
        linkedHashMap2 = linkedHashMap3;
        ci2Var = ci2Var3;
        objMo25g = obj;
        bg2Var = this;
        oi8 oi8Var = (oi8) objMo25g;
        if (oi8Var != null) {
            long j3 = bg2Var.f2605v;
            List list2 = vv7Var.f37683d;
            t07 t07Var = bg2Var.f2603t;
            fh2 fh2Var3 = fh2Var;
            return new ox5(fh2Var3, new j07(fh2Var3, t07Var, j3, ci2Var, list2, linkedHashMap2, oi8Var));
        }
        return null;
    }
}
