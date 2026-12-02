package p000;

import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: pe */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0572pe extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f27164m;

    /* JADX INFO: renamed from: n */
    public boolean f27165n;

    /* JADX INFO: renamed from: o */
    public Object f27166o;

    /* JADX INFO: renamed from: p */
    public long f27167p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f27168q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f27169r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0572pe(ig9 ig9Var, String str, long j, String str2, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27164m = (byte) 26;
        this.f27168q = ig9Var;
        this.f27166o = str;
        this.f27167p = j;
        this.f27169r = str2;
        this.f27165n = z;
    }

    /* JADX INFO: renamed from: A */
    private final Object m8384A(Object obj) {
        Object objMo25g;
        Object value;
        fm6 fm6Var;
        Object value2;
        fm6 fm6Var2;
        Map map;
        Object value3;
        fm6 fm6Var3;
        ArrayList arrayList;
        boolean zEquals;
        Map mapM9523v;
        jk4 jk4Var;
        fm6 fm6Var4 = (fm6) this.f27169r;
        String str = (String) this.f27166o;
        em6 em6Var = (em6) this.f27168q;
        boolean z = this.f27165n;
        if (!z) {
            yy4.m12769w(obj);
            C0056bf c0056bf = em6Var.f7988f;
            String str2 = fm6Var4.f9601a;
            this.f27165n = true;
            objMo25g = c0056bf.mo25g(str2, str, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo25g == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            objMo25g = obj;
        }
        qq7 qq7Var = (qq7) objMo25g;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM3020a = em6Var.m3020a(this.f27167p);
        mg8 mg8Var = em6Var.f7993k;
        dc9 dc9Var = dc9.f5870a;
        if (zM3020a) {
            do {
                value = mg8Var.getValue();
                fm6Var = (fm6) value;
            } while (!mg8Var.m7179k(value, fm6.m3580c(fm6Var, null, null, null, false, false, i15.m4845o(fm6Var.f9607g, str), null, null, false, null, null, null, null, 32703)));
            if (qq7Var instanceof pq7) {
                do {
                    value3 = mg8Var.getValue();
                    fm6Var3 = (fm6) value3;
                    List list = fm6Var3.f9604d;
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (!z14.m12812k(((re9) obj2).f30389g, str)) {
                            arrayList.add(obj2);
                        }
                    }
                    zEquals = str.equals(fm6Var4.f9603c);
                    mapM9523v = s05.m9523v(str, fm6Var3.f9609i);
                    jk4Var = fm6Var3.f9602b;
                } while (!mg8Var.m7179k(value3, fm6.m3580c(fm6Var3, jk4Var != null ? jk4.m5723a(jk4Var, null, null, null, null, null, null, 0, 0L, null, null, xb1.m12071v0(jk4Var.f16364n, str), null, false, 122879) : null, null, arrayList, false, false, null, null, mapM9523v, zEquals, null, null, null, null, 31477)));
            } else {
                if (!(qq7Var instanceof nq7)) {
                    fr2.m3615n();
                    return null;
                }
                InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
                if (z14.m12812k(interfaceC0518ny, sk5.f32500i)) {
                    em6Var.m3026g();
                    return dc9Var;
                }
                String strM12585o = yb4.m12585o((uk5) interfaceC0518ny, jd4.m5641b(mc4.f21826p3, new Object[0]));
                do {
                    value2 = mg8Var.getValue();
                    fm6Var2 = (fm6) value2;
                    Map map2 = fm6Var2.f9609i;
                    map2.getClass();
                    if (map2.isEmpty()) {
                        Map mapSingletonMap = Collections.singletonMap(str, strM12585o);
                        mapSingletonMap.getClass();
                        map = mapSingletonMap;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                        linkedHashMap.put(str, strM12585o);
                        map = linkedHashMap;
                    }
                } while (!mg8Var.m7179k(value2, fm6.m3580c(fm6Var2, null, null, null, false, false, null, null, map, false, null, null, null, null, 32511)));
                if ((interfaceC0518ny instanceof pk5) && ((pk5) interfaceC0518ny).f27406i == 403) {
                    em6Var.m3025f();
                }
            }
        }
        return dc9Var;
    }

    /* JADX INFO: renamed from: B */
    private final Object m8385B(Object obj) {
        Long l;
        String str;
        iy6 iy6Var = (iy6) this.f27169r;
        ly6 ly6Var = (ly6) this.f27168q;
        boolean z = this.f27165n;
        if (!z) {
            yy4.m12769w(obj);
            C0007a6 c0007a6 = new C0007a6(ly6Var, iy6Var, null, (byte) 25);
            this.f27165n = true;
            obj = ly6Var.m7021d(c0007a6, this);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM7018a = ly6Var.m7018a(this.f27167p, (t07) this.f27166o);
        mg8 mg8Var = ly6Var.f20561e;
        dc9 dc9Var = dc9.f5870a;
        if (!zM7018a) {
            return dc9Var;
        }
        pq7 pq7Var = qq7Var instanceof pq7 ? (pq7) qq7Var : null;
        iy6 iy6Var2 = pq7Var != null ? (iy6) pq7Var.f27693a : null;
        if (iy6Var2 != null) {
            l = iy6Var2.f15380i;
            str = iy6Var2.f15372a;
        } else {
            l = null;
            str = null;
        }
        if (!z14.m12812k(str, iy6Var.f15372a) || !z14.m12812k(iy6Var2.f15377f, "claimed") || l == null || l.longValue() <= 0) {
            mg8Var.m7181m(null, lz6.m7030a((lz6) mg8Var.getValue(), null, false, false, jd4.m5641b(mc4.f21934w1, new Object[0]), null, null, 51));
            return dc9Var;
        }
        ly6Var.f20570n.add(iy6Var.f15372a);
        lz6 lz6Var = new lz6();
        mg8Var.getClass();
        mg8Var.m7181m(null, lz6Var);
        ly6Var.f20560d.mo37c(l);
        ly6Var.m7020c();
        return dc9Var;
    }

    /* JADX INFO: renamed from: C */
    private final Object m8386C(Object obj) {
        Object objMo5o;
        String str = (String) this.f27166o;
        y57 y57Var = (y57) this.f27168q;
        mg8 mg8Var = y57Var.f41359h;
        boolean z = this.f27165n;
        if (!z) {
            yy4.m12769w(obj);
            sn0 sn0Var = y57Var.f41357f;
            this.f27165n = true;
            objMo5o = sn0Var.mo5o(str, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            objMo5o = obj;
        }
        qq7 qq7Var = (qq7) objMo5o;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM12438c = y57Var.m12438c(this.f27167p, (t07) this.f27169r);
        dc9 dc9Var = dc9.f5870a;
        if (!zM12438c) {
            return dc9Var;
        }
        if (!(qq7Var instanceof pq7)) {
            if (qq7Var instanceof nq7) {
                mg8Var.m7181m(null, z57.m12890a((z57) mg8Var.getValue(), false, false, null, null, null, false, null, null, null, 0, null, null, false, false, jd4.m5641b(mc4.f21793n2, new Object[0]), null, false, false, false, false, 1028095));
                return dc9Var;
            }
            fr2.m3615n();
            return null;
        }
        z57 z57Var = (z57) mg8Var.getValue();
        yn0 yn0Var = (yn0) ((pq7) qq7Var).f27693a;
        List list = yn0Var.f42088a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            yp0 yp0Var = (yp0) obj2;
            if (z14.m12812k(yp0Var.f42175a.f37399g, z57Var.f42933c) && z14.m12812k(yp0Var.f42175a.f37404l, "owned")) {
                arrayList.add(obj2);
            }
        }
        String str2 = yn0Var.f42089b;
        if (str2 == null || str2.equals(str)) {
            str2 = null;
        }
        y57Var.f41365n = str2;
        ArrayList arrayListM12073x0 = xb1.m12073x0(z57Var.f42942l, arrayList);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayListM12073x0.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayListM12073x0.get(i);
            i++;
            if (hashSet.add(((yp0) obj3).f42175a.f37393a)) {
                arrayList2.add(obj3);
            }
        }
        z57 z57VarM12890a = z57.m12890a(z57Var, false, false, null, null, null, false, null, null, null, 0, null, arrayList2, false, y57Var.f41365n != null, null, null, false, false, false, false, 1034239);
        mg8Var.getClass();
        mg8Var.m7181m(null, z57VarM12890a);
        return dc9Var;
    }

    /* JADX INFO: renamed from: D */
    private final Object m8387D(Object obj) {
        Object objMo5o;
        y57 y57Var = (y57) this.f27168q;
        mg8 mg8Var = y57Var.f41359h;
        boolean z = this.f27165n;
        if (!z) {
            yy4.m12769w(obj);
            zh6 zh6Var = y57Var.f41356e;
            c67 c67Var = (c67) this.f27166o;
            this.f27165n = true;
            objMo5o = zh6Var.mo5o(c67Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            objMo5o = obj;
        }
        qq7 qq7Var = (qq7) objMo5o;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM12438c = y57Var.m12438c(this.f27167p, (t07) this.f27169r);
        dc9 dc9Var = dc9.f5870a;
        if (!zM12438c) {
            return dc9Var;
        }
        if (qq7Var instanceof pq7) {
            e57 e57Var = (e57) ((pq7) qq7Var).f27693a;
            y57Var.f41363l = e57Var;
            y57Var.f41370s = null;
            y57Var.f41371t = false;
            mg8Var.m7181m(null, z57.m12890a((z57) mg8Var.getValue(), false, false, null, null, null, false, e57Var.f7154d, xb1.m12032L0(e57Var.f7155e, new vk4((byte) 11)), null, 0, null, null, false, false, null, null, false, true, false, false, 851773));
            return dc9Var;
        }
        if (!(qq7Var instanceof nq7)) {
            fr2.m3615n();
            return null;
        }
        InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
        pk5 pk5Var = interfaceC0518ny instanceof pk5 ? (pk5) interfaceC0518ny : null;
        y57Var.f41372u = pk5Var != null && pk5Var.f27406i == 409;
        y57Var.f41371t = true;
        mg8Var.m7181m(null, z57.m12890a((z57) mg8Var.getValue(), false, false, null, null, null, false, null, null, null, 0, null, null, false, false, null, y57Var.f41372u ? jd4.m5641b(mc4.f21573Y9, new Object[0]) : fy4.m3734V((uk5) interfaceC0518ny), false, false, xb1.m12051b0(r00.m9108q0(new String[]{"PREMIUM_REQUIRED", "APPEARANCE_PREMIUM_REQUIRED"}), pk5Var != null ? pk5Var.f27409l : null), false, 753661));
        return dc9Var;
    }

    /* JADX INFO: renamed from: E */
    private final Object m8388E(Object obj) {
        Object objMo5o;
        km2 km2Var = (km2) this.f27166o;
        x77 x77Var = (x77) this.f27168q;
        boolean z = this.f27165n;
        if (!z) {
            yy4.m12769w(obj);
            zh6 zh6Var = x77Var.f39902e;
            this.f27165n = true;
            objMo5o = zh6Var.mo5o(km2Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            objMo5o = obj;
        }
        qq7 qq7Var = (qq7) objMo5o;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM11919g = x77Var.m11919g(this.f27167p);
        mg8 mg8Var = x77Var.f39907j;
        dc9 dc9Var = dc9.f5870a;
        if (!zM11919g) {
            return dc9Var;
        }
        x77Var.f39917t = null;
        if (qq7Var instanceof pq7) {
            C0561p3 c0561p3 = ((y77) this.f27169r).f41459a;
            if (c0561p3 == null) {
                fr2.m3618q("Required value was null.");
                return null;
            }
            y77 y77VarM12491a = y77.m12491a(x77Var.m11918f(C0561p3.m8299a(c0561p3, km2Var.f18258a, km2Var.f18259b, km2Var.f18260c, km2Var.f18261d, null, km2Var.f18262e, null, 8322036)), null, null, null, null, null, null, null, false, false, false, false, null, null, null, null, false, false, null, 2031615);
            mg8Var.getClass();
            mg8Var.m7181m(null, y77VarM12491a);
            return dc9Var;
        }
        if (!(qq7Var instanceof nq7)) {
            fr2.m3615n();
            return null;
        }
        y77 y77Var = (y77) mg8Var.getValue();
        InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
        pk5 pk5Var = interfaceC0518ny instanceof pk5 ? (pk5) interfaceC0518ny : null;
        mg8Var.m7181m(null, y77.m12491a(y77Var, null, null, null, null, null, null, null, false, false, false, false, null, null, z14.m12812k(pk5Var != null ? pk5Var.f27409l : null, "USERNAME_ALREADY_TAKEN") ? a87.f366m : ((y77) mg8Var.getValue()).f41473o, k15.m5960q((uk5) interfaceC0518ny, jd4.m5641b(mc4.f21372L3, new Object[0])), false, false, null, 2047487));
        return dc9Var;
    }

    /* JADX INFO: renamed from: F */
    private final Object m8389F(Object obj) {
        long j = this.f27167p;
        CharSequence charSequence = (CharSequence) this.f27166o;
        p79 p79Var = ((pv8) this.f27169r).f27965a;
        boolean z = this.f27165n;
        if (!z) {
            yy4.m12769w(obj);
            x46 x46Var = (x46) this.f27168q;
            this.f27165n = true;
            a56 a56Var = (a56) x46Var;
            a56Var.getClass();
            if (charSequence.length() == 0 || dx8.m2611d(j)) {
                obj = null;
            } else {
                obj = e65.m2782O(a56Var.f174a, new zs0(a56Var, new z46(charSequence, j, a56Var, null), (nn1) null, (byte) 10), this);
            }
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        dx8 dx8Var = (dx8) obj;
        if (dx8Var != null) {
            long j2 = dx8Var.f6870a;
            if (z14.m12812k(p79Var.m8327d().f37527k, charSequence) && dx8.m2610c(p79Var.m8327d().f37528l, j) && !dx8.m2610c(j2, p79Var.m8327d().f37528l)) {
                p79Var.m8331j(j2);
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: G */
    private final Object m8390G(Object obj) {
        Object objMo37c;
        String str = (String) this.f27166o;
        c39 c39Var = (c39) this.f27169r;
        mg8 mg8Var = c39Var.f3658j;
        boolean z = this.f27165n;
        if (!z) {
            yy4.m12769w(obj);
            gz4 gz4Var = (gz4) this.f27168q;
            this.f27165n = true;
            objMo37c = gz4Var.mo37c(this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo37c == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            objMo37c = obj;
        }
        qq7 qq7Var = (qq7) objMo37c;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM1545w = c39Var.m1545w(this.f27167p);
        dc9 dc9Var = dc9.f5870a;
        if (zM1545w && z14.m12812k(((d39) mg8Var.getValue()).f5469w, str)) {
            c39Var.f3671w = null;
            if (qq7Var instanceof pq7) {
                mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, og0.m8006b(str, ((d39) mg8Var.getValue()).f5471y, (e57) ((pq7) qq7Var).f27693a), null, 0L, null, null, null, false, null, null, null, -16777217, 15));
            }
        }
        return dc9Var;
    }

    /* JADX INFO: renamed from: H */
    private final Object m8391H(Object obj) {
        Object objM839a;
        w29 w29Var = (w29) this.f27169r;
        boolean z = w29Var.f38057c;
        String str = (String) this.f27166o;
        c39 c39Var = (c39) this.f27168q;
        mg8 mg8Var = c39Var.f3658j;
        LinkedHashMap linkedHashMap = c39Var.f3645O;
        boolean z2 = this.f27165n;
        if (!z2) {
            yy4.m12769w(obj);
            t29 t29Var = c39Var.f3650b;
            this.f27165n = true;
            a29 a29Var = (a29) t29Var;
            objM839a = nl8.m7654p0(str) ? b29.m839a() : a29Var.m78d(new bh4(z, a29Var, str, (nn1) null), new y19(2, null, (byte) 0), this);
            ap1 ap1Var = ap1.f1423i;
            if (objM839a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            objM839a = obj;
        }
        qq7 qq7Var = (qq7) objM839a;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM1545w = c39Var.m1545w(this.f27167p);
        dc9 dc9Var = dc9.f5870a;
        if (!zM1545w) {
            return dc9Var;
        }
        linkedHashMap.remove(str);
        c39Var.f3644N.remove(str);
        if (qq7Var instanceof nq7) {
            c39Var.m1535Q(str, new es8(w29Var, (byte) 6));
            mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, qp4.m8865x((uk5) ((nq7) qq7Var).f24238a, jd4.m5641b(mc4.f21747k4, new Object[0])), null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -524289, 15));
        } else {
            c39Var.f3646P.put(str, Boolean.valueOf(z));
        }
        mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, xb1.m12046Y0(linkedHashMap.keySet()), null, null, null, null, null, 0L, null, null, null, false, null, null, null, -1048577, 15));
        return dc9Var;
    }

    /* JADX INFO: renamed from: y */
    private final Object m8392y(Object obj) {
        Object objMo5o;
        bl6 bl6Var;
        xf8 xf8Var;
        long j = this.f27167p;
        zk6 zk6Var = (zk6) this.f27169r;
        al6 al6Var = (al6) this.f27168q;
        boolean z = this.f27165n;
        try {
            if (!z) {
                yy4.m12769w(obj);
                zh6 zh6Var = al6Var.f1024b;
                String str = (String) this.f27166o;
                this.f27165n = true;
                objMo5o = zh6Var.mo5o(str, this);
                ap1 ap1Var = ap1.f1423i;
                if (objMo5o == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                objMo5o = obj;
            }
            qq7 qq7Var = (qq7) objMo5o;
            boolean zM378d = al6Var.m378d(zk6Var, j);
            dc9 dc9Var = dc9.f5870a;
            if (zM378d) {
                mg8 mg8Var = al6Var.f1027e;
                if (qq7Var instanceof pq7) {
                    uk6 uk6Var = (uk6) ((pq7) qq7Var).f27693a;
                    String str2 = uk6Var.f35818a;
                    String str3 = uk6Var.f35819b;
                    String str4 = uk6Var.f35820c;
                    String str5 = uk6Var.f35821d;
                    re9 re9Var = uk6Var.f35822e;
                    bl6Var = new bl6(new nk6(str2, str3, str4, str5, new C0419l9(re9Var.f30389g, re9Var.f30383a, re9Var.f30387e), true), null, 4);
                    xf8Var = null;
                } else {
                    if (!(qq7Var instanceof nq7)) {
                        throw new sf1();
                    }
                    xf8Var = null;
                    bl6Var = new bl6(null, (uk5) ((nq7) qq7Var).f24238a, 2);
                }
                mg8Var.m7181m(xf8Var, bl6Var);
                if (al6Var.m378d(zk6Var, j)) {
                    al6Var.f1031i = xf8Var;
                }
            } else if (al6Var.m378d(zk6Var, j)) {
                al6Var.f1031i = null;
                return dc9Var;
            }
            return dc9Var;
        } catch (Throwable th) {
            if (al6Var.m378d(zk6Var, j)) {
                al6Var.f1031i = null;
            }
            throw th;
        }
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27164m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((C0572pe) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 11:
                return ((C0572pe) mo6u((nn1) obj2, (TextClassifier) obj)).mo7w(dc9Var);
            case 12:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 13:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 15:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 16:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 17:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 19:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 20:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 21:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 22:
                return ((C0572pe) mo6u((nn1) obj2, (xy7) obj)).mo7w(dc9Var);
            case 23:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 24:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 25:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0572pe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f27164m;
        Object obj2 = this.f27169r;
        switch (b) {
            case 0:
                return new C0572pe((C0795ve) this.f27168q, (String) this.f27166o, (String) obj2, this.f27167p, nn1Var, (byte) 0);
            case 1:
                return new C0572pe((x10) this.f27168q, (String) this.f27166o, this.f27167p, (w00) obj2, nn1Var, (byte) 1);
            case 2:
                return new C0572pe((x10) this.f27168q, (String) this.f27166o, (String) obj2, this.f27167p, nn1Var, (byte) 2);
            case 3:
                return new C0572pe((ck0) this.f27168q, (t07) obj2, this.f27167p, nn1Var);
            case 4:
                return new C0572pe((aw3) this.f27168q, (t07) this.f27166o, this.f27167p, (m83) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0572pe c0572pe = new C0572pe((aw3) this.f27166o, (t07) obj2, this.f27167p, nn1Var, (byte) 5);
                c0572pe.f27168q = obj;
                return c0572pe;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0572pe(this.f27168q, obj2, this.f27167p, (String) this.f27166o, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0572pe((er4) this.f27168q, (String) this.f27166o, (dr4) obj2, this.f27167p, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0572pe((eo5) this.f27168q, (ao5) this.f27166o, this.f27167p, (Set) obj2, nn1Var, (byte) 8);
            case 9:
                return new C0572pe((eo5) this.f27168q, (String) this.f27166o, (ao5) obj2, this.f27167p, nn1Var, (byte) 9);
            case 10:
                C0572pe c0572pe2 = new C0572pe((jo5) obj2, nn1Var);
                c0572pe2.f27168q = obj;
                return c0572pe2;
            case 11:
                C0572pe c0572pe3 = new C0572pe((a56) this.f27166o, (CharSequence) obj2, this.f27167p, nn1Var, (byte) 11);
                c0572pe3.f27168q = obj;
                return c0572pe3;
            case 12:
                return new C0572pe((l86) this.f27168q, this.f27167p, (String) this.f27166o, (String) obj2, nn1Var);
            case 13:
                return new C0572pe((sh6) this.f27168q, (String) this.f27166o, (String) obj2, this.f27167p, nn1Var, (byte) 13);
            case 14:
                return new C0572pe((xf8) this.f27168q, (bj6) this.f27166o, (ni6) obj2, this.f27167p, nn1Var, (byte) 14);
            case 15:
                return new C0572pe((al6) this.f27168q, (String) this.f27166o, (zk6) obj2, this.f27167p, nn1Var, (byte) 15);
            case 16:
                return new C0572pe((em6) this.f27168q, (fm6) obj2, (String) this.f27166o, this.f27167p, nn1Var);
            case 17:
                return new C0572pe((ly6) this.f27168q, (t07) this.f27166o, this.f27167p, (iy6) obj2, nn1Var, (byte) 17);
            case 18:
                return new C0572pe((y57) this.f27168q, (String) this.f27166o, this.f27167p, (t07) obj2, nn1Var, (byte) 18);
            case 19:
                return new C0572pe((y57) this.f27168q, (c67) this.f27166o, this.f27167p, (t07) obj2, nn1Var, (byte) 19);
            case 20:
                return new C0572pe((u67) this.f27168q, (yp0) this.f27166o, this.f27167p, (t07) obj2, nn1Var, (byte) 20);
            case 21:
                return new C0572pe((x77) this.f27168q, (km2) this.f27166o, this.f27167p, (y77) obj2, nn1Var, (byte) 21);
            case 22:
                C0572pe c0572pe4 = new C0572pe((zy7) this.f27166o, this.f27167p, (zj7) obj2, nn1Var);
                c0572pe4.f27168q = obj;
                return c0572pe4;
            case 23:
                return new C0572pe((x46) this.f27168q, (CharSequence) this.f27166o, this.f27167p, (pv8) obj2, nn1Var, (byte) 23);
            case 24:
                return new C0572pe(this.f27168q, obj2, this.f27167p, (String) this.f27166o, nn1Var, (byte) 24);
            case 25:
                return new C0572pe((c39) this.f27168q, (String) this.f27166o, (w29) obj2, this.f27167p, nn1Var, (byte) 25);
            default:
                return new C0572pe((ig9) this.f27168q, (String) this.f27166o, this.f27167p, (String) obj2, this.f27165n, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:318:0x06f0 A[Catch: all -> 0x0766, TryCatch #1 {all -> 0x0766, blocks: (B:312:0x06db, B:329:0x0722, B:335:0x073b, B:337:0x073f, B:316:0x06ea, B:318:0x06f0, B:319:0x06f4, B:321:0x06fa, B:325:0x0709, B:327:0x070e, B:339:0x0743, B:341:0x074b, B:344:0x0751, B:346:0x0757), top: B:487:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:321:0x06fa A[Catch: all -> 0x0766, TryCatch #1 {all -> 0x0766, blocks: (B:312:0x06db, B:329:0x0722, B:335:0x073b, B:337:0x073f, B:316:0x06ea, B:318:0x06f0, B:319:0x06f4, B:321:0x06fa, B:325:0x0709, B:327:0x070e, B:339:0x0743, B:341:0x074b, B:344:0x0751, B:346:0x0757), top: B:487:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:327:0x070e A[Catch: all -> 0x0766, TryCatch #1 {all -> 0x0766, blocks: (B:312:0x06db, B:329:0x0722, B:335:0x073b, B:337:0x073f, B:316:0x06ea, B:318:0x06f0, B:319:0x06f4, B:321:0x06fa, B:325:0x0709, B:327:0x070e, B:339:0x0743, B:341:0x074b, B:344:0x0751, B:346:0x0757), top: B:487:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:335:0x073b A[Catch: all -> 0x0766, TRY_ENTER, TryCatch #1 {all -> 0x0766, blocks: (B:312:0x06db, B:329:0x0722, B:335:0x073b, B:337:0x073f, B:316:0x06ea, B:318:0x06f0, B:319:0x06f4, B:321:0x06fa, B:325:0x0709, B:327:0x070e, B:339:0x0743, B:341:0x074b, B:344:0x0751, B:346:0x0757), top: B:487:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:337:0x073f A[Catch: all -> 0x0766, TryCatch #1 {all -> 0x0766, blocks: (B:312:0x06db, B:329:0x0722, B:335:0x073b, B:337:0x073f, B:316:0x06ea, B:318:0x06f0, B:319:0x06f4, B:321:0x06fa, B:325:0x0709, B:327:0x070e, B:339:0x0743, B:341:0x074b, B:344:0x0751, B:346:0x0757), top: B:487:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:339:0x0743 A[Catch: all -> 0x0766, TryCatch #1 {all -> 0x0766, blocks: (B:312:0x06db, B:329:0x0722, B:335:0x073b, B:337:0x073f, B:316:0x06ea, B:318:0x06f0, B:319:0x06f4, B:321:0x06fa, B:325:0x0709, B:327:0x070e, B:339:0x0743, B:341:0x074b, B:344:0x0751, B:346:0x0757), top: B:487:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:341:0x074b A[Catch: all -> 0x0766, TryCatch #1 {all -> 0x0766, blocks: (B:312:0x06db, B:329:0x0722, B:335:0x073b, B:337:0x073f, B:316:0x06ea, B:318:0x06f0, B:319:0x06f4, B:321:0x06fa, B:325:0x0709, B:327:0x070e, B:339:0x0743, B:341:0x074b, B:344:0x0751, B:346:0x0757), top: B:487:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:342:0x074e  */
    /* JADX WARN: Code duplicated, block: B:344:0x0751 A[Catch: all -> 0x0766, TryCatch #1 {all -> 0x0766, blocks: (B:312:0x06db, B:329:0x0722, B:335:0x073b, B:337:0x073f, B:316:0x06ea, B:318:0x06f0, B:319:0x06f4, B:321:0x06fa, B:325:0x0709, B:327:0x070e, B:339:0x0743, B:341:0x074b, B:344:0x0751, B:346:0x0757), top: B:487:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:346:0x0757 A[Catch: all -> 0x0766, TRY_LEAVE, TryCatch #1 {all -> 0x0766, blocks: (B:312:0x06db, B:329:0x0722, B:335:0x073b, B:337:0x073f, B:316:0x06ea, B:318:0x06f0, B:319:0x06f4, B:321:0x06fa, B:325:0x0709, B:327:0x070e, B:339:0x0743, B:341:0x074b, B:344:0x0751, B:346:0x0757), top: B:487:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:405:0x0849  */
    /* JADX WARN: Code duplicated, block: B:511:0x0708 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:565:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:328:0x0720 -> B:329:0x0722). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r43) {
        /*
            Method dump skipped, instruction units count: 2716
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0572pe.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0572pe(jo5 jo5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27164m = (byte) 10;
        this.f27169r = jo5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0572pe(l86 l86Var, long j, String str, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27164m = (byte) 12;
        this.f27168q = l86Var;
        this.f27167p = j;
        this.f27166o = str;
        this.f27169r = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0572pe(em6 em6Var, fm6 fm6Var, String str, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27164m = (byte) 16;
        this.f27168q = em6Var;
        this.f27169r = fm6Var;
        this.f27166o = str;
        this.f27167p = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0572pe(zy7 zy7Var, long j, zj7 zj7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27164m = (byte) 22;
        this.f27166o = zy7Var;
        this.f27167p = j;
        this.f27169r = zj7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0572pe(ck0 ck0Var, t07 t07Var, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27164m = (byte) 3;
        this.f27168q = ck0Var;
        this.f27169r = t07Var;
        this.f27167p = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0572pe(Object obj, Object obj2, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f27164m = b;
        this.f27166o = obj;
        this.f27169r = obj2;
        this.f27167p = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0572pe(Object obj, Object obj2, long j, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f27164m = b;
        this.f27168q = obj;
        this.f27166o = obj2;
        this.f27167p = j;
        this.f27169r = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0572pe(Object obj, Object obj2, long j, String str, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f27164m = b;
        this.f27168q = obj;
        this.f27169r = obj2;
        this.f27167p = j;
        this.f27166o = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0572pe(Object obj, Object obj2, Object obj3, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f27164m = b;
        this.f27168q = obj;
        this.f27166o = obj2;
        this.f27169r = obj3;
        this.f27167p = j;
    }
}
