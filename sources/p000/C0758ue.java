package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: ue */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0758ue extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f35519m;

    /* JADX INFO: renamed from: n */
    public boolean f35520n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f35521o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f35522p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f35523q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f35524r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f35525s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0758ue(y73 y73Var, long j, ah7 ah7Var, wg7 wg7Var, long j2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f35519m = (byte) 8;
        this.f35524r = y73Var;
        this.f35522p = j;
        this.f35525s = ah7Var;
        this.f35521o = wg7Var;
        this.f35523q = j2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f35519m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                break;
        }
        return ((C0758ue) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f35519m;
        Object obj2 = this.f35525s;
        Object obj3 = this.f35521o;
        Object obj4 = this.f35524r;
        switch (b) {
            case 0:
                return new C0758ue((C0795ve) obj4, (za4) obj2, (String) obj3, this.f35522p, this.f35523q, nn1Var, (byte) 0);
            case 1:
                return new C0758ue(obj4, (String) obj3, obj2, this.f35522p, this.f35523q, nn1Var, (byte) 1);
            case 2:
                return new C0758ue((qn0) obj4, (lo0) obj2, this.f35522p, this.f35523q, (t07) obj3, nn1Var);
            case 3:
                return new C0758ue((cq1) obj4, this.f35522p, (ox5) obj2, this.f35523q, (b45) obj3, nn1Var, (byte) 3);
            case 4:
                return new C0758ue((cq1) obj4, this.f35522p, (ox5) obj2, this.f35523q, (b45) obj3, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0758ue(obj4, (String) obj3, obj2, this.f35522p, this.f35523q, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0758ue((eo5) obj4, (ArrayList) obj2, (ao5) obj3, this.f35522p, this.f35523q, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0758ue((fr6) obj4, (jk4) obj2, (String) obj3, this.f35522p, this.f35523q, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0758ue((y73) obj4, this.f35522p, (ah7) obj2, (wg7) obj3, this.f35523q, nn1Var);
            default:
                return new C0758ue((vv8) obj4, (String) obj3, this.f35522p, this.f35523q, (ef5) obj2, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object objMo5o;
        Object value;
        Object objM12133m;
        Object value2;
        Object value3;
        Object objMo5o2;
        Object value4;
        rn0 rn0Var;
        cm0 cm0Var;
        Object objMo37c;
        Object value5;
        Object objMo37c2;
        Object value6;
        Object objMo5o3;
        Long l;
        String str;
        Object objMo5o4;
        Object value7;
        Object objMo37c3;
        Object value8;
        byte b = this.f35519m;
        qo1 qo1Var = this.f27540j;
        long j = this.f35523q;
        long j2 = this.f35522p;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f35525s;
        Object obj3 = this.f35524r;
        ap1 ap1Var = ap1.f1423i;
        Object obj4 = this.f35521o;
        switch (b) {
            case 0:
                C0795ve c0795ve = (C0795ve) obj3;
                boolean z = this.f35520n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f35520n = true;
                    objMo5o = c0795ve.f36936c.mo5o((za4) obj2, this);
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
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!c0795ve.m11003a(j2, (String) obj4) || c0795ve.f36945l != j || !(qq7Var instanceof pq7)) {
                    return dc9Var;
                }
                mg8 mg8Var = c0795ve.f36939f;
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, C0943ze.m12920a((C0943ze) value, null, null, null, false, false, false, false, null, false, ((Boolean) ((pq7) qq7Var).f27693a).booleanValue(), false, 3071)));
                return dc9Var;
            case 1:
                String str2 = (String) obj4;
                y60 y60Var = (y60) obj3;
                mg8 mg8Var2 = y60Var.f41396d;
                boolean z2 = this.f35520n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        objM12133m = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                c50 c50Var = y60Var.f41394b;
                this.f35520n = true;
                objM12133m = c50Var.f3714c.f14561k.m12133m(dg7.f6138k, str2, this);
                if (objM12133m == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var2 = (qq7) objM12133m;
                if (!z14.m12812k(y60Var.f41403k, (String) obj2) || y60Var.f41410r != j2) {
                    return dc9Var;
                }
                fb4 fb4Var = ((n60) mg8Var2.getValue()).f23308a;
                if (!z14.m12812k(fb4Var != null ? fb4Var.f9151b : null, str2) || !y60Var.m12450v(j)) {
                    return dc9Var;
                }
                if (qq7Var2 instanceof pq7) {
                    do {
                        value3 = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value3, n60.m7419a((n60) value3, null, null, null, false, null, null, false, (Boolean) ((pq7) qq7Var2).f27693a, false, false, null, 0L, false, 15615)));
                    return dc9Var;
                }
                if (!(qq7Var2 instanceof nq7)) {
                    fr2.m3615n();
                    return null;
                }
                do {
                    value2 = mg8Var2.getValue();
                } while (!mg8Var2.m7179k(value2, n60.m7419a((n60) value2, null, null, null, false, null, null, false, null, false, false, jd4.m5641b(mc4.f21872s1, new Object[0]), 0L, false, 13823)));
                return dc9Var;
            case 2:
                qn0 qn0Var = (qn0) obj3;
                boolean z3 = this.f35520n;
                if (!z3) {
                    yy4.m12769w(obj);
                    sn0 sn0Var = qn0Var.f29043j;
                    String str3 = ((lo0) obj2).f20106a;
                    this.f35520n = true;
                    objMo5o2 = sn0Var.mo5o(str3, this);
                    if (objMo5o2 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objMo5o2 = obj;
                }
                qq7 qq7Var3 = (qq7) objMo5o2;
                if (!(qq7Var3 instanceof pq7)) {
                    return dc9Var;
                }
                if (!qn0Var.m8789f(this.f35522p, this.f35523q, (t07) obj4)) {
                    return dc9Var;
                }
                mg8 mg8Var3 = qn0Var.f29045l;
                do {
                    value4 = mg8Var3.getValue();
                    rn0Var = (rn0) value4;
                    cm0Var = rn0Var.f30792p;
                } while (!mg8Var3.m7179k(value4, rn0.m9332a(rn0Var, 0L, null, null, null, null, null, null, false, false, false, false, null, null, null, cm0Var != null ? cm0.m1815a(cm0Var, null, null, null, (or0) ((pq7) qq7Var3).f27693a, 191) : null, 32767)));
                return dc9Var;
            case 3:
                b45 b45Var = (b45) obj4;
                cq1 cq1Var = (cq1) obj3;
                boolean z4 = this.f35520n;
                if (!z4) {
                    yy4.m12769w(obj);
                    y73 y73Var = cq1Var.f4934c;
                    this.f35520n = true;
                    objMo37c = y73Var.mo37c(this);
                    if (objMo37c == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z4) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objMo37c = obj;
                }
                qq7 qq7Var4 = (qq7) objMo37c;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                boolean zM2048d = cq1Var.m2048d(j2, (ox5) obj2);
                mg8 mg8Var4 = cq1Var.f4938g;
                if (!zM2048d || j != cq1Var.f4941j) {
                    return dc9Var;
                }
                cq1Var.f4944m = null;
                if (!(qq7Var4 instanceof pq7)) {
                    if (!(qq7Var4 instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    do {
                        value5 = mg8Var4.getValue();
                    } while (!mg8Var4.m7179k(value5, dq1.m2444a((dq1) value5, null, null, null, false, jd4.m5641b(mc4.f21843q4, new Object[0]), false, null, 79)));
                    return dc9Var;
                }
                long j3 = ((C0561p3) ((pq7) qq7Var4).f27693a).f26715j;
                cq1Var.f4945n = j3;
                if (j3 <= ((Number) cq1Var.f4937f.mo240b()).longValue()) {
                    cq1Var.m2051g(b45Var);
                    return dc9Var;
                }
                while (true) {
                    Object value9 = mg8Var4.getValue();
                    b45 b45Var2 = b45Var;
                    if (mg8Var4.m7179k(value9, dq1.m2444a((dq1) value9, null, null, b45Var2, false, null, false, null, 75))) {
                        return dc9Var;
                    }
                    b45Var = b45Var2;
                }
                break;
            case 4:
                b45 b45Var3 = (b45) obj4;
                cq1 cq1Var2 = (cq1) obj3;
                boolean z5 = this.f35520n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        objMo37c2 = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                y73 y73Var2 = cq1Var2.f4934c;
                this.f35520n = true;
                objMo37c2 = y73Var2.mo37c(this);
                if (objMo37c2 == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var5 = (qq7) objMo37c2;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                boolean zM2048d2 = cq1Var2.m2048d(j2, (ox5) obj2);
                mg8 mg8Var5 = cq1Var2.f4938g;
                if (!zM2048d2 || j != cq1Var2.f4941j) {
                    return dc9Var;
                }
                cq1Var2.f4944m = null;
                if (!(qq7Var5 instanceof pq7)) {
                    if (!(qq7Var5 instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    do {
                        value6 = mg8Var5.getValue();
                    } while (!mg8Var5.m7179k(value6, fm2.m3578a((fm2) value6, null, null, null, false, jd4.m5641b(mc4.f21843q4, new Object[0]), null, false, null, 351)));
                    return dc9Var;
                }
                long j4 = ((C0561p3) ((pq7) qq7Var5).f27693a).f26715j;
                cq1Var2.f4945n = j4;
                if (j4 <= ((Number) cq1Var2.f4937f.mo240b()).longValue()) {
                    cq1Var2.m2051g(b45Var3);
                    return dc9Var;
                }
                while (true) {
                    Object value10 = mg8Var5.getValue();
                    b45 b45Var4 = b45Var3;
                    if (mg8Var5.m7179k(value10, fm2.m3578a((fm2) value10, null, null, b45Var4, false, null, null, false, null, 343))) {
                        return dc9Var;
                    }
                    b45Var3 = b45Var4;
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                qw3 qw3Var = (qw3) obj3;
                boolean z6 = this.f35520n;
                if (!z6) {
                    yy4.m12769w(obj);
                    long j5 = qw3Var.f29450k;
                    this.f35520n = true;
                    if (C0860x5.m11865s(j5, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z6) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                if (!qw3Var.m8973b((String) obj4, (nw3) obj2, this.f35522p, this.f35523q)) {
                    return dc9Var;
                }
                qw3Var.m8978g((String) obj4);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ao5 ao5Var = (ao5) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                eo5 eo5Var = (eo5) obj3;
                LinkedHashMap linkedHashMap = eo5Var.f8082F;
                LinkedHashSet linkedHashSet = eo5Var.f8081E;
                boolean z7 = this.f35520n;
                try {
                    if (!z7) {
                        yy4.m12769w(obj);
                        d54 d54Var = eo5Var.f8089f;
                        this.f35520n = true;
                        objMo5o3 = d54Var.mo5o(arrayList, this);
                        if (objMo5o3 == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z7) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objMo5o3 = obj;
                    }
                    qq7 qq7Var6 = (qq7) objMo5o3;
                    if (eo5Var.m3043a(ao5Var, j2)) {
                        if (qq7Var6 instanceof pq7) {
                            Iterable iterable = (Iterable) ((pq7) qq7Var6).f27693a;
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj5 : iterable) {
                                if (arrayList.contains(((j39) obj5).f15651a)) {
                                    arrayList2.add(obj5);
                                }
                            }
                            int iM9521t = s05.m9521t(yb1.m12566V(arrayList2, 10));
                            if (iM9521t < 16) {
                                iM9521t = 16;
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM9521t);
                            int size = arrayList2.size();
                            int i = 0;
                            while (i < size) {
                                Object obj6 = arrayList2.get(i);
                                i++;
                                linkedHashMap2.put(((j39) obj6).f15651a, obj6);
                            }
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj7 = arrayList.get(i2);
                                i2++;
                                String str4 = (String) obj7;
                                LinkedHashMap linkedHashMap3 = eo5Var.f8080D;
                                j39 j39Var = (j39) linkedHashMap2.get(str4);
                                if (j39Var == null || (str = j39Var.f15655e) == null || nl8.m7654p0(str)) {
                                    str = null;
                                }
                                linkedHashMap3.put(str4, str);
                            }
                            eo5Var.m3054l(new wl5((byte) 12));
                        } else {
                            if (!(qq7Var6 instanceof nq7)) {
                                throw new sf1();
                            }
                            if (nv4.m7762u((uk5) ((nq7) qq7Var6).f24238a)) {
                                eo5Var.m3048f((uk5) ((nq7) qq7Var6).f24238a);
                            }
                        }
                        if (!eo5Var.m3043a(ao5Var, j2)) {
                            return dc9Var;
                        }
                        xb1.m12021A0(linkedHashSet, xb1.m12046Y0(arrayList));
                        l = new Long(j);
                    } else {
                        if (!eo5Var.m3043a(ao5Var, j2)) {
                            return dc9Var;
                        }
                        xb1.m12021A0(linkedHashSet, xb1.m12046Y0(arrayList));
                        l = new Long(j);
                    }
                    linkedHashMap.remove(l);
                    return dc9Var;
                } catch (Throwable th) {
                    if (eo5Var.m3043a(ao5Var, j2)) {
                        xb1.m12021A0(linkedHashSet, xb1.m12046Y0(arrayList));
                        linkedHashMap.remove(new Long(j));
                    }
                    throw th;
                }
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                fr6 fr6Var = (fr6) obj3;
                boolean z8 = this.f35520n;
                if (!z8) {
                    yy4.m12769w(obj);
                    this.f35520n = true;
                    objMo5o4 = fr6Var.f9873d.mo5o((jk4) obj2, this);
                    if (objMo5o4 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z8) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objMo5o4 = obj;
                }
                qq7 qq7Var7 = (qq7) objMo5o4;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!fr6Var.m3631f(j2, (String) obj4) || fr6Var.f9889t != j || !(qq7Var7 instanceof pq7)) {
                    return dc9Var;
                }
                mg8 mg8Var6 = fr6Var.f9881l;
                do {
                    value7 = mg8Var6.getValue();
                } while (!mg8Var6.m7179k(value7, fs6.m3650b((fs6) value7, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, ((Boolean) ((pq7) qq7Var7).f27693a).booleanValue(), false, false, null, false, null, false, null, false, null, null, false, 268402687)));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                wg7 wg7Var = (wg7) obj4;
                ah7 ah7Var = (ah7) obj2;
                boolean z9 = this.f35520n;
                if (z9) {
                    if (z9) {
                        yy4.m12769w(obj);
                        objMo37c3 = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f35520n = true;
                objMo37c3 = ((y73) obj3).mo37c(this);
                if (objMo37c3 == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var8 = (qq7) objMo37c3;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (j2 != ah7Var.f805l || !z14.m12812k(ah7Var.f804k, wg7Var)) {
                    return dc9Var;
                }
                if (!ah7Var.m299c(wg7Var)) {
                    ah7Var.m298b();
                    return dc9Var;
                }
                if (((Number) ah7Var.f801h.mo240b()).longValue() != j) {
                    ah7Var.m304h();
                    return dc9Var;
                }
                if (!(qq7Var8 instanceof pq7)) {
                    if (!(qq7Var8 instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    if (!z14.m12812k(((nq7) qq7Var8).f24238a, sk5.f32500i)) {
                        return dc9Var;
                    }
                    ah7Var.m298b();
                    return dc9Var;
                }
                dh7 dh7Var = (dh7) ((pq7) qq7Var8).f27693a;
                for (sg7 sg7Var : xb1.m12033M0(dh7Var.f6173a, 100)) {
                    ah7Var.m297a(new xg7(sg7Var.f32255a, sg7Var.f32256b), sg7Var.f32257c);
                }
                ah7Var.f812s = true;
                ah7Var.f813t = dh7Var.f6174b == null && dh7Var.f6173a.size() <= 100;
                yg7 yg7VarM300d = ah7Var.m300d(wg7Var.f38718c);
                mg8 mg8Var7 = ah7Var.f802i;
                do {
                    value8 = mg8Var7.getValue();
                } while (!mg8Var7.m7179k(value8, lh7.m6822a((lh7) value8, yg7VarM300d != null ? yg7VarM300d.f41862a : null, false, null, false, yg7VarM300d == null || yg7VarM300d.f41862a != null, 29)));
                return dc9Var;
            default:
                boolean z10 = this.f35520n;
                if (z10) {
                    if (z10) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                iw1 iw1VarM9492G = s05.m9492G(new zl2((vv8) obj3, (byte) 3));
                g19 g19Var = new g19((String) obj4, this.f35522p, this.f35523q, (ef5) obj2);
                this.f35520n = true;
                return iw1VarM9492G.mo418a(g19Var, this) == ap1Var ? ap1Var : dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0758ue(qn0 qn0Var, lo0 lo0Var, long j, long j2, t07 t07Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f35519m = (byte) 2;
        this.f35524r = qn0Var;
        this.f35525s = lo0Var;
        this.f35522p = j;
        this.f35523q = j2;
        this.f35521o = t07Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0758ue(vv8 vv8Var, String str, long j, long j2, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f35519m = (byte) 9;
        this.f35524r = vv8Var;
        this.f35521o = str;
        this.f35522p = j;
        this.f35523q = j2;
        this.f35525s = ef5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0758ue(Object obj, long j, ox5 ox5Var, long j2, b45 b45Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f35519m = b;
        this.f35524r = obj;
        this.f35522p = j;
        this.f35525s = ox5Var;
        this.f35523q = j2;
        this.f35521o = b45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0758ue(Object obj, Object obj2, Object obj3, long j, long j2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f35519m = b;
        this.f35524r = obj;
        this.f35525s = obj2;
        this.f35521o = obj3;
        this.f35522p = j;
        this.f35523q = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0758ue(Object obj, String str, Object obj2, long j, long j2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f35519m = b;
        this.f35524r = obj;
        this.f35521o = str;
        this.f35525s = obj2;
        this.f35522p = j;
        this.f35523q = j2;
    }
}
