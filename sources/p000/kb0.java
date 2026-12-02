package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kb0 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f17547m;

    /* JADX INFO: renamed from: n */
    public byte f17548n;

    /* JADX INFO: renamed from: o */
    public Object f17549o;

    /* JADX INFO: renamed from: p */
    public Object f17550p;

    /* JADX INFO: renamed from: q */
    public Object f17551q;

    /* JADX INFO: renamed from: r */
    public Object f17552r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f17553s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kb0(Object obj, Object obj2, Object obj3, String str, Object obj4, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f17547m = b;
        this.f17549o = obj;
        this.f17550p = obj2;
        this.f17551q = obj3;
        this.f17552r = str;
        this.f17553s = obj4;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f17547m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((kb0) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f17547m;
        Object obj = this.f17553s;
        switch (b) {
            case 0:
                return new kb0((lb0) obj, (Long) this.f17550p, nn1Var);
            case 1:
                return new kb0((C0565p7) this.f17551q, (vr7) this.f17552r, (String) obj, nn1Var);
            case 2:
                return new kb0((os7) this.f17549o, (String) this.f17550p, (String) this.f17551q, (String) this.f17552r, (ti7) obj, nn1Var, (byte) 2);
            default:
                return new kb0((ck7) this.f17549o, (l58) this.f17550p, (lq1) this.f17551q, (String) this.f17552r, (kb6) obj, nn1Var, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0270 A[LOOP:8: B:99:0x026a->B:101:0x0270, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x0289  */
    /* JADX WARN: Code duplicated, block: B:107:0x029c A[LOOP:9: B:105:0x0296->B:107:0x029c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x02e0 A[LOOP:0: B:115:0x02da->B:117:0x02e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:121:0x0304  */
    /* JADX WARN: Code duplicated, block: B:123:0x0316  */
    /* JADX WARN: Code duplicated, block: B:124:0x031c  */
    /* JADX WARN: Code duplicated, block: B:133:0x034c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0352  */
    /* JADX WARN: Code duplicated, block: B:140:0x036d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0396  */
    /* JADX WARN: Code duplicated, block: B:146:0x0398  */
    /* JADX WARN: Code duplicated, block: B:150:0x03a8 A[LOOP:3: B:148:0x03a2->B:150:0x03a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:156:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:163:0x0406  */
    /* JADX WARN: Code duplicated, block: B:166:0x044d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0460  */
    /* JADX WARN: Code duplicated, block: B:172:0x0465  */
    /* JADX WARN: Code duplicated, block: B:173:0x046a  */
    /* JADX WARN: Code duplicated, block: B:174:0x046f  */
    /* JADX WARN: Code duplicated, block: B:198:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:212:0x0355 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x03dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f8 A[LOOP:6: B:86:0x01f6->B:87:0x01f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x021e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0232 A[LOOP:7: B:91:0x0230->B:92:0x0232, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x0256  */
    /* JADX WARN: Code duplicated, block: B:97:0x0260  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws IOException {
        Object objM6767t;
        Object objM2782O;
        n90 n90Var;
        n90 n90Var2;
        ArrayList arrayListM8318b;
        ArrayList arrayList;
        int size;
        int i;
        ArrayList arrayListM8318b2;
        ArrayList arrayList2;
        int size2;
        int i2;
        int iM9521t;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList3;
        Iterator it;
        Object objM11101a;
        LinkedHashSet linkedHashSet;
        Iterator it2;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int iM9521t2;
        int i3;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList6;
        C0565p7 c0565p7M8317a;
        String strM2764d;
        Object objM2474P;
        gb6 gb6Var;
        t06 t06Var;
        LinkedHashMap linkedHashMap3;
        Object obj2;
        Object objM2475Q;
        r26 r26Var;
        Object objM10460J0;
        Object objM10550q;
        byte b = this.f17547m;
        Object obj3 = "call to 'resume' before 'invoke' with coroutine";
        Object nb0Var = ap1.f1423i;
        Object obj4 = this.f17553s;
        switch (b) {
            case 0:
                Long l = (Long) this.f17550p;
                lb0 lb0Var = (lb0) obj4;
                l90 l90Var = lb0Var.f19478a;
                uv1 uv1Var = lb0Var.f19479b;
                byte b2 = this.f17548n;
                try {
                    if (b2 != 0) {
                        if (b2 == 1) {
                            yy4.m12769w(obj);
                            objM6767t = obj;
                        } else if (b2 == 2) {
                            obj3 = (Long) this.f17549o;
                            yy4.m12769w(obj);
                            objM2782O = obj;
                            n90Var = (n90) objM2782O;
                            lb0Var.f19481d.mo240b();
                            this.f17549o = obj3;
                            this.f17551q = n90Var;
                            this.f17548n = (byte) 3;
                            if (uv1Var.m10810a(l, this) != nb0Var) {
                                return nb0Var;
                            }
                            n90Var2 = n90Var;
                        } else {
                            if (b2 != 3) {
                                if (b2 != 4) {
                                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                IOException iOException = (IOException) this.f17552r;
                                yy4.m12769w(obj);
                                throw iOException;
                            }
                            n90Var2 = (n90) this.f17551q;
                            obj3 = (Long) this.f17549o;
                            yy4.m12769w(obj);
                        }
                        lb0Var.f19483f = l;
                        lb0Var.f19484g = true;
                        nb0Var = new nb0(n90Var2, l);
                        return nb0Var;
                    }
                    yy4.m12769w(obj);
                    tv1 tv1Var = uv1Var.f36176b;
                    this.f17548n = (byte) 1;
                    objM6767t = ld0.m6767t(tv1Var, this);
                    if (objM6767t == nb0Var) {
                        return nb0Var;
                    }
                    obj3 = (Long) objM6767t;
                    lb0Var.f19484g = false;
                    this.f17549o = obj3;
                    this.f17548n = (byte) 2;
                    wh5 wh5Var = (wh5) l90Var;
                    objM2782O = e65.m2782O(wh5Var.f38744c, new C0905yd(wh5Var, l, null, (byte) 24), this);
                    if (objM2782O == nb0Var) {
                        return nb0Var;
                    }
                    n90Var = (n90) objM2782O;
                    lb0Var.f19481d.mo240b();
                    this.f17549o = obj3;
                    this.f17551q = n90Var;
                    this.f17548n = (byte) 3;
                    if (uv1Var.m10810a(l, this) != nb0Var) {
                        return nb0Var;
                    }
                    n90Var2 = n90Var;
                    lb0Var.f19483f = l;
                    lb0Var.f19484g = true;
                    nb0Var = new nb0(n90Var2, l);
                    return nb0Var;
                } catch (IOException e) {
                    lb0Var.f19484g = false;
                    this.f17549o = null;
                    this.f17551q = null;
                    this.f17552r = e;
                    this.f17548n = (byte) 4;
                    wh5 wh5Var2 = (wh5) l90Var;
                    if (e65.m2782O(wh5Var2.f38744c, new C0905yd(wh5Var2, obj3, null, (byte) 24), this) == nb0Var) {
                        return nb0Var;
                    }
                    throw e;
                }
            case 1:
                vr7 vr7Var = (vr7) this.f17552r;
                String str = (String) obj4;
                C0565p7 c0565p7 = (C0565p7) this.f17551q;
                byte b3 = this.f17548n;
                dc9 dc9Var = dc9.f5870a;
                if (b3 == 0) {
                    yy4.m12769w(obj);
                    ArrayList arrayListM8318b3 = c0565p7.m8318b();
                    List list = c0565p7.f26890a;
                    List list2 = c0565p7.f26892c;
                    if (!arrayListM8318b3.isEmpty()) {
                        int size3 = arrayListM8318b3.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj5 = arrayListM8318b3.get(i4);
                            i4++;
                            if (!z14.m12812k(((q56) obj5).f28382a, str)) {
                                fr2.m3618q("Failed requirement.");
                            }
                        }
                        if (c0565p7.m8318b().size() <= 2) {
                            arrayListM8318b = c0565p7.m8318b();
                            arrayList = new ArrayList(yb1.m12566V(arrayListM8318b, 10));
                            size = arrayListM8318b.size();
                            i = 0;
                            while (i < size) {
                                Object obj6 = arrayListM8318b.get(i);
                                i++;
                                arrayList.add(((q56) obj6).f28384c);
                            }
                            if (xb1.m12040T0(xb1.m12044X0(arrayList)).size() == c0565p7.m8318b().size()) {
                                arrayListM8318b2 = c0565p7.m8318b();
                                arrayList2 = new ArrayList(yb1.m12566V(arrayListM8318b2, 10));
                                size2 = arrayListM8318b2.size();
                                i2 = 0;
                                while (i2 < size2) {
                                    Object obj7 = arrayListM8318b2.get(i2);
                                    i2++;
                                    arrayList2.add(((q56) obj7).f28383b);
                                }
                                if (xb1.m12040T0(xb1.m12044X0(arrayList2)).size() == c0565p7.m8318b().size()) {
                                    iM9521t = s05.m9521t(yb1.m12566V(list, 10));
                                    if (iM9521t < 16) {
                                        iM9521t = 16;
                                    }
                                    linkedHashMap = new LinkedHashMap(iM9521t);
                                    for (Object obj8 : list) {
                                        linkedHashMap.put(((t06) obj8).mo7032b(), obj8);
                                    }
                                    if (linkedHashMap.size() == list.size()) {
                                        arrayList3 = new ArrayList(yb1.m12566V(list2, 10));
                                        it = list2.iterator();
                                        while (it.hasNext()) {
                                            arrayList3.add(((gb6) it.next()).f10818a);
                                        }
                                        if (xb1.m12040T0(xb1.m12044X0(arrayList3)).size() == list2.size() || list2.size() > 32) {
                                            fr2.m3618q("Failed requirement.");
                                        } else {
                                            this.f17549o = linkedHashMap;
                                            this.f17548n = (byte) 1;
                                            objM11101a = vr7Var.m11101a(str, this);
                                            if (objM11101a == nb0Var) {
                                                return nb0Var;
                                            }
                                            C0565p7 c0565p8 = (C0565p7) objM11101a;
                                            List list3 = c0565p8.f26890a;
                                            linkedHashSet = new LinkedHashSet();
                                            it2 = list3.iterator();
                                            while (it2.hasNext()) {
                                                linkedHashSet.add(((t06) it2.next()).mo7032b());
                                            }
                                            ArrayList arrayList7 = new ArrayList();
                                            List<t06> list4 = c0565p8.f26890a;
                                            arrayList4 = new ArrayList();
                                            for (t06 t06Var2 : list4) {
                                                t06Var = (t06) linkedHashMap.get(t06Var2.mo7032b());
                                                if (t06Var == null) {
                                                    linkedHashMap3 = linkedHashMap;
                                                    obj2 = obj4;
                                                    t06Var2 = null;
                                                } else if (t06Var2 instanceof s06) {
                                                    linkedHashMap3 = linkedHashMap;
                                                    obj2 = obj4;
                                                } else {
                                                    linkedHashMap3 = linkedHashMap;
                                                    obj2 = obj4;
                                                }
                                                if (t06Var2 != null) {
                                                    arrayList4.add(t06Var2);
                                                }
                                                linkedHashMap = linkedHashMap3;
                                                obj4 = obj2;
                                            }
                                            Object obj9 = obj4;
                                            List list5 = c0565p7.f26890a;
                                            arrayList5 = new ArrayList();
                                            for (Object obj10 : list5) {
                                                if (!linkedHashSet.contains(((t06) obj10).mo7032b())) {
                                                    arrayList5.add(obj10);
                                                }
                                            }
                                            ArrayList arrayListM12073x0 = xb1.m12073x0(arrayList4, arrayList5);
                                            List list6 = c0565p8.f26892c;
                                            iM9521t2 = s05.m9521t(yb1.m12566V(list6, 10));
                                            if (iM9521t2 < 16) {
                                                i3 = 16;
                                            } else {
                                                i3 = iM9521t2;
                                            }
                                            linkedHashMap2 = new LinkedHashMap(i3);
                                            for (Object obj11 : list6) {
                                                linkedHashMap2.put(((gb6) obj11).f10818a, obj11);
                                            }
                                            List<gb6> list7 = c0565p7.f26892c;
                                            arrayList6 = new ArrayList(yb1.m12566V(list7, 10));
                                            for (gb6 gb6Var2 : list7) {
                                                gb6Var = (gb6) linkedHashMap2.get(gb6Var2.f10818a);
                                                if (gb6Var != null) {
                                                    gb6Var2 = gb6Var;
                                                }
                                                arrayList6.add(gb6Var2);
                                            }
                                            c0565p7M8317a = C0565p7.m8317a((C0565p7) this.f17551q, arrayListM12073x0, null, arrayList6, null, 10);
                                            if (c0565p7M8317a.m8318b().isEmpty()) {
                                                l54 l54Var = AbstractC0454m7.f20948a;
                                                C0677s7 c0677s7 = new C0677s7(c0565p7M8317a.f26891b, c0565p7M8317a.f26892c, c0565p7M8317a.f26893d);
                                                l54Var.getClass();
                                                strM2764d = l54Var.m2764d(C0677s7.Companion.serializer(), c0677s7);
                                            } else {
                                                l54 l54Var2 = AbstractC0454m7.f20948a;
                                                C0677s7 c0677s8 = new C0677s7(c0565p7M8317a.f26891b, c0565p7M8317a.f26892c, c0565p7M8317a.f26893d);
                                                l54Var2.getClass();
                                                strM2764d = l54Var2.m2764d(C0677s7.Companion.serializer(), c0677s8);
                                            }
                                            C0047b6 c0047b6 = vr7Var.f37487b;
                                            List list8 = c0565p7M8317a.f26890a;
                                            this.f17549o = null;
                                            this.f17550p = c0565p7M8317a;
                                            this.f17548n = (byte) 2;
                                            objM2474P = ds7.m2474P(this, new C0897y5((Object) c0047b6, (String) obj9, (Object) list8, strM2764d, (Object) arrayList7, (nn1) null, (byte) 0), c0047b6.f2159a);
                                            if (objM2474P != nb0Var) {
                                                objM2474P = dc9Var;
                                            }
                                            if (objM2474P == nb0Var) {
                                                return nb0Var;
                                            }
                                        }
                                    } else {
                                        fr2.m3618q("Failed requirement.");
                                    }
                                } else {
                                    fr2.m3618q("Failed requirement.");
                                }
                            } else {
                                fr2.m3618q("Failed requirement.");
                            }
                        } else {
                            fr2.m3618q("Failed requirement.");
                        }
                    } else if (c0565p7.m8318b().size() <= 2) {
                        arrayListM8318b = c0565p7.m8318b();
                        arrayList = new ArrayList(yb1.m12566V(arrayListM8318b, 10));
                        size = arrayListM8318b.size();
                        i = 0;
                        while (i < size) {
                            Object obj12 = arrayListM8318b.get(i);
                            i++;
                            arrayList.add(((q56) obj12).f28384c);
                        }
                        if (xb1.m12040T0(xb1.m12044X0(arrayList)).size() == c0565p7.m8318b().size()) {
                            arrayListM8318b2 = c0565p7.m8318b();
                            arrayList2 = new ArrayList(yb1.m12566V(arrayListM8318b2, 10));
                            size2 = arrayListM8318b2.size();
                            i2 = 0;
                            while (i2 < size2) {
                                Object obj13 = arrayListM8318b2.get(i2);
                                i2++;
                                arrayList2.add(((q56) obj13).f28383b);
                            }
                            if (xb1.m12040T0(xb1.m12044X0(arrayList2)).size() == c0565p7.m8318b().size()) {
                                iM9521t = s05.m9521t(yb1.m12566V(list, 10));
                                if (iM9521t < 16) {
                                    iM9521t = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iM9521t);
                                while (r2.hasNext()) {
                                    linkedHashMap.put(((t06) obj8).mo7032b(), obj8);
                                }
                                if (linkedHashMap.size() == list.size()) {
                                    arrayList3 = new ArrayList(yb1.m12566V(list2, 10));
                                    it = list2.iterator();
                                    while (it.hasNext()) {
                                        arrayList3.add(((gb6) it.next()).f10818a);
                                    }
                                    if (xb1.m12040T0(xb1.m12044X0(arrayList3)).size() == list2.size()) {
                                        fr2.m3618q("Failed requirement.");
                                    } else {
                                        fr2.m3618q("Failed requirement.");
                                    }
                                } else {
                                    fr2.m3618q("Failed requirement.");
                                }
                            } else {
                                fr2.m3618q("Failed requirement.");
                            }
                        } else {
                            fr2.m3618q("Failed requirement.");
                        }
                    } else {
                        fr2.m3618q("Failed requirement.");
                    }
                    return null;
                }
                if (b3 == 1) {
                    LinkedHashMap linkedHashMap4 = (LinkedHashMap) this.f17549o;
                    yy4.m12769w(obj);
                    linkedHashMap = linkedHashMap4;
                    objM11101a = obj;
                    C0565p7 c0565p9 = (C0565p7) objM11101a;
                    List list9 = c0565p9.f26890a;
                    linkedHashSet = new LinkedHashSet();
                    it2 = list9.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.add(((t06) it2.next()).mo7032b());
                    }
                    ArrayList arrayList8 = new ArrayList();
                    List<t06> list10 = c0565p9.f26890a;
                    arrayList4 = new ArrayList();
                    while (r9.hasNext()) {
                        t06Var = (t06) linkedHashMap.get(t06Var2.mo7032b());
                        if (t06Var == null) {
                            linkedHashMap3 = linkedHashMap;
                            obj2 = obj4;
                            t06Var2 = null;
                        } else if ((t06Var2 instanceof s06) || !(t06Var instanceof s06)) {
                            linkedHashMap3 = linkedHashMap;
                            obj2 = obj4;
                        } else {
                            s06 s06Var = (s06) t06Var2;
                            linkedHashMap3 = linkedHashMap;
                            Long l2 = s06Var.f31390g;
                            s06 s06Var2 = (s06) t06Var;
                            obj2 = obj4;
                            Long l3 = s06Var2.f31392i;
                            Long l4 = s06Var2.f31390g;
                            if (!z14.m12812k(l2, l4) || !z14.m12812k(s06Var.f31392i, l3)) {
                                s06 s06VarM9528c = s06.m9528c(s06Var, l4, l3, 191);
                                arrayList8.add(s06VarM9528c);
                                t06Var2 = s06VarM9528c;
                            }
                        }
                        if (t06Var2 != null) {
                            arrayList4.add(t06Var2);
                        }
                        linkedHashMap = linkedHashMap3;
                        obj4 = obj2;
                    }
                    Object obj14 = obj4;
                    List list11 = c0565p7.f26890a;
                    arrayList5 = new ArrayList();
                    while (r3.hasNext()) {
                        if (!linkedHashSet.contains(((t06) obj10).mo7032b())) {
                            arrayList5.add(obj10);
                        }
                    }
                    ArrayList arrayListM12073x1 = xb1.m12073x0(arrayList4, arrayList5);
                    List list12 = c0565p9.f26892c;
                    iM9521t2 = s05.m9521t(yb1.m12566V(list12, 10));
                    if (iM9521t2 < 16) {
                        i3 = 16;
                    } else {
                        i3 = iM9521t2;
                    }
                    linkedHashMap2 = new LinkedHashMap(i3);
                    while (r2.hasNext()) {
                        linkedHashMap2.put(((gb6) obj11).f10818a, obj11);
                    }
                    List<gb6> list13 = c0565p7.f26892c;
                    arrayList6 = new ArrayList(yb1.m12566V(list13, 10));
                    while (r2.hasNext()) {
                        gb6Var = (gb6) linkedHashMap2.get(gb6Var2.f10818a);
                        if (gb6Var != null) {
                            gb6Var2 = gb6Var;
                        }
                        arrayList6.add(gb6Var2);
                    }
                    c0565p7M8317a = C0565p7.m8317a((C0565p7) this.f17551q, arrayListM12073x1, null, arrayList6, null, 10);
                    if (c0565p7M8317a.m8318b().isEmpty() || !arrayList6.isEmpty()) {
                        l54 l54Var3 = AbstractC0454m7.f20948a;
                        C0677s7 c0677s9 = new C0677s7(c0565p7M8317a.f26891b, c0565p7M8317a.f26892c, c0565p7M8317a.f26893d);
                        l54Var3.getClass();
                        strM2764d = l54Var3.m2764d(C0677s7.Companion.serializer(), c0677s9);
                    } else {
                        strM2764d = null;
                    }
                    C0047b6 c0047b7 = vr7Var.f37487b;
                    List list14 = c0565p7M8317a.f26890a;
                    this.f17549o = null;
                    this.f17550p = c0565p7M8317a;
                    this.f17548n = (byte) 2;
                    objM2474P = ds7.m2474P(this, new C0897y5((Object) c0047b7, (String) obj14, (Object) list14, strM2764d, (Object) arrayList8, (nn1) null, (byte) 0), c0047b7.f2159a);
                    if (objM2474P != nb0Var) {
                        objM2474P = dc9Var;
                    }
                    if (objM2474P == nb0Var) {
                        return nb0Var;
                    }
                } else {
                    if (b3 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c0565p7M8317a = (C0565p7) this.f17550p;
                    yy4.m12769w(obj);
                }
                vr7Var.f37489d = str;
                vr7Var.f37490e = c0565p7M8317a;
                return dc9Var;
            case 2:
                String str2 = (String) this.f17550p;
                os7 os7Var = (os7) this.f17549o;
                byte b4 = this.f17548n;
                if (b4 != 0) {
                    if (b4 == 1) {
                        yy4.m12769w(obj);
                        objM2475Q = obj;
                    } else if (b4 == 2 || b4 == 3) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l26 l26Var = os7Var.f26182c;
                String str3 = (String) this.f17551q;
                String str4 = (String) this.f17552r;
                String strName = ((ti7) obj4).name();
                this.f17548n = (byte) 1;
                objM2475Q = ds7.m2475Q(this, new j26(str2, str3, str4, strName, (byte) 0), l26Var.f19002a, true, false);
                if (objM2475Q == nb0Var) {
                    return nb0Var;
                }
                s26 s26Var = (s26) objM2475Q;
                if (s26Var != null) {
                    long j = s26Var.f31469g;
                    Long l5 = s26Var.f31468f;
                    String str5 = s26Var.f31467e;
                    w73 w73Var = os7Var.f26181b;
                    l26 l26Var2 = os7Var.f26182c;
                    long jLongValue = ((Number) w73Var.mo240b()).longValue();
                    if (l5 == null ? j > jLongValue - 86400000 : l5.longValue() > jLongValue) {
                        try {
                            r26Var = (r26) os7Var.f26183d.m2762b(r26.Companion.serializer(), s26Var.f31470h);
                        } catch (m48 unused) {
                            r26Var = null;
                        }
                        r26 r26Var2 = (r26Var != null && z14.m12812k(r26Var.f29805a, s26Var.f31464b) && z14.m12812k(r26Var.f29806b, s26Var.f31465c) && z14.m12812k(r26Var.f29807c.name(), s26Var.f31466d) && z14.m12812k(r26Var.f29808d, str5) && z14.m12812k(r26Var.f29810f, l5) && r26Var.f29811g == j) ? r26Var : null;
                        if (r26Var2 != null) {
                            return r26.m9143a(r26Var2, null, null, null, null, null, null, 0L, null, false, null, null, s26Var.f31471i, s26Var.f31472j, s26Var.f31473k, false, null, s26Var.f31474l, null, 182271);
                        }
                        this.f17548n = (byte) 3;
                        if (l26Var2.m6508a(str2, str5, this) == nb0Var) {
                            return nb0Var;
                        }
                    } else {
                        this.f17548n = (byte) 2;
                        if (l26Var2.m6508a(str2, str5, this) == nb0Var) {
                            return nb0Var;
                        }
                    }
                }
                return null;
            default:
                l58 l58Var = (l58) this.f17550p;
                byte b5 = this.f17548n;
                if (b5 != 0) {
                    if (b5 == 1) {
                        yy4.m12769w(obj);
                        objM10550q = obj;
                        return (v02) objM10550q;
                    }
                    if (b5 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM10460J0 = obj;
                    return (v02) objM10460J0;
                }
                yy4.m12769w(obj);
                String str6 = (String) ((ck7) this.f17549o).f4584i;
                String strM6554a = l58Var.m6554a();
                tx9 tx9Var = l58Var.f19167a;
                if (str6 == null) {
                    lq1 lq1Var = (lq1) this.f17551q;
                    String str7 = (String) this.f17552r;
                    this.f17548n = (byte) 1;
                    objM10550q = tx9Var.m10550q(lq1Var, strM6554a, str7, this);
                    if (objM10550q == nb0Var) {
                        return nb0Var;
                    }
                    return (v02) objM10550q;
                }
                String str8 = ((kb6) obj4).f17569d;
                String str9 = (String) this.f17552r;
                this.f17548n = (byte) 2;
                objM10460J0 = tx9Var.m10460J0(str6, str8, strM6554a, str9, this);
                if (objM10460J0 == nb0Var) {
                    return nb0Var;
                }
                return (v02) objM10460J0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb0(lb0 lb0Var, Long l, nn1 nn1Var) {
        super(1, nn1Var);
        this.f17547m = (byte) 0;
        this.f17553s = lb0Var;
        this.f17550p = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb0(C0565p7 c0565p7, vr7 vr7Var, String str, nn1 nn1Var) {
        super(1, nn1Var);
        this.f17547m = (byte) 1;
        this.f17551q = c0565p7;
        this.f17552r = vr7Var;
        this.f17553s = str;
    }
}
