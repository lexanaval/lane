package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: c4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0081c4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f3675m;

    /* JADX INFO: renamed from: n */
    public boolean f3676n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f3677o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f3678p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f3679q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f3680r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0081c4(boolean z, long j, long j2, bz0 bz0Var, w73 w73Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f3675m = (byte) 2;
        this.f3676n = z;
        this.f3678p = j;
        this.f3679q = j2;
        this.f3680r = bz0Var;
        this.f3677o = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f3675m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((C0081c4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 1:
                return ((C0081c4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 2:
                ((C0081c4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 3:
                return ((C0081c4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 4:
                return ((C0081c4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0081c4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0081c4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0081c4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                return ((C0081c4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f3675m;
        Object obj2 = this.f3677o;
        Object obj3 = this.f3680r;
        switch (b) {
            case 0:
                long j = this.f3679q;
                return new C0081c4((C0120d4) obj3, this.f3678p, (String) obj2, j, nn1Var, (byte) 0);
            case 1:
                return new C0081c4((x10) obj3, (String) obj2, this.f3678p, this.f3679q, nn1Var, (byte) 1);
            case 2:
                return new C0081c4(this.f3676n, this.f3678p, this.f3679q, (bz0) obj3, (w73) obj2, nn1Var);
            case 3:
                return new C0081c4((y60) obj3, (fb4) obj2, this.f3678p, this.f3679q, nn1Var, (byte) 3);
            case 4:
                long j2 = this.f3679q;
                return new C0081c4((ej3) obj3, this.f3678p, (String) obj2, j2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0081c4((qw3) obj3, (String) obj2, this.f3678p, this.f3679q, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0081c4((c39) obj3, this.f3678p, this.f3679q, (pd4) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0081c4((c39) obj3, (String) obj2, this.f3678p, this.f3679q, nn1Var, (byte) 7);
            default:
                return new C0081c4((c39) obj3, this.f3678p, this.f3679q, (x29) obj2, nn1Var, (byte) 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:245:0x062a  */
    /* JADX WARN: Code duplicated, block: B:372:0x0971  */
    /* JADX WARN: Code duplicated, block: B:47:0x012a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v41 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object objM5070h;
        Object obj2;
        C0932z3 c0932z3;
        Object objM1414b;
        Object value;
        Object value2;
        o20 o20Var;
        z00 z00Var;
        long j;
        Object objM1577c;
        Object value3;
        boolean z;
        Object objM10008g;
        long j2;
        Object objM1520B;
        ?? r13;
        long jM7754m;
        LinkedHashMap linkedHashMap;
        long j3;
        boolean z2;
        m19 m19Var;
        boolean z3;
        pd4 pd4VarM8383a;
        Object objM76b;
        Object obj3;
        pd4 pd4Var;
        Object objM1520B2;
        boolean z4;
        byte b = this.f3675m;
        qo1 qo1Var = this.f27540j;
        ap1 ap1Var = ap1.f1423i;
        Object obj4 = this.f3680r;
        Object obj5 = this.f3677o;
        dc9 dc9Var = dc9.f5870a;
        long j4 = this.f3678p;
        long j5 = this.f3679q;
        switch (b) {
            case 0:
                C0120d4 c0120d4 = (C0120d4) obj4;
                id0 id0Var = c0120d4.f5476c;
                boolean z5 = this.f3676n;
                if (!z5) {
                    yy4.m12769w(obj);
                    ig9 ig9Var = c0120d4.f5475b;
                    this.f3676n = true;
                    objM5070h = ig9.m5070h(ig9Var, this);
                    if (objM5070h == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM5070h = obj;
                }
                qq7 qq7Var = (qq7) objM5070h;
                if (c0120d4.f5477d && c0120d4.f5481h == j4 && z14.m12812k(id0Var.m5004m(), (String) obj5) && id0Var.m5005n() == j5) {
                    mg8 mg8Var = c0120d4.f5482i;
                    if (qq7Var instanceof pq7) {
                        obj2 = null;
                        c0932z3 = new C0932z3((C0561p3) ((pq7) qq7Var).f27693a, (uk5) null, 4);
                    } else {
                        obj2 = null;
                        if (!(qq7Var instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        c0932z3 = new C0932z3((C0561p3) null, (uk5) ((nq7) qq7Var).f24238a, 1);
                    }
                    mg8Var.getClass();
                    mg8Var.m7181m(obj2, c0932z3);
                }
                return dc9Var;
            case 1:
                x10 x10Var = (x10) obj4;
                mg8 mg8Var2 = x10Var.f39541e;
                boolean z6 = this.f3676n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                        objM1414b = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                c02 c02Var = x10Var.f39538b;
                String str = (String) obj5;
                this.f3676n = true;
                objM1414b = c02Var.m1414b(str, new a02(c02Var, str, null, (byte) 1), this);
                if (objM1414b == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var2 = (qq7) objM1414b;
                if (x10Var.m11759a(j4) && j5 == x10Var.f39544h) {
                    if (qq7Var2 instanceof pq7) {
                        do {
                            value2 = mg8Var2.getValue();
                            o20Var = (o20) value2;
                            z00Var = (z00) ((pq7) qq7Var2).f27693a;
                            j = z00Var.f42559b;
                            if (j < 0) {
                                j = 0;
                            }
                        } while (!mg8Var2.m7179k(value2, o20.m7795a(o20Var, false, new Long(j), z00Var.f42558a, null, false, false, null, false, null, false, false, null, null, null, 57313)));
                    } else {
                        if (!(qq7Var2 instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        do {
                            value = mg8Var2.getValue();
                        } while (!mg8Var2.m7179k(value, o20.m7795a((o20) value, false, null, null, null, false, false, null, false, null, false, false, jd4.m5641b(mc4.f21296G2, new Object[0]), null, null, 57341)));
                    }
                }
                return dc9Var;
            case 2:
                yy4.m12769w(obj);
                if (this.f3676n && j4 != j5) {
                    ((bz0) obj4).m1381a((w73) obj5);
                }
                return dc9Var;
            case 3:
                y60 y60Var = (y60) obj4;
                boolean z7 = this.f3676n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        objM1577c = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f3676n = true;
                objM1577c = y60Var.f41394b.m1577c((fb4) obj5, this);
                if (objM1577c == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var3 = (qq7) objM1577c;
                if (qq7Var3 instanceof pq7) {
                    if (y60Var.m12450v(j4) && y60Var.f41408p == j5) {
                        mg8 mg8Var3 = y60Var.f41396d;
                        do {
                            value3 = mg8Var3.getValue();
                        } while (!mg8Var3.m7179k(value3, n60.m7419a((n60) value3, null, null, null, false, null, (Boolean) ((pq7) qq7Var3).f27693a, false, null, false, false, null, 0L, false, 16319)));
                    }
                } else if (!(qq7Var3 instanceof nq7)) {
                    fr2.m3615n();
                    return null;
                }
                return dc9Var;
            case 4:
                ej3 ej3Var = (ej3) obj4;
                boolean z8 = this.f3676n;
                if (!z8) {
                    yy4.m12769w(obj);
                    m83 m83Var = ej3Var.f7827r;
                    Long l = new Long(j4);
                    this.f3676n = true;
                    if (m83Var.mo5o(l, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z8) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                if (ej3Var.f7795C && z14.m12812k(ej3Var.f7812c.mo240b(), (String) obj5) && ej3Var.f7793A == j5) {
                    ej3Var.f7834y = null;
                    if (ej3Var.m2950i()) {
                        ej3Var.m2954m();
                    } else {
                        xf8 xf8Var = ej3Var.f7830u;
                        if (xf8Var != null) {
                            z = true;
                            if (xf8Var.mo892g()) {
                                ej3Var.m2954m();
                            }
                        } else {
                            z = true;
                        }
                        ej3Var.f7835z = ((Number) ej3Var.f7825p.mo240b()).longValue() + 30000;
                        ej3.m2941d(ej3Var, false, z, false, 4);
                    }
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                String str2 = (String) obj5;
                qw3 qw3Var = (qw3) obj4;
                boolean z9 = this.f3676n;
                if (!z9) {
                    yy4.m12769w(obj);
                    t17 t17Var = (t17) qw3Var.f29457r;
                    this.f3676n = true;
                    objM10008g = t17Var.m10008g(str2, this);
                    if (objM10008g == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z9) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM10008g = obj;
                }
                qq7 qq7Var4 = (qq7) objM10008g;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (qw3Var.f29445f == j4 && qw3Var.f29446g == j5 && qw3Var.f29444e && z14.m12812k((String) qw3Var.f29461v, str2)) {
                    if ((qq7Var4 instanceof nq7) && (((nq7) qq7Var4).f24238a instanceof w07)) {
                        qw3Var.m8979h();
                    } else {
                        qw3Var.f29463x = Boolean.valueOf(qq7Var4 instanceof pq7);
                        qw3Var.m8986o();
                    }
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                pd4 pd4Var2 = (pd4) obj5;
                String str3 = pd4Var2.f27138a;
                c39 c39Var = (c39) obj4;
                mg8 mg8Var4 = c39Var.f3658j;
                LinkedHashMap linkedHashMap2 = c39Var.f3636F;
                boolean z10 = this.f3676n;
                if (z10) {
                    if (z10) {
                        yy4.m12769w(obj);
                        objM1520B = obj;
                        j2 = j5;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                if (c39Var.m1545w(j4)) {
                    j2 = j5;
                    if (j2 == c39Var.f3634D) {
                        oh8 oh8Var = new oh8(c39Var, pd4Var2, null, (byte) 3);
                        this.f3676n = true;
                        objM1520B = c39Var.m1520B(oh8Var, this);
                        if (objM1520B == ap1Var) {
                            return ap1Var;
                        }
                    }
                    return dc9Var;
                }
                dc9Var = dc9Var;
                return dc9Var;
                qq7 qq7Var5 = (qq7) objM1520B;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (c39Var.m1545w(j4) && j2 == c39Var.f3634D) {
                    c39Var.f3633C = null;
                    if (qq7Var5 instanceof pq7) {
                        linkedHashMap2.remove(str3);
                        pd4 pd4VarM1543u = c39Var.m1543u(str3);
                        if (pd4VarM1543u != null) {
                            pd4Var2 = pd4VarM1543u;
                        }
                        LinkedHashMap linkedHashMap3 = c39Var.f3645O;
                        LinkedHashSet linkedHashSet = c39Var.f3639I;
                        LinkedHashMap linkedHashMap4 = c39Var.f3647Q;
                        LinkedHashMap linkedHashMap5 = c39Var.f3648R;
                        d39 d39Var = (d39) mg8Var4.getValue();
                        String str4 = pd4Var2.f27148k;
                        String str5 = pd4Var2.f27138a;
                        boolean z11 = str4 == null;
                        Collection collection = wn2.f38991i;
                        if (z11) {
                            l19 l19Var = (l19) d39Var.f5457k.get(str5);
                            Collection collection2 = l19Var != null ? l19Var.f18945b : null;
                            if (collection2 == null) {
                                collection2 = collection;
                            }
                            LinkedHashMap linkedHashMap6 = (LinkedHashMap) linkedHashMap5.get(str5);
                            Collection collectionValues = linkedHashMap6 != null ? linkedHashMap6.values() : null;
                            if (collectionValues != null) {
                                collection = collectionValues;
                            }
                            ArrayList arrayListM12073x0 = xb1.m12073x0(collection2, collection);
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList = new ArrayList();
                            int size = arrayListM12073x0.size();
                            int i = 0;
                            while (i < size) {
                                int i2 = size;
                                Object obj6 = arrayListM12073x0.get(i);
                                int i3 = i + 1;
                                if (hashSet.add(((pd4) obj6).f27138a)) {
                                    arrayList.add(obj6);
                                }
                                size = i2;
                                i = i3;
                            }
                            r13 = arrayList;
                        } else {
                            r13 = collection;
                        }
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet(s05.m9521t(1));
                        linkedHashSet2.add(new String[]{str5}[0]);
                        Iterator it = r13.iterator();
                        while (it.hasNext()) {
                            linkedHashSet2.add(((pd4) it.next()).f27138a);
                        }
                        xb1.m12045Y(c39Var.f3638H, linkedHashSet2);
                        if (z11 != 0) {
                            linkedHashSet.add(str5);
                            jM7754m = nv4.m7754m(Math.max(pd4Var2.f27144g, r13.size()), 0L, 9223372036854775806L) + 1;
                        } else {
                            jM7754m = 1;
                        }
                        xf8 xf8Var2 = c39Var.f3669u;
                        if (xf8Var2 != null) {
                            xf8Var2.mo895i(null);
                        }
                        c39Var.f3669u = null;
                        c39Var.f3661m++;
                        int i4 = c39Var.f3664p - 1;
                        c39Var.f3664p = i4 < 0 ? 0 : i4;
                        String str6 = str4 == null ? str5 : str4;
                        p34 p34Var = (p34) c39Var.f3640J.remove(str6);
                        if (p34Var != null) {
                            p34Var.mo895i(null);
                        }
                        LinkedHashMap linkedHashMap7 = c39Var.f3642L;
                        Long l2 = (Long) linkedHashMap7.get(str6);
                        linkedHashMap7.put(str6, Long.valueOf((l2 != null ? l2.longValue() : 0L) + 1));
                        c39Var.f3643M.remove(str6);
                        LinkedHashMap linkedHashMap8 = c39Var.f3641K;
                        if (z11 != 0) {
                            linkedHashMap8.remove(str6);
                            linkedHashMap5.remove(str6);
                            j3 = jM7754m;
                            linkedHashMap = linkedHashMap4;
                        } else {
                            Integer num = (Integer) linkedHashMap8.get(str6);
                            int iIntValue = (num != null ? num.intValue() : 0) - 1;
                            if (iIntValue < 0) {
                                iIntValue = 0;
                            }
                            linkedHashMap8.put(str6, Integer.valueOf(iIntValue));
                            linkedHashMap = linkedHashMap4;
                            pd4 pd4Var3 = (pd4) linkedHashMap.get(str6);
                            j3 = jM7754m;
                            if (pd4Var3 != null) {
                                long j6 = pd4Var3.f27144g - 1;
                                linkedHashMap.put(str6, pd4.m8383a(pd4Var3, 0L, j6 < 0 ? 0L : j6, false, 65471));
                            }
                        }
                        Iterator it2 = linkedHashSet2.iterator();
                        while (it2.hasNext()) {
                            String str7 = (String) it2.next();
                            p34 p34Var2 = (p34) c39Var.f3644N.remove(str7);
                            Iterator it3 = it2;
                            if (p34Var2 != null) {
                                p34Var2.mo895i(null);
                            }
                            linkedHashMap3.remove(str7);
                            c39Var.f3646P.remove(str7);
                            linkedHashMap.remove(str7);
                            Iterator it4 = linkedHashMap5.values().iterator();
                            while (it4.hasNext()) {
                                ((LinkedHashMap) it4.next()).remove(str7);
                            }
                            it2 = it3;
                        }
                        m19 m19Var2 = d39Var.f5460n;
                        if (m19Var2 != null) {
                            String str8 = m19Var2.f20687d;
                            String str9 = m19Var2.f20684a;
                            if (z11 ? z14.m12812k(str9, str5) : z14.m12812k(str8, str5) || (str8 == null && z14.m12812k(str9, str4) && z14.m12812k(m19Var2.f20685b, pd4Var2.f27141d))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            xf8 xf8Var3 = c39Var.f3631A;
                            if (xf8Var3 != null) {
                                xf8Var3.mo895i(null);
                            }
                            c39Var.f3631A = null;
                        }
                        List list = d39Var.f5448b;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj7 : list) {
                            if (!c39Var.m1546x((pd4) obj7)) {
                                arrayList2.add(obj7);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayList2, 10));
                        int size2 = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj8 = arrayList2.get(i5);
                            int i6 = i5 + 1;
                            pd4 pd4Var4 = (pd4) obj8;
                            if (z11 == 0 && z14.m12812k(pd4Var4.f27138a, str4)) {
                                long j7 = pd4Var4.f27144g - 1;
                                pd4VarM8383a = pd4.m8383a(pd4Var4, 0L, j7 < 0 ? 0L : j7, false, 65471);
                            } else {
                                pd4VarM8383a = pd4Var4;
                            }
                            arrayList3.add(pd4VarM8383a);
                            size2 = size2;
                            i5 = i6;
                        }
                        Map map = d39Var.f5457k;
                        LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                        for (Map.Entry entry : map.entrySet()) {
                            if (!linkedHashSet.contains((String) entry.getKey())) {
                                linkedHashMap9.put(entry.getKey(), entry.getValue());
                            }
                        }
                        LinkedHashMap linkedHashMap10 = new LinkedHashMap(s05.m9521t(linkedHashMap9.size()));
                        Iterator it5 = linkedHashMap9.entrySet().iterator();
                        while (it5.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it5.next();
                            Object key = entry2.getKey();
                            String str10 = (String) entry2.getKey();
                            l19 l19Var2 = (l19) entry2.getValue();
                            List list2 = l19Var2.f18945b;
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj9 : list2) {
                                LinkedHashMap linkedHashMap11 = linkedHashMap3;
                                Iterator it6 = it5;
                                if (!c39Var.m1546x((pd4) obj9)) {
                                    arrayList4.add(obj9);
                                }
                                linkedHashMap3 = linkedHashMap11;
                                it5 = it6;
                            }
                            LinkedHashMap linkedHashMap12 = linkedHashMap3;
                            Iterator it7 = it5;
                            l19 l19VarM6488a = l19.m6488a(l19Var2, false, arrayList4, false, false, null, false, 61);
                            if (z14.m12812k(str10, str6)) {
                                l19VarM6488a = l19.m6488a(l19VarM6488a, false, null, false, false, null, false, 35);
                            }
                            linkedHashMap10.put(key, l19VarM6488a);
                            linkedHashMap3 = linkedHashMap12;
                            it5 = it7;
                        }
                        LinkedHashMap linkedHashMap13 = linkedHashMap3;
                        long j8 = d39Var.f5450d - (z11 != 0 ? 1L : 0L);
                        long j9 = j8 < 0 ? 0L : j8;
                        long j10 = d39Var.f5449c - j3;
                        long j11 = j10 < 0 ? 0L : j10;
                        boolean z12 = d39Var.f5456j && ((long) arrayList3.size()) < j9;
                        Set setM12046Y0 = xb1.m12046Y0(linkedHashMap13.keySet());
                        m19 m19Var3 = d39Var.f5460n;
                        if (z2) {
                            m19Var = null;
                            z3 = false;
                        } else {
                            m19Var = m19Var3;
                            z3 = d39Var.f5465s;
                        }
                        String strM5641b = jd4.m5641b(mc4.f21564Y0, new Object[0]);
                        long j12 = d39Var.f5437A + 1;
                        String str11 = d39Var.f5438B;
                        mg8Var4.m7181m(null, d39.m2214b(d39Var, arrayList3, j11, j9, false, false, false, null, null, z12, linkedHashMap10, null, 0L, m19Var, null, null, false, null, z3, null, setM12046Y0, null, null, null, null, null, j12, (str11 == null || linkedHashSet2.contains(str11)) ? null : str11, null, null, false, null, null, strM5641b, 1944836481, 4));
                        c39Var.m1523E(true);
                    } else {
                        dc9Var = dc9Var;
                        if (!(qq7Var5 instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        uk5 uk5Var = (uk5) ((nq7) qq7Var5).f24238a;
                        c39Var.m1522D(uk5Var, str3, linkedHashMap2);
                        mg8Var4.m7181m(null, d39.m2214b((d39) mg8Var4.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, qp4.m8866y(uk5Var, jd4.m5641b(mc4.f21475S1, new Object[0])), null, null, -1, 12));
                    }
                } else {
                    dc9Var = dc9Var;
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                c39 c39Var2 = (c39) obj4;
                LinkedHashMap linkedHashMap14 = c39Var2.f3647Q;
                mg8 mg8Var5 = c39Var2.f3658j;
                boolean z13 = this.f3676n;
                if (z13) {
                    if (z13) {
                        yy4.m12769w(obj);
                        objM76b = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                t29 t29Var = c39Var2.f3650b;
                String str12 = c39Var2.f3666r;
                this.f3676n = true;
                objM76b = ((a29) t29Var).m76b((String) obj5, 1, str12, this);
                if (objM76b == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var6 = (qq7) objM76b;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (c39Var2.m1545w(j4) && j5 == c39Var2.f3661m) {
                    c39Var2.f3669u = null;
                    if (qq7Var6 instanceof pq7) {
                        c39Var2.f3664p = 1;
                        kx5 kx5Var = (kx5) ((pq7) qq7Var6).f27693a;
                        List list3 = kx5Var.f18780a;
                        Iterator it8 = list3.iterator();
                        while (it8.hasNext()) {
                            linkedHashMap14.remove(((pd4) it8.next()).f27138a);
                        }
                        Collection collectionValues2 = linkedHashMap14.values();
                        collectionValues2.getClass();
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj10 : list3) {
                            if (!c39Var2.m1546x((pd4) obj10)) {
                                arrayList5.add(obj10);
                            }
                        }
                        ArrayList arrayListM12073x1 = xb1.m12073x0(collectionValues2, arrayList5);
                        ArrayList arrayList6 = new ArrayList();
                        int size3 = arrayListM12073x1.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj11 = arrayListM12073x1.get(i7);
                            i7++;
                            if (!c39Var2.m1546x((pd4) obj11)) {
                                arrayList6.add(obj11);
                            }
                        }
                        HashSet hashSet2 = new HashSet();
                        ArrayList arrayList7 = new ArrayList();
                        int size4 = arrayList6.size();
                        int i8 = 0;
                        while (i8 < size4) {
                            Object obj12 = arrayList6.get(i8);
                            i8++;
                            if (hashSet2.add(((pd4) obj12).f27138a)) {
                                arrayList7.add(obj12);
                            }
                        }
                        ArrayList arrayList8 = new ArrayList(yb1.m12566V(arrayList7, 10));
                        int size5 = arrayList7.size();
                        int i9 = 0;
                        while (i9 < size5) {
                            Object obj13 = arrayList7.get(i9);
                            i9++;
                            arrayList8.add(c39Var2.m1537S((pd4) obj13));
                        }
                        long jM1527I = c39Var2.m1527I(arrayList8.size(), kx5Var.f18781b, list3);
                        mg8Var5.m7181m(null, d39.m2214b((d39) mg8Var5.getValue(), arrayList8, c39Var2.f3665q ? ((d39) mg8Var5.getValue()).f5449c : jM1527I, jM1527I, false, false, false, null, null, !list3.isEmpty() && kx5Var.f18784e > 1, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -575, 15));
                        int size6 = arrayList8.size();
                        int i10 = 0;
                        do {
                            if (i10 < size6) {
                                obj3 = arrayList8.get(i10);
                                i10++;
                            } else {
                                obj3 = null;
                            }
                            pd4Var = (pd4) obj3;
                            if (!c39Var2.f3667s && c39Var2.f3668t && pd4Var != null && pd4Var.f27144g > 0) {
                                c39Var2.f3667s = true;
                                c39Var2.m1534P(pd4Var.f27138a);
                            }
                        } while (!z14.m12812k(((pd4) obj3).f27138a, c39Var2.f3666r));
                        pd4Var = (pd4) obj3;
                        if (!c39Var2.f3667s) {
                            c39Var2.f3667s = true;
                            c39Var2.m1534P(pd4Var.f27138a);
                        }
                    } else {
                        if (!(qq7Var6 instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        mg8Var5.m7181m(null, d39.m2214b((d39) mg8Var5.getValue(), null, 0L, 0L, false, false, false, qp4.m8865x((uk5) ((nq7) qq7Var6).f24238a, jd4.m5641b(mc4.f21809o2, new Object[0])), null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -177, 15));
                    }
                }
                return dc9Var;
            default:
                x29 x29Var = (x29) obj5;
                c39 c39Var3 = (c39) obj4;
                LinkedHashMap linkedHashMap15 = c39Var3.f3637G;
                mg8 mg8Var6 = c39Var3.f3658j;
                boolean z14 = this.f3676n;
                if (z14) {
                    if (z14) {
                        yy4.m12769w(obj);
                        objM1520B2 = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                if (c39Var3.m1545w(j4) && j5 == c39Var3.f3634D) {
                    oh8 oh8Var2 = new oh8(c39Var3, x29Var, null, (byte) 4);
                    this.f3676n = true;
                    objM1520B2 = c39Var3.m1520B(oh8Var2, this);
                    if (objM1520B2 == ap1Var) {
                        return ap1Var;
                    }
                }
                return dc9Var;
                qq7 qq7Var7 = (qq7) objM1520B2;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (c39Var3.m1545w(j4) && j5 == c39Var3.f3634D) {
                    c39Var3.f3633C = null;
                    n19 n19Var = ((d39) mg8Var6.getValue()).f5445I;
                    if (n19Var != null) {
                        if (!(qq7Var7 instanceof pq7)) {
                            if (qq7Var7 instanceof nq7) {
                                uk5 uk5Var2 = (uk5) ((nq7) qq7Var7).f24238a;
                                c39Var3.m1522D(uk5Var2, x29Var.f39647a, linkedHashMap15);
                                if (z14.m12812k(uk5Var2, qk5.f28926i) || (uk5Var2 instanceof tk5) || (uk5Var2 instanceof rk5)) {
                                    z4 = true;
                                } else {
                                    if (uk5Var2 instanceof pk5) {
                                        int i11 = ((pk5) uk5Var2).f27406i;
                                        if ((500 <= i11 && i11 < 600) || i11 == 408) {
                                            z4 = true;
                                        }
                                    } else if (!z14.m12812k(uk5Var2, sk5.f32500i)) {
                                        fr2.m3615n();
                                    }
                                    z4 = false;
                                }
                                if (!z4) {
                                    x29Var = null;
                                }
                                c39Var3.f3635E = x29Var;
                                mg8Var6.m7181m(null, d39.m2214b((d39) mg8Var6.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, n19.m7403a(n19Var, null, null, false, z4 ? jd4.m5641b(mc4.f21250D1, new Object[0]) : qp4.m8866y(uk5Var2, jd4.m5641b(mc4.f21567Y3, new Object[0])), z4, 7), null, -1, 11));
                            } else {
                                fr2.m3615n();
                            }
                            return null;
                        }
                        linkedHashMap15.remove(x29Var.f39647a);
                        c39Var3.f3635E = null;
                        mg8Var6.m7181m(null, d39.m2214b((d39) mg8Var6.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, jd4.m5641b(mc4.f21244Ca, new Object[0]), -1, 3));
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0081c4(Object obj, long j, String str, long j2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f3675m = b;
        this.f3680r = obj;
        this.f3678p = j;
        this.f3677o = str;
        this.f3679q = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0081c4(Object obj, Object obj2, long j, long j2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f3675m = b;
        this.f3680r = obj;
        this.f3677o = obj2;
        this.f3678p = j;
        this.f3679q = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0081c4(c39 c39Var, long j, long j2, Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f3675m = b;
        this.f3680r = c39Var;
        this.f3678p = j;
        this.f3679q = j2;
        this.f3677o = obj;
    }
}
