package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uf6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f35605m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f35606n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f35607o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f35608p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f35609q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f35610r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f35611s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f35612t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf6(vf6 vf6Var, String str, boolean z, tf6 tf6Var, long j, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f35611s = vf6Var;
        this.f35607o = str;
        this.f35608p = z;
        this.f35612t = tf6Var;
        this.f35610r = j;
        this.f35609q = str2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f35605m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((uf6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f35605m;
        Object obj2 = this.f35612t;
        Object obj3 = this.f35611s;
        switch (b) {
            case 0:
                long j = this.f35610r;
                String str = this.f35609q;
                return new uf6((vf6) obj3, this.f35607o, this.f35608p, (tf6) obj2, j, str, nn1Var);
            default:
                long j2 = this.f35610r;
                return new uf6((fr6) obj3, this.f35607o, this.f35608p, this.f35609q, (es6) obj2, j2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0396  */
    /* JADX WARN: Code duplicated, block: B:224:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:226:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:229:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:231:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:285:0x05ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x05e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x05e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x05d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x05d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x05b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0299  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r10v2, types: [pe6] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r11v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM6535b;
        dc9 dc9Var;
        boolean z;
        ?? r10;
        boolean z2;
        ArrayList arrayList;
        ?? pe6Var;
        Iterator it;
        String str;
        List list;
        List arrayList2;
        Iterator it2;
        Long l;
        ?? ValueOf;
        Long l2;
        Long lValueOf;
        ue6 ue6Var;
        List list2;
        ue6 ue6Var2;
        Iterator it3;
        boolean z3;
        dc9 dc9Var2;
        ?? r13;
        List list3;
        int i;
        ?? r27;
        List list4;
        Long lM11204r;
        mg8 mg8Var;
        fr6 fr6Var;
        Object objMo1172s;
        Object value;
        byte b = this.f35605m;
        qo1 qo1Var = this.f27540j;
        boolean z4 = this.f35608p;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f35611s;
        dc9 dc9Var3 = dc9.f5870a;
        String str2 = this.f35607o;
        long j = this.f35610r;
        Object obj3 = this.f35612t;
        switch (b) {
            case 0:
                vf6 vf6Var = (vf6) obj2;
                mg8 mg8Var2 = vf6Var.f36998e;
                boolean z5 = this.f35606n;
                if (!z5) {
                    yy4.m12769w(obj);
                    C0056bf c0056bf = vf6Var.f36995b;
                    this.f35606n = true;
                    objM6535b = ((l49) c0056bf.f41330j).m6535b(str2, z4, this);
                    if (objM6535b == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM6535b = obj;
                }
                qq7 qq7Var = (qq7) objM6535b;
                if (z14.m12812k((tf6) obj3, vf6Var.m11020g())) {
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (!vf6Var.f37001h && vf6Var.f37000g && j == vf6Var.f37003j && z14.m12812k(((xf6) mg8Var2.getValue()).f40243b, str2) && z14.m12812k(((xf6) mg8Var2.getValue()).f40244c, this.f35609q)) {
                        ue6 ue6Var3 = null;
                        vf6Var.f37002i = null;
                        if (qq7Var instanceof nq7) {
                            vf6Var.m11021h((uk5) ((nq7) qq7Var).f24238a);
                        } else {
                            if (!(qq7Var instanceof pq7)) {
                                fr2.m3615n();
                                return null;
                            }
                            f49 f49Var = (f49) ((pq7) qq7Var).f27693a;
                            if (f49Var == null || z14.m12812k(f49Var.f8813a, str2)) {
                                vf6Var.f37004k = true;
                                if (f49Var != null) {
                                    String str3 = f49Var.f8815c;
                                    boolean zM10755S = ul8.m10755S(str3, "WORD_SYNCED", true);
                                    List list5 = f49Var.f8814b;
                                    wn2 wn2Var = wn2.f38991i;
                                    if (list5 == null) {
                                        list5 = wn2Var;
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    Iterator it4 = list5.iterator();
                                    while (it4.hasNext()) {
                                        i49 i49Var = (i49) it4.next();
                                        String string = nl8.m7639L0(i49Var.f13769b).toString();
                                        int length = string.length();
                                        ?? r11 = string;
                                        if (length <= 0) {
                                            r11 = ue6Var3;
                                        }
                                        if (r11 != 0) {
                                            Long lM11204r2 = vz4.m11204r(i49Var.f13768a);
                                            String str4 = i49Var.f13770c;
                                            if (str4 == null || (lM11204r = vz4.m11204r(str4)) == null) {
                                                r13 = ue6Var3;
                                            } else {
                                                long jLongValue = lM11204r.longValue();
                                                if (lM11204r2 != null) {
                                                    r13 = lM11204r;
                                                    if (jLongValue < lM11204r2.longValue()) {
                                                        r13 = ue6Var3;
                                                    }
                                                } else {
                                                    r13 = ue6Var3;
                                                }
                                            }
                                            if (zM10755S) {
                                                List list6 = i49Var.f13771d;
                                                String str5 = i49Var.f13769b;
                                                if (list6 == null) {
                                                    ue6Var2 = ue6Var3;
                                                    it3 = it4;
                                                    z3 = zM10755S;
                                                    dc9Var2 = dc9Var3;
                                                    list3 = wn2Var;
                                                } else {
                                                    ?? r17 = !list6.isEmpty() ? list6 : ue6Var3;
                                                    if (r17 != 0) {
                                                        if (xb1.m12066q0(r17, "", null, null, new ec6((byte) 12), 30).equals(str5)) {
                                                            ArrayList arrayList4 = new ArrayList(r17.size());
                                                            int length2 = str5.length();
                                                            ue6Var2 = ue6Var3;
                                                            int i2 = 0;
                                                            while (true) {
                                                                i = -1;
                                                                if (i2 >= length2) {
                                                                    i2 = -1;
                                                                } else if (vv6.m11133s(str5.charAt(i2))) {
                                                                    i2++;
                                                                }
                                                            }
                                                            int length3 = str5.length() - 1;
                                                            if (length3 >= 0) {
                                                                while (true) {
                                                                    int i3 = length3 - 1;
                                                                    if (!vv6.m11133s(str5.charAt(length3))) {
                                                                        i = length3;
                                                                    } else if (i3 >= 0) {
                                                                        length3 = i3;
                                                                    }
                                                                }
                                                            }
                                                            int i4 = i + 1;
                                                            Iterator it5 = r17.iterator();
                                                            long j2 = -1;
                                                            it3 = it4;
                                                            int length4 = 0;
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    z3 = zM10755S;
                                                                    o49 o49Var = (o49) it5.next();
                                                                    dc9Var2 = dc9Var3;
                                                                    String str6 = o49Var.f24832a;
                                                                    String str7 = o49Var.f24833b;
                                                                    Long lM11204r3 = vz4.m11204r(str6);
                                                                    if (lM11204r3 != null) {
                                                                        long jLongValue2 = lM11204r3.longValue();
                                                                        if (jLongValue2 >= j2) {
                                                                            String str8 = o49Var.f24834c;
                                                                            if (str8 == null) {
                                                                                r27 = ue6Var2;
                                                                            } else {
                                                                                Long lM11204r4 = vz4.m11204r(str8);
                                                                                if (lM11204r4 != null) {
                                                                                    long jLongValue3 = lM11204r4.longValue();
                                                                                    Object obj4 = lM11204r4;
                                                                                    if (jLongValue3 < jLongValue2) {
                                                                                        obj4 = ue6Var2;
                                                                                    }
                                                                                    if (obj4 != null) {
                                                                                        r27 = obj4;
                                                                                    }
                                                                                }
                                                                            }
                                                                            int iMax = Math.max(length4, i2);
                                                                            int i5 = i2;
                                                                            int iMin = Math.min(str7.length() + length4, i4);
                                                                            if (iMin > iMax) {
                                                                                arrayList4.add(new yf6(str5.substring(iMax, iMin), jLongValue2, (Long) r27, 8));
                                                                            }
                                                                            length4 += str7.length();
                                                                            zM10755S = z3;
                                                                            i2 = i5;
                                                                            dc9Var3 = dc9Var2;
                                                                            j2 = jLongValue2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    z3 = zM10755S;
                                                                    list4 = arrayList4;
                                                                }
                                                            }
                                                        } else {
                                                            ue6Var2 = ue6Var3;
                                                            it3 = it4;
                                                            z3 = zM10755S;
                                                            list4 = wn2Var;
                                                        }
                                                        dc9Var2 = dc9Var3;
                                                        list3 = list4;
                                                    } else {
                                                        ue6Var2 = ue6Var3;
                                                        it3 = it4;
                                                        z3 = zM10755S;
                                                        dc9Var2 = dc9Var3;
                                                    }
                                                    list3 = wn2Var;
                                                }
                                            } else {
                                                ue6Var2 = ue6Var3;
                                                it3 = it4;
                                                z3 = zM10755S;
                                                dc9Var2 = dc9Var3;
                                                list3 = wn2Var;
                                            }
                                            ue6Var3 = new ue6(r11, lM11204r2, r13, list3);
                                        } else {
                                            ue6Var2 = ue6Var3;
                                            it3 = it4;
                                            z3 = zM10755S;
                                            dc9Var2 = dc9Var3;
                                        }
                                        if (ue6Var3 != null) {
                                            arrayList3.add(ue6Var3);
                                        }
                                        it4 = it3;
                                        zM10755S = z3;
                                        ue6Var3 = ue6Var2;
                                        dc9Var3 = dc9Var2;
                                    }
                                    ?? r18 = ue6Var3;
                                    boolean z6 = zM10755S;
                                    dc9Var = dc9Var3;
                                    if (arrayList3.isEmpty()) {
                                        pe6Var = r18;
                                        z = true;
                                    } else {
                                        if (z6 || ul8.m10755S(str3, "LINE_SYNCED", true)) {
                                            if (!arrayList3.isEmpty()) {
                                                int size = arrayList3.size();
                                                int i6 = 0;
                                                while (true) {
                                                    if (i6 < size) {
                                                        Object obj5 = arrayList3.get(i6);
                                                        i6++;
                                                        if (((ue6) obj5).f35563b == null) {
                                                            z2 = false;
                                                        }
                                                    }
                                                }
                                            }
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        int i7 = 10;
                                        if (z2) {
                                            List listM12032L0 = xb1.m12032L0(arrayList3, new vk4((byte) 5));
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            Iterator it6 = listM12032L0.iterator();
                                            while (true) {
                                                String str9 = "Required value was null.";
                                                if (it6.hasNext()) {
                                                    Object next = it6.next();
                                                    Long l3 = ((ue6) next).f35563b;
                                                    if (l3 != null) {
                                                        Long lValueOf2 = Long.valueOf(l3.longValue());
                                                        Object arrayList5 = linkedHashMap.get(lValueOf2);
                                                        if (arrayList5 == null) {
                                                            arrayList5 = new ArrayList();
                                                            linkedHashMap.put(lValueOf2, arrayList5);
                                                        }
                                                        ((List) arrayList5).add(next);
                                                    } else {
                                                        fr2.m3618q("Required value was null.");
                                                    }
                                                } else {
                                                    arrayList = new ArrayList(linkedHashMap.size());
                                                    Iterator it7 = linkedHashMap.entrySet().iterator();
                                                    while (true) {
                                                        if (it7.hasNext()) {
                                                            Map.Entry entry = (Map.Entry) it7.next();
                                                            long jLongValue4 = ((Number) entry.getKey()).longValue();
                                                            List list7 = (List) entry.getValue();
                                                            if (list7.size() == 1) {
                                                                ue6Var = (ue6) xb1.m12029I0(list7);
                                                                it = it7;
                                                                str = str9;
                                                            } else {
                                                                if (list7.isEmpty()) {
                                                                    it = it7;
                                                                    str = str9;
                                                                    list = list7;
                                                                    arrayList2 = wn2Var;
                                                                } else {
                                                                    Iterator it8 = list7.iterator();
                                                                    while (true) {
                                                                        if (!it8.hasNext()) {
                                                                            it = it7;
                                                                            str = str9;
                                                                            list = list7;
                                                                            arrayList2 = wn2Var;
                                                                        } else if (!((ue6) it8.next()).f35565d.isEmpty()) {
                                                                            arrayList2 = new ArrayList();
                                                                            int i8 = 0;
                                                                            for (Object obj6 : list7) {
                                                                                int i9 = i8 + 1;
                                                                                if (i8 < 0) {
                                                                                    zl5.m13018R();
                                                                                    throw r18;
                                                                                }
                                                                                ue6 ue6Var4 = (ue6) obj6;
                                                                                List listM13004D = ue6Var4.f35565d;
                                                                                if (listM13004D.isEmpty()) {
                                                                                    listM13004D = zl5.m13004D(new yf6(ue6Var4.f35562a, jLongValue4, (Long) null, 4));
                                                                                }
                                                                                Iterator it9 = it7;
                                                                                ArrayList arrayList6 = new ArrayList(yb1.m12566V(listM13004D, i7));
                                                                                Iterator it10 = listM13004D.iterator();
                                                                                int i10 = 0;
                                                                                while (it10.hasNext()) {
                                                                                    Object next2 = it10.next();
                                                                                    int i11 = i10 + 1;
                                                                                    if (i10 < 0) {
                                                                                        zl5.m13018R();
                                                                                        throw r18;
                                                                                    }
                                                                                    Iterator it11 = it10;
                                                                                    yf6 yf6Var = (yf6) next2;
                                                                                    String str10 = str9;
                                                                                    if (i8 >= list7.size() - 1 || i10 != listM13004D.size() - 1) {
                                                                                        list2 = list7;
                                                                                    } else {
                                                                                        list2 = list7;
                                                                                        yf6Var = new yf6(yf6Var.f41815a + "\n", yf6Var.f41816b, yf6Var.f41817c, yf6Var.f41818d);
                                                                                    }
                                                                                    arrayList6.add(yf6Var);
                                                                                    list7 = list2;
                                                                                    i10 = i11;
                                                                                    it10 = it11;
                                                                                    str9 = str10;
                                                                                }
                                                                                xb1.m12045Y(arrayList2, arrayList6);
                                                                                it7 = it9;
                                                                                i8 = i9;
                                                                                i7 = 10;
                                                                            }
                                                                            it = it7;
                                                                            str = str9;
                                                                            list = list7;
                                                                        }
                                                                    }
                                                                }
                                                                String strM12066q0 = xb1.m12066q0(list, "\n", null, null, new ec6((byte) 13), 30);
                                                                Long lValueOf3 = Long.valueOf(jLongValue4);
                                                                if (list.isEmpty()) {
                                                                    it2 = list.iterator();
                                                                    if (it2.hasNext()) {
                                                                        l = ((ue6) it2.next()).f35564c;
                                                                        if (l != null) {
                                                                            ValueOf = Long.valueOf(l.longValue());
                                                                            while (true) {
                                                                                if (it2.hasNext()) {
                                                                                    l2 = ((ue6) it2.next()).f35564c;
                                                                                    if (l2 != null) {
                                                                                        lValueOf = Long.valueOf(l2.longValue());
                                                                                        if (ValueOf.compareTo(lValueOf) < 0) {
                                                                                            ValueOf = lValueOf;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    ue6Var = new ue6(strM12066q0, lValueOf3, ValueOf, arrayList2);
                                                                                }
                                                                            }
                                                                        }
                                                                        fr2.m3618q(str);
                                                                    } else {
                                                                        bf2.m1136e();
                                                                    }
                                                                } else {
                                                                    Iterator it12 = list.iterator();
                                                                    while (true) {
                                                                        if (!it12.hasNext()) {
                                                                            it2 = list.iterator();
                                                                            if (it2.hasNext()) {
                                                                                l = ((ue6) it2.next()).f35564c;
                                                                                if (l != null) {
                                                                                    ValueOf = Long.valueOf(l.longValue());
                                                                                    while (true) {
                                                                                        if (it2.hasNext()) {
                                                                                            l2 = ((ue6) it2.next()).f35564c;
                                                                                            if (l2 != null) {
                                                                                                lValueOf = Long.valueOf(l2.longValue());
                                                                                                if (ValueOf.compareTo(lValueOf) < 0) {
                                                                                                    ValueOf = lValueOf;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                fr2.m3618q(str);
                                                                            } else {
                                                                                bf2.m1136e();
                                                                            }
                                                                        } else if (((ue6) it12.next()).f35564c == null) {
                                                                            ValueOf = r18;
                                                                        }
                                                                        ue6Var = new ue6(strM12066q0, lValueOf3, ValueOf, arrayList2);
                                                                    }
                                                                }
                                                            }
                                                            arrayList.add(ue6Var);
                                                            it7 = it;
                                                            str9 = str;
                                                            i7 = 10;
                                                        } else {
                                                            z = true;
                                                        }
                                                    }
                                                }
                                                return r18;
                                            }
                                        }
                                        z = true;
                                        arrayList = new ArrayList(yb1.m12566V(arrayList3, 10));
                                        int size2 = arrayList3.size();
                                        int i12 = 0;
                                        ?? r19 = r18;
                                        while (i12 < size2) {
                                            Object obj7 = arrayList3.get(i12);
                                            i12++;
                                            ?? r12 = r19;
                                            arrayList.add(new ue6(((ue6) obj7).f35562a, r12, r12, wn2Var));
                                            r19 = 0;
                                        }
                                        pe6Var = new pe6(arrayList, z2, f49Var.f8816d, f49Var.f8817e);
                                    }
                                    r10 = pe6Var;
                                } else {
                                    z = true;
                                    dc9Var = dc9Var3;
                                    r10 = 0;
                                }
                                boolean z7 = (vf6Var.f37005l == sf6.f32216j || r10 != 0) ? z : false;
                                mg8Var2.m7181m(null, xf6.m12125a((xf6) mg8Var2.getValue(), z7 ? ((xf6) mg8Var2.getValue()).f40242a : bf6.f2585i, z7, false, null, r10, 6));
                            } else {
                                vf6Var.m11021h(new rk5("Lyrics belong to another track"));
                            }
                        }
                    } else {
                        dc9Var = dc9Var3;
                    }
                    return dc9Var;
                }
                vf6Var.m11016c();
                return dc9Var3;
            default:
                fr6 fr6Var2 = (fr6) obj2;
                mg8 mg8Var3 = fr6Var2.f9881l;
                boolean z8 = this.f35606n;
                if (!z8) {
                    yy4.m12769w(obj);
                    this.f35606n = true;
                    mg8Var = mg8Var3;
                    fr6Var = fr6Var2;
                    objMo1172s = fr6Var2.f9871b.mo1172s(this.f35607o, new Integer(1), Boolean.valueOf(z4), this.f35609q, (es6) obj3, this);
                    if (objMo1172s == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z8) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    fr6Var = fr6Var2;
                    objMo1172s = obj;
                    mg8Var = mg8Var3;
                }
                qq7 qq7Var2 = (qq7) objMo1172s;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (fr6Var.m3631f(j, str2)) {
                    if (qq7Var2 instanceof nq7) {
                        while (true) {
                            Object value2 = mg8Var.getValue();
                            mg8 mg8Var4 = mg8Var;
                            if (!mg8Var4.m7179k(value2, fs6.m3650b((fs6) value2, null, null, null, null, false, false, 0L, null, false, false, false, false, false, jd4.m5641b(mc4.f21401N2, new Object[0]), false, false, false, null, false, null, false, null, false, null, null, false, 268418815))) {
                                mg8Var = mg8Var4;
                            }
                        }
                    } else {
                        mg8 mg8Var5 = mg8Var;
                        if (!(qq7Var2 instanceof pq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        cl6 cl6Var = (cl6) ((pq7) qq7Var2).f27693a;
                        kx5 kx5Var = cl6Var.f4618b;
                        int i13 = kx5Var.f18782c;
                        int i14 = kx5Var.f18784e;
                        if (i13 != 1) {
                            do {
                                value = mg8Var5.getValue();
                            } while (!mg8Var5.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, jd4.m5641b(mc4.f21401N2, new Object[0]), false, false, false, null, false, null, false, null, false, null, null, false, 268418815)));
                        } else {
                            fr6Var.f9890u = 1;
                            fr6Var.f9891v = i14;
                            fr6Var.f9887r = (es6) obj3;
                            while (true) {
                                Object value3 = mg8Var5.getValue();
                                fs6 fs6Var = (fs6) value3;
                                jk4 jk4Var = cl6Var.f4617a;
                                boolean z9 = cl6Var.f4623g;
                                ArrayList arrayListM10870B = v15.m10870B(kx5Var.f18780a);
                                long j3 = kx5Var.f18781b;
                                Long l4 = cl6Var.f4619c;
                                boolean z10 = kx5Var.f18782c < i14;
                                boolean z11 = cl6Var.f4620d;
                                kx5 kx5Var2 = kx5Var;
                                if (!mg8Var5.m7179k(value3, fs6.m3650b(fs6Var, jk4Var, arrayListM10870B, null, null, false, false, j3, l4, false, false, false, z10, false, null, z11, false, false, null, false, null, false, null, z11, cl6Var.f4621e, cl6Var.f4622f, z9, 16723516))) {
                                    kx5Var = kx5Var2;
                                } else if (!cl6Var.f4620d) {
                                    fr6Var.m3637p(str2, j, cl6Var.f4617a);
                                }
                            }
                        }
                    }
                }
                return dc9Var3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf6(fr6 fr6Var, String str, boolean z, String str2, es6 es6Var, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f35611s = fr6Var;
        this.f35607o = str;
        this.f35608p = z;
        this.f35609q = str2;
        this.f35612t = es6Var;
        this.f35610r = j;
    }
}
