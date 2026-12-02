package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: b6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0047b6 {

    /* JADX INFO: renamed from: a */
    public final cs7 f2159a;

    /* JADX INFO: renamed from: b */
    public final C0823w5 f2160b;

    /* JADX INFO: renamed from: c */
    public final ep3 f2161c;

    public C0047b6(cs7 cs7Var) {
        this.f2159a = cs7Var;
        byte b = 0;
        this.f2160b = new C0823w5(b);
        this.f2161c = new ep3((Object) new C0823w5((byte) 1), (Object) new C0860x5(b), (byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x031e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0320  */
    /* JADX WARN: Code duplicated, block: B:103:0x0346  */
    /* JADX WARN: Code duplicated, block: B:104:0x0348  */
    /* JADX WARN: Code duplicated, block: B:106:0x034c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x034d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x034f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0352  */
    /* JADX WARN: Code duplicated, block: B:112:0x0359  */
    /* JADX WARN: Code duplicated, block: B:114:0x0384  */
    /* JADX WARN: Code duplicated, block: B:115:0x0386  */
    /* JADX WARN: Code duplicated, block: B:117:0x038a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:118:0x038b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x038a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x02ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[LOOP:0: B:88:0x02ac->B:124:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x038a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[LOOP:1: B:36:0x0140->B:130:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x021a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00e2 A[LOOP:7: B:23:0x00dc->B:25:0x00e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0103 A[LOOP:8: B:27:0x00fd->B:29:0x0103, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x011c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0146  */
    /* JADX WARN: Code duplicated, block: B:40:0x0171  */
    /* JADX WARN: Code duplicated, block: B:42:0x017a  */
    /* JADX WARN: Code duplicated, block: B:46:0x019a  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ae A[LOOP:3: B:50:0x01a8->B:52:0x01ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:59:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:68:0x0209  */
    /* JADX WARN: Code duplicated, block: B:73:0x0231  */
    /* JADX WARN: Code duplicated, block: B:75:0x023b A[LOOP:5: B:72:0x022f->B:75:0x023b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x027a  */
    /* JADX WARN: Code duplicated, block: B:82:0x029e  */
    /* JADX WARN: Code duplicated, block: B:84:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:86:0x02a4 A[PHI: r1 r4 r5 r8 r13 r17
  0x02a4: PHI (r1v12 long) = (r1v9 long), (r1v13 long) binds: [B:79:0x0278, B:85:0x02a3] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r4v8 java.util.ArrayList) = (r4v6 java.util.ArrayList), (r4v10 java.util.ArrayList) binds: [B:79:0x0278, B:85:0x02a3] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r5v9 java.lang.String) = (r5v7 java.lang.String), (r5v10 java.lang.String) binds: [B:79:0x0278, B:85:0x02a3] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r8v23 java.lang.String) = (r8v11 java.lang.String), (r8v24 java.lang.String) binds: [B:79:0x0278, B:85:0x02a3] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r13v8 b6) = (r13v5 b6), (r13v9 b6) binds: [B:79:0x0278, B:85:0x02a3] A[DONT_GENERATE, DONT_INLINE]
  0x02a4: PHI (r17v2 dc9) = (r17v0 dc9), (r17v3 dc9) binds: [B:79:0x0278, B:85:0x02a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:92:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:97:0x0318  */
    /* JADX INFO: renamed from: a */
    public static Object m918a(C0047b6 c0047b6, String str, List list, String str2, ArrayList arrayList, pn1 pn1Var) {
        C0600q5 c0600q5;
        List list2;
        String str3;
        C0047b6 c0047b7;
        ArrayList arrayList2;
        Object obj;
        LinkedHashSet linkedHashSet;
        Iterator it;
        ArrayList arrayList3;
        Iterator it2;
        ArrayList arrayList4;
        int size;
        ArrayList arrayList5;
        Iterator it3;
        String str4;
        String str5;
        List list3;
        List list4;
        Object obj2;
        LinkedHashSet linkedHashSet2;
        Iterator it4;
        Iterator it5;
        Long l;
        Long l2;
        long jLongValue;
        long j;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int size2;
        int i;
        int i2;
        dc9 dc9Var;
        String str6;
        Object objM2475Q;
        long j2;
        Object obj3;
        int i3;
        StringBuilder sb;
        int size3;
        int i4;
        Object objM2475Q2;
        String str7;
        Iterator it6;
        long j3;
        C0047b6 c0047b8;
        String str8;
        String str9;
        Object objM2475Q3;
        C0452m5 c0452m5;
        String str10;
        Object objM2475Q4;
        Object obj4;
        Object objM2475Q5;
        Object obj5;
        String str11 = str;
        if (pn1Var instanceof C0600q5) {
            c0600q5 = (C0600q5) pn1Var;
            int i5 = c0600q5.f28359w;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c0600q5.f28359w = i5 - Integer.MIN_VALUE;
            } else {
                c0600q5 = new C0600q5(c0047b6, pn1Var);
            }
        } else {
            c0600q5 = new C0600q5(c0047b6, pn1Var);
        }
        Object objM2475Q6 = c0600q5.f28357u;
        int i6 = c0600q5.f28359w;
        byte b = 3;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var2 = dc9.f5870a;
        int i7 = 0;
        switch (i6) {
            case 0:
                yy4.m12769w(objM2475Q6);
                c0600q5.f28348l = c0047b6;
                c0600q5.f28349m = str11;
                list2 = list;
                c0600q5.f28350n = list2;
                str3 = str2;
                c0600q5.f28351o = str3;
                c0600q5.f28352p = arrayList;
                c0600q5.f28359w = 1;
                Object objM2475Q7 = ds7.m2475Q(c0600q5, new C0712t5(str11, b), c0047b6.f2159a, true, false);
                if (objM2475Q7 != ap1Var) {
                    c0047b7 = c0047b6;
                    arrayList2 = arrayList;
                    obj = objM2475Q7;
                    List list5 = (List) obj;
                    linkedHashSet = new LinkedHashSet();
                    it = list2.iterator();
                    while (it.hasNext()) {
                        linkedHashSet.add(((t06) it.next()).mo7032b());
                    }
                    arrayList3 = new ArrayList(yb1.m12566V(list5, 10));
                    it2 = list5.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((C0601q6) it2.next()).f28417a);
                    }
                    arrayList4 = new ArrayList();
                    size = arrayList3.size();
                    while (i7 < size) {
                        obj2 = arrayList3.get(i7);
                        i7++;
                        if (!linkedHashSet.contains((String) obj2)) {
                            arrayList4.add(obj2);
                        }
                    }
                    String str12 = str3;
                    arrayList5 = arrayList2;
                    it3 = xb1.m12049a0(arrayList4, 500).iterator();
                    str4 = str12;
                    str5 = str11;
                    list3 = list2;
                    list4 = list5;
                    while (it3.hasNext()) {
                        List list6 = (List) it3.next();
                        c0600q5.f28348l = c0047b7;
                        c0600q5.f28349m = str5;
                        c0600q5.f28350n = list3;
                        c0600q5.f28351o = str4;
                        c0600q5.f28352p = arrayList5;
                        c0600q5.f28353q = list4;
                        c0600q5.f28354r = it3;
                        c0600q5.f28355s = null;
                        c0600q5.f28359w = 2;
                        c0047b7.getClass();
                        sb = new StringBuilder("DELETE FROM activity_event WHERE ownerKey = ? AND eventId IN (");
                        size3 = list6.size();
                        for (i4 = 0; i4 < size3; i4++) {
                            sb.append("?");
                            if (i4 < size3 - 1) {
                                sb.append(",");
                            }
                        }
                        sb.append(")");
                        objM2475Q2 = ds7.m2475Q(c0600q5, new C0786v5(sb.toString(), str5, list6), c0047b7.f2159a, false, true);
                        if (objM2475Q2 != ap1Var) {
                            objM2475Q2 = dc9Var2;
                        }
                        if (objM2475Q2 == ap1Var) {
                        }
                    }
                    linkedHashSet2 = new LinkedHashSet();
                    it4 = list4.iterator();
                    while (it4.hasNext()) {
                        linkedHashSet2.add(((C0601q6) it4.next()).f28417a);
                    }
                    it5 = list4.iterator();
                    if (it5.hasNext()) {
                        l = new Long(((C0601q6) it5.next()).f28418b);
                        while (it5.hasNext()) {
                            l2 = new Long(((C0601q6) it5.next()).f28418b);
                            if (l.compareTo(l2) < 0) {
                                l = l2;
                            }
                        }
                    } else {
                        l = null;
                    }
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    j = jLongValue + 1;
                    arrayList6 = new ArrayList();
                    for (Object obj6 : list3) {
                        if (!linkedHashSet2.contains(((t06) obj6).mo7032b())) {
                            arrayList6.add(obj6);
                        }
                    }
                    arrayList7 = new ArrayList(yb1.m12566V(arrayList6, 10));
                    i = 0;
                    i2 = 0;
                    for (size2 = arrayList6.size(); i2 < size2; size2 = size2) {
                        obj3 = arrayList6.get(i2);
                        i2++;
                        i3 = i + 1;
                        if (i < 0) {
                            zl5.m13018R();
                            throw null;
                        }
                        t06 t06Var = (t06) obj3;
                        String str13 = str5;
                        arrayList7.add(new C0564p6(j + ((long) i), t06Var.mo7032b(), str13, AbstractC0454m7.f20948a.m2764d(t06.Companion.serializer(), t06Var)));
                        str5 = str13;
                        i = i3;
                        dc9Var2 = dc9Var2;
                    }
                    dc9Var = dc9Var2;
                    str6 = str5;
                    if (arrayList7.isEmpty()) {
                        str7 = str6;
                        it6 = arrayList5.iterator();
                        j3 = j;
                        c0047b8 = c0047b7;
                        while (it6.hasNext()) {
                            s06 s06Var = (s06) it6.next();
                            String str14 = s06Var.f31384a;
                            String strM2764d = AbstractC0454m7.f20948a.m2764d(t06.Companion.serializer(), s06Var);
                            c0600q5.f28348l = c0047b8;
                            c0600q5.f28349m = str7;
                            c0600q5.f28350n = null;
                            c0600q5.f28351o = str4;
                            c0600q5.f28352p = null;
                            c0600q5.f28353q = null;
                            c0600q5.f28354r = null;
                            c0600q5.f28355s = it6;
                            c0600q5.f28356t = j3;
                            c0600q5.f28359w = 4;
                            objM2475Q3 = ds7.m2475Q(c0600q5, new C0749u5(strM2764d, str7, str14, (byte) 0), c0047b8.f2159a, false, true);
                            if (objM2475Q3 != ap1Var) {
                                objM2475Q3 = dc9Var;
                            }
                            if (objM2475Q3 == ap1Var) {
                            }
                        }
                        c0600q5.f28348l = c0047b8;
                        c0600q5.f28349m = str7;
                        c0600q5.f28350n = null;
                        c0600q5.f28351o = str4;
                        c0600q5.f28352p = null;
                        c0600q5.f28353q = null;
                        c0600q5.f28354r = null;
                        c0600q5.f28355s = null;
                        c0600q5.f28356t = j3;
                        c0600q5.f28359w = 5;
                        objM2475Q6 = ds7.m2475Q(c0600q5, new C0712t5(str7, (byte) 1), c0047b8.f2159a, true, false);
                        if (objM2475Q6 != ap1Var) {
                            str8 = str4;
                            str9 = str7;
                            c0452m5 = (C0452m5) objM2475Q6;
                            if (str8 == null) {
                                if (c0452m5 != null) {
                                    c0600q5.f28348l = null;
                                    c0600q5.f28349m = null;
                                    c0600q5.f28350n = null;
                                    c0600q5.f28351o = null;
                                    c0600q5.f28352p = null;
                                    c0600q5.f28353q = null;
                                    c0600q5.f28354r = null;
                                    c0600q5.f28355s = null;
                                    c0600q5.f28356t = j3;
                                    c0600q5.f28359w = 6;
                                    objM2475Q5 = ds7.m2475Q(c0600q5, new C0712t5(str9, (byte) 2), c0047b8.f2159a, false, true);
                                    if (objM2475Q5 == ap1Var) {
                                        obj5 = objM2475Q5;
                                    } else {
                                        obj5 = dc9Var;
                                    }
                                    if (obj5 != ap1Var) {
                                        return obj5;
                                    }
                                }
                                return dc9Var;
                            }
                            if (c0452m5 != null) {
                                str10 = c0452m5.f20864b;
                            } else {
                                str10 = null;
                            }
                            if (!str8.equals(str10)) {
                                C0452m5 c0452m6 = new C0452m5(str9, str8);
                                c0600q5.f28348l = null;
                                c0600q5.f28349m = null;
                                c0600q5.f28350n = null;
                                c0600q5.f28351o = null;
                                c0600q5.f28352p = null;
                                c0600q5.f28353q = null;
                                c0600q5.f28354r = null;
                                c0600q5.f28355s = null;
                                c0600q5.f28356t = j3;
                                c0600q5.f28359w = 7;
                                objM2475Q4 = ds7.m2475Q(c0600q5, new C0483n(c0047b8, c0452m6, (byte) 2), c0047b8.f2159a, false, true);
                                if (objM2475Q4 == ap1Var) {
                                    obj4 = objM2475Q4;
                                } else {
                                    obj4 = dc9Var;
                                }
                                if (obj4 == ap1Var) {
                                    return obj4;
                                }
                            }
                            return dc9Var;
                        }
                    } else {
                        c0600q5.f28348l = c0047b7;
                        c0600q5.f28349m = str6;
                        c0600q5.f28350n = null;
                        c0600q5.f28351o = str4;
                        c0600q5.f28352p = arrayList5;
                        c0600q5.f28353q = null;
                        c0600q5.f28354r = null;
                        c0600q5.f28355s = null;
                        c0600q5.f28356t = j;
                        c0600q5.f28359w = 3;
                        objM2475Q = ds7.m2475Q(c0600q5, new C0483n(c0047b7, arrayList7, (byte) 1), c0047b7.f2159a, false, true);
                        if (objM2475Q != ap1Var) {
                            objM2475Q = dc9Var;
                        }
                        if (objM2475Q != ap1Var) {
                            j2 = j;
                            j = j2;
                            str7 = str6;
                            it6 = arrayList5.iterator();
                            j3 = j;
                            c0047b8 = c0047b7;
                            while (it6.hasNext()) {
                                s06 s06Var2 = (s06) it6.next();
                                String str15 = s06Var2.f31384a;
                                String strM2764d2 = AbstractC0454m7.f20948a.m2764d(t06.Companion.serializer(), s06Var2);
                                c0600q5.f28348l = c0047b8;
                                c0600q5.f28349m = str7;
                                c0600q5.f28350n = null;
                                c0600q5.f28351o = str4;
                                c0600q5.f28352p = null;
                                c0600q5.f28353q = null;
                                c0600q5.f28354r = null;
                                c0600q5.f28355s = it6;
                                c0600q5.f28356t = j3;
                                c0600q5.f28359w = 4;
                                objM2475Q3 = ds7.m2475Q(c0600q5, new C0749u5(strM2764d2, str7, str15, (byte) 0), c0047b8.f2159a, false, true);
                                if (objM2475Q3 != ap1Var) {
                                    objM2475Q3 = dc9Var;
                                }
                                if (objM2475Q3 == ap1Var) {
                                }
                            }
                            c0600q5.f28348l = c0047b8;
                            c0600q5.f28349m = str7;
                            c0600q5.f28350n = null;
                            c0600q5.f28351o = str4;
                            c0600q5.f28352p = null;
                            c0600q5.f28353q = null;
                            c0600q5.f28354r = null;
                            c0600q5.f28355s = null;
                            c0600q5.f28356t = j3;
                            c0600q5.f28359w = 5;
                            objM2475Q6 = ds7.m2475Q(c0600q5, new C0712t5(str7, (byte) 1), c0047b8.f2159a, true, false);
                            if (objM2475Q6 != ap1Var) {
                                str8 = str4;
                                str9 = str7;
                                c0452m5 = (C0452m5) objM2475Q6;
                                if (str8 == null) {
                                    if (c0452m5 != null) {
                                        c0600q5.f28348l = null;
                                        c0600q5.f28349m = null;
                                        c0600q5.f28350n = null;
                                        c0600q5.f28351o = null;
                                        c0600q5.f28352p = null;
                                        c0600q5.f28353q = null;
                                        c0600q5.f28354r = null;
                                        c0600q5.f28355s = null;
                                        c0600q5.f28356t = j3;
                                        c0600q5.f28359w = 6;
                                        objM2475Q5 = ds7.m2475Q(c0600q5, new C0712t5(str9, (byte) 2), c0047b8.f2159a, false, true);
                                        if (objM2475Q5 == ap1Var) {
                                            obj5 = objM2475Q5;
                                        } else {
                                            obj5 = dc9Var;
                                        }
                                        if (obj5 != ap1Var) {
                                            return obj5;
                                        }
                                    }
                                    return dc9Var;
                                }
                                if (c0452m5 != null) {
                                    str10 = c0452m5.f20864b;
                                } else {
                                    str10 = null;
                                }
                                if (!str8.equals(str10)) {
                                    C0452m5 c0452m7 = new C0452m5(str9, str8);
                                    c0600q5.f28348l = null;
                                    c0600q5.f28349m = null;
                                    c0600q5.f28350n = null;
                                    c0600q5.f28351o = null;
                                    c0600q5.f28352p = null;
                                    c0600q5.f28353q = null;
                                    c0600q5.f28354r = null;
                                    c0600q5.f28355s = null;
                                    c0600q5.f28356t = j3;
                                    c0600q5.f28359w = 7;
                                    objM2475Q4 = ds7.m2475Q(c0600q5, new C0483n(c0047b8, c0452m7, (byte) 2), c0047b8.f2159a, false, true);
                                    if (objM2475Q4 == ap1Var) {
                                        obj4 = objM2475Q4;
                                    } else {
                                        obj4 = dc9Var;
                                    }
                                    if (obj4 == ap1Var) {
                                        return obj4;
                                    }
                                }
                                return dc9Var;
                            }
                        }
                    }
                }
                return ap1Var;
            case 1:
                arrayList2 = c0600q5.f28352p;
                String str16 = c0600q5.f28351o;
                List list7 = c0600q5.f28350n;
                String str17 = c0600q5.f28349m;
                c0047b7 = c0600q5.f28348l;
                yy4.m12769w(objM2475Q6);
                str3 = str16;
                str11 = str17;
                obj = objM2475Q6;
                list2 = list7;
                List list8 = (List) obj;
                linkedHashSet = new LinkedHashSet();
                it = list2.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((t06) it.next()).mo7032b());
                }
                arrayList3 = new ArrayList(yb1.m12566V(list8, 10));
                it2 = list8.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((C0601q6) it2.next()).f28417a);
                }
                arrayList4 = new ArrayList();
                size = arrayList3.size();
                while (i7 < size) {
                    obj2 = arrayList3.get(i7);
                    i7++;
                    if (!linkedHashSet.contains((String) obj2)) {
                        arrayList4.add(obj2);
                    }
                }
                String str18 = str3;
                arrayList5 = arrayList2;
                it3 = xb1.m12049a0(arrayList4, 500).iterator();
                str4 = str18;
                str5 = str11;
                list3 = list2;
                list4 = list8;
                while (it3.hasNext()) {
                    List list9 = (List) it3.next();
                    c0600q5.f28348l = c0047b7;
                    c0600q5.f28349m = str5;
                    c0600q5.f28350n = list3;
                    c0600q5.f28351o = str4;
                    c0600q5.f28352p = arrayList5;
                    c0600q5.f28353q = list4;
                    c0600q5.f28354r = it3;
                    c0600q5.f28355s = null;
                    c0600q5.f28359w = 2;
                    c0047b7.getClass();
                    sb = new StringBuilder("DELETE FROM activity_event WHERE ownerKey = ? AND eventId IN (");
                    size3 = list9.size();
                    while (i4 < size3) {
                        sb.append("?");
                        if (i4 < size3 - 1) {
                            sb.append(",");
                        }
                    }
                    sb.append(")");
                    objM2475Q2 = ds7.m2475Q(c0600q5, new C0786v5(sb.toString(), str5, list9), c0047b7.f2159a, false, true);
                    if (objM2475Q2 != ap1Var) {
                        objM2475Q2 = dc9Var2;
                    }
                    if (objM2475Q2 == ap1Var) {
                        return ap1Var;
                    }
                }
                linkedHashSet2 = new LinkedHashSet();
                it4 = list4.iterator();
                while (it4.hasNext()) {
                    linkedHashSet2.add(((C0601q6) it4.next()).f28417a);
                }
                it5 = list4.iterator();
                if (it5.hasNext()) {
                    l = null;
                } else {
                    l = new Long(((C0601q6) it5.next()).f28418b);
                    while (it5.hasNext()) {
                        l2 = new Long(((C0601q6) it5.next()).f28418b);
                        if (l.compareTo(l2) < 0) {
                            l = l2;
                        }
                    }
                }
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = -1;
                }
                j = jLongValue + 1;
                arrayList6 = new ArrayList();
                while (r8.hasNext()) {
                    if (!linkedHashSet2.contains(((t06) obj6).mo7032b())) {
                        arrayList6.add(obj6);
                    }
                }
                arrayList7 = new ArrayList(yb1.m12566V(arrayList6, 10));
                i = 0;
                i2 = 0;
                while (i2 < size2) {
                    obj3 = arrayList6.get(i2);
                    i2++;
                    i3 = i + 1;
                    if (i < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    t06 t06Var2 = (t06) obj3;
                    String str19 = str5;
                    arrayList7.add(new C0564p6(j + ((long) i), t06Var2.mo7032b(), str19, AbstractC0454m7.f20948a.m2764d(t06.Companion.serializer(), t06Var2)));
                    str5 = str19;
                    i = i3;
                    dc9Var2 = dc9Var2;
                }
                dc9Var = dc9Var2;
                str6 = str5;
                if (arrayList7.isEmpty()) {
                    c0600q5.f28348l = c0047b7;
                    c0600q5.f28349m = str6;
                    c0600q5.f28350n = null;
                    c0600q5.f28351o = str4;
                    c0600q5.f28352p = arrayList5;
                    c0600q5.f28353q = null;
                    c0600q5.f28354r = null;
                    c0600q5.f28355s = null;
                    c0600q5.f28356t = j;
                    c0600q5.f28359w = 3;
                    objM2475Q = ds7.m2475Q(c0600q5, new C0483n(c0047b7, arrayList7, (byte) 1), c0047b7.f2159a, false, true);
                    if (objM2475Q != ap1Var) {
                        objM2475Q = dc9Var;
                    }
                    if (objM2475Q != ap1Var) {
                        j2 = j;
                        j = j2;
                        str7 = str6;
                        it6 = arrayList5.iterator();
                        j3 = j;
                        c0047b8 = c0047b7;
                        while (it6.hasNext()) {
                            s06 s06Var3 = (s06) it6.next();
                            String str110 = s06Var3.f31384a;
                            String strM2764d3 = AbstractC0454m7.f20948a.m2764d(t06.Companion.serializer(), s06Var3);
                            c0600q5.f28348l = c0047b8;
                            c0600q5.f28349m = str7;
                            c0600q5.f28350n = null;
                            c0600q5.f28351o = str4;
                            c0600q5.f28352p = null;
                            c0600q5.f28353q = null;
                            c0600q5.f28354r = null;
                            c0600q5.f28355s = it6;
                            c0600q5.f28356t = j3;
                            c0600q5.f28359w = 4;
                            objM2475Q3 = ds7.m2475Q(c0600q5, new C0749u5(strM2764d3, str7, str110, (byte) 0), c0047b8.f2159a, false, true);
                            if (objM2475Q3 != ap1Var) {
                                objM2475Q3 = dc9Var;
                            }
                            if (objM2475Q3 == ap1Var) {
                            }
                        }
                        c0600q5.f28348l = c0047b8;
                        c0600q5.f28349m = str7;
                        c0600q5.f28350n = null;
                        c0600q5.f28351o = str4;
                        c0600q5.f28352p = null;
                        c0600q5.f28353q = null;
                        c0600q5.f28354r = null;
                        c0600q5.f28355s = null;
                        c0600q5.f28356t = j3;
                        c0600q5.f28359w = 5;
                        objM2475Q6 = ds7.m2475Q(c0600q5, new C0712t5(str7, (byte) 1), c0047b8.f2159a, true, false);
                        if (objM2475Q6 != ap1Var) {
                            str8 = str4;
                            str9 = str7;
                            c0452m5 = (C0452m5) objM2475Q6;
                            if (str8 == null) {
                                if (c0452m5 != null) {
                                    c0600q5.f28348l = null;
                                    c0600q5.f28349m = null;
                                    c0600q5.f28350n = null;
                                    c0600q5.f28351o = null;
                                    c0600q5.f28352p = null;
                                    c0600q5.f28353q = null;
                                    c0600q5.f28354r = null;
                                    c0600q5.f28355s = null;
                                    c0600q5.f28356t = j3;
                                    c0600q5.f28359w = 6;
                                    objM2475Q5 = ds7.m2475Q(c0600q5, new C0712t5(str9, (byte) 2), c0047b8.f2159a, false, true);
                                    if (objM2475Q5 == ap1Var) {
                                        obj5 = objM2475Q5;
                                    } else {
                                        obj5 = dc9Var;
                                    }
                                    if (obj5 != ap1Var) {
                                        return obj5;
                                    }
                                }
                                return dc9Var;
                            }
                            if (c0452m5 != null) {
                                str10 = c0452m5.f20864b;
                            } else {
                                str10 = null;
                            }
                            if (!str8.equals(str10)) {
                                C0452m5 c0452m8 = new C0452m5(str9, str8);
                                c0600q5.f28348l = null;
                                c0600q5.f28349m = null;
                                c0600q5.f28350n = null;
                                c0600q5.f28351o = null;
                                c0600q5.f28352p = null;
                                c0600q5.f28353q = null;
                                c0600q5.f28354r = null;
                                c0600q5.f28355s = null;
                                c0600q5.f28356t = j3;
                                c0600q5.f28359w = 7;
                                objM2475Q4 = ds7.m2475Q(c0600q5, new C0483n(c0047b8, c0452m8, (byte) 2), c0047b8.f2159a, false, true);
                                if (objM2475Q4 == ap1Var) {
                                    obj4 = objM2475Q4;
                                } else {
                                    obj4 = dc9Var;
                                }
                                if (obj4 == ap1Var) {
                                    return obj4;
                                }
                            }
                            return dc9Var;
                        }
                    }
                } else {
                    str7 = str6;
                    it6 = arrayList5.iterator();
                    j3 = j;
                    c0047b8 = c0047b7;
                    while (it6.hasNext()) {
                        s06 s06Var4 = (s06) it6.next();
                        String str111 = s06Var4.f31384a;
                        String strM2764d4 = AbstractC0454m7.f20948a.m2764d(t06.Companion.serializer(), s06Var4);
                        c0600q5.f28348l = c0047b8;
                        c0600q5.f28349m = str7;
                        c0600q5.f28350n = null;
                        c0600q5.f28351o = str4;
                        c0600q5.f28352p = null;
                        c0600q5.f28353q = null;
                        c0600q5.f28354r = null;
                        c0600q5.f28355s = it6;
                        c0600q5.f28356t = j3;
                        c0600q5.f28359w = 4;
                        objM2475Q3 = ds7.m2475Q(c0600q5, new C0749u5(strM2764d4, str7, str111, (byte) 0), c0047b8.f2159a, false, true);
                        if (objM2475Q3 != ap1Var) {
                            objM2475Q3 = dc9Var;
                        }
                        if (objM2475Q3 == ap1Var) {
                        }
                    }
                    c0600q5.f28348l = c0047b8;
                    c0600q5.f28349m = str7;
                    c0600q5.f28350n = null;
                    c0600q5.f28351o = str4;
                    c0600q5.f28352p = null;
                    c0600q5.f28353q = null;
                    c0600q5.f28354r = null;
                    c0600q5.f28355s = null;
                    c0600q5.f28356t = j3;
                    c0600q5.f28359w = 5;
                    objM2475Q6 = ds7.m2475Q(c0600q5, new C0712t5(str7, (byte) 1), c0047b8.f2159a, true, false);
                    if (objM2475Q6 != ap1Var) {
                        str8 = str4;
                        str9 = str7;
                        c0452m5 = (C0452m5) objM2475Q6;
                        if (str8 == null) {
                            if (c0452m5 != null) {
                                c0600q5.f28348l = null;
                                c0600q5.f28349m = null;
                                c0600q5.f28350n = null;
                                c0600q5.f28351o = null;
                                c0600q5.f28352p = null;
                                c0600q5.f28353q = null;
                                c0600q5.f28354r = null;
                                c0600q5.f28355s = null;
                                c0600q5.f28356t = j3;
                                c0600q5.f28359w = 6;
                                objM2475Q5 = ds7.m2475Q(c0600q5, new C0712t5(str9, (byte) 2), c0047b8.f2159a, false, true);
                                if (objM2475Q5 == ap1Var) {
                                    obj5 = objM2475Q5;
                                } else {
                                    obj5 = dc9Var;
                                }
                                if (obj5 != ap1Var) {
                                    return obj5;
                                }
                            }
                            return dc9Var;
                        }
                        if (c0452m5 != null) {
                            str10 = c0452m5.f20864b;
                        } else {
                            str10 = null;
                        }
                        if (!str8.equals(str10)) {
                            C0452m5 c0452m9 = new C0452m5(str9, str8);
                            c0600q5.f28348l = null;
                            c0600q5.f28349m = null;
                            c0600q5.f28350n = null;
                            c0600q5.f28351o = null;
                            c0600q5.f28352p = null;
                            c0600q5.f28353q = null;
                            c0600q5.f28354r = null;
                            c0600q5.f28355s = null;
                            c0600q5.f28356t = j3;
                            c0600q5.f28359w = 7;
                            objM2475Q4 = ds7.m2475Q(c0600q5, new C0483n(c0047b8, c0452m9, (byte) 2), c0047b8.f2159a, false, true);
                            if (objM2475Q4 == ap1Var) {
                                obj4 = objM2475Q4;
                            } else {
                                obj4 = dc9Var;
                            }
                            if (obj4 == ap1Var) {
                                return obj4;
                            }
                        }
                        return dc9Var;
                    }
                }
                return ap1Var;
            case 2:
                it3 = c0600q5.f28354r;
                list4 = c0600q5.f28353q;
                arrayList5 = c0600q5.f28352p;
                String str20 = c0600q5.f28351o;
                list3 = c0600q5.f28350n;
                str5 = c0600q5.f28349m;
                C0047b6 c0047b9 = c0600q5.f28348l;
                yy4.m12769w(objM2475Q6);
                str4 = str20;
                c0047b7 = c0047b9;
                while (it3.hasNext()) {
                    List list10 = (List) it3.next();
                    c0600q5.f28348l = c0047b7;
                    c0600q5.f28349m = str5;
                    c0600q5.f28350n = list3;
                    c0600q5.f28351o = str4;
                    c0600q5.f28352p = arrayList5;
                    c0600q5.f28353q = list4;
                    c0600q5.f28354r = it3;
                    c0600q5.f28355s = null;
                    c0600q5.f28359w = 2;
                    c0047b7.getClass();
                    sb = new StringBuilder("DELETE FROM activity_event WHERE ownerKey = ? AND eventId IN (");
                    size3 = list10.size();
                    while (i4 < size3) {
                        sb.append("?");
                        if (i4 < size3 - 1) {
                            sb.append(",");
                        }
                    }
                    sb.append(")");
                    objM2475Q2 = ds7.m2475Q(c0600q5, new C0786v5(sb.toString(), str5, list10), c0047b7.f2159a, false, true);
                    if (objM2475Q2 != ap1Var) {
                        objM2475Q2 = dc9Var2;
                    }
                    if (objM2475Q2 == ap1Var) {
                        return ap1Var;
                    }
                }
                linkedHashSet2 = new LinkedHashSet();
                it4 = list4.iterator();
                while (it4.hasNext()) {
                    linkedHashSet2.add(((C0601q6) it4.next()).f28417a);
                }
                it5 = list4.iterator();
                if (it5.hasNext()) {
                    l = null;
                } else {
                    l = new Long(((C0601q6) it5.next()).f28418b);
                    while (it5.hasNext()) {
                        l2 = new Long(((C0601q6) it5.next()).f28418b);
                        if (l.compareTo(l2) < 0) {
                            l = l2;
                        }
                    }
                }
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = -1;
                }
                j = jLongValue + 1;
                arrayList6 = new ArrayList();
                while (r8.hasNext()) {
                    if (!linkedHashSet2.contains(((t06) obj6).mo7032b())) {
                        arrayList6.add(obj6);
                    }
                }
                arrayList7 = new ArrayList(yb1.m12566V(arrayList6, 10));
                i = 0;
                i2 = 0;
                while (i2 < size2) {
                    obj3 = arrayList6.get(i2);
                    i2++;
                    i3 = i + 1;
                    if (i < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    t06 t06Var3 = (t06) obj3;
                    String str112 = str5;
                    arrayList7.add(new C0564p6(j + ((long) i), t06Var3.mo7032b(), str112, AbstractC0454m7.f20948a.m2764d(t06.Companion.serializer(), t06Var3)));
                    str5 = str112;
                    i = i3;
                    dc9Var2 = dc9Var2;
                }
                dc9Var = dc9Var2;
                str6 = str5;
                if (arrayList7.isEmpty()) {
                    c0600q5.f28348l = c0047b7;
                    c0600q5.f28349m = str6;
                    c0600q5.f28350n = null;
                    c0600q5.f28351o = str4;
                    c0600q5.f28352p = arrayList5;
                    c0600q5.f28353q = null;
                    c0600q5.f28354r = null;
                    c0600q5.f28355s = null;
                    c0600q5.f28356t = j;
                    c0600q5.f28359w = 3;
                    objM2475Q = ds7.m2475Q(c0600q5, new C0483n(c0047b7, arrayList7, (byte) 1), c0047b7.f2159a, false, true);
                    if (objM2475Q != ap1Var) {
                        objM2475Q = dc9Var;
                    }
                    if (objM2475Q != ap1Var) {
                        j2 = j;
                        j = j2;
                        str7 = str6;
                        it6 = arrayList5.iterator();
                        j3 = j;
                        c0047b8 = c0047b7;
                        while (it6.hasNext()) {
                            s06 s06Var5 = (s06) it6.next();
                            String str113 = s06Var5.f31384a;
                            String strM2764d5 = AbstractC0454m7.f20948a.m2764d(t06.Companion.serializer(), s06Var5);
                            c0600q5.f28348l = c0047b8;
                            c0600q5.f28349m = str7;
                            c0600q5.f28350n = null;
                            c0600q5.f28351o = str4;
                            c0600q5.f28352p = null;
                            c0600q5.f28353q = null;
                            c0600q5.f28354r = null;
                            c0600q5.f28355s = it6;
                            c0600q5.f28356t = j3;
                            c0600q5.f28359w = 4;
                            objM2475Q3 = ds7.m2475Q(c0600q5, new C0749u5(strM2764d5, str7, str113, (byte) 0), c0047b8.f2159a, false, true);
                            if (objM2475Q3 != ap1Var) {
                                objM2475Q3 = dc9Var;
                            }
                            if (objM2475Q3 == ap1Var) {
                            }
                        }
                        c0600q5.f28348l = c0047b8;
                        c0600q5.f28349m = str7;
                        c0600q5.f28350n = null;
                        c0600q5.f28351o = str4;
                        c0600q5.f28352p = null;
                        c0600q5.f28353q = null;
                        c0600q5.f28354r = null;
                        c0600q5.f28355s = null;
                        c0600q5.f28356t = j3;
                        c0600q5.f28359w = 5;
                        objM2475Q6 = ds7.m2475Q(c0600q5, new C0712t5(str7, (byte) 1), c0047b8.f2159a, true, false);
                        if (objM2475Q6 != ap1Var) {
                            str8 = str4;
                            str9 = str7;
                            c0452m5 = (C0452m5) objM2475Q6;
                            if (str8 == null) {
                                if (c0452m5 != null) {
                                    c0600q5.f28348l = null;
                                    c0600q5.f28349m = null;
                                    c0600q5.f28350n = null;
                                    c0600q5.f28351o = null;
                                    c0600q5.f28352p = null;
                                    c0600q5.f28353q = null;
                                    c0600q5.f28354r = null;
                                    c0600q5.f28355s = null;
                                    c0600q5.f28356t = j3;
                                    c0600q5.f28359w = 6;
                                    objM2475Q5 = ds7.m2475Q(c0600q5, new C0712t5(str9, (byte) 2), c0047b8.f2159a, false, true);
                                    if (objM2475Q5 == ap1Var) {
                                        obj5 = objM2475Q5;
                                    } else {
                                        obj5 = dc9Var;
                                    }
                                    if (obj5 != ap1Var) {
                                        return obj5;
                                    }
                                }
                                return dc9Var;
                            }
                            if (c0452m5 != null) {
                                str10 = c0452m5.f20864b;
                            } else {
                                str10 = null;
                            }
                            if (!str8.equals(str10)) {
                                C0452m5 c0452m10 = new C0452m5(str9, str8);
                                c0600q5.f28348l = null;
                                c0600q5.f28349m = null;
                                c0600q5.f28350n = null;
                                c0600q5.f28351o = null;
                                c0600q5.f28352p = null;
                                c0600q5.f28353q = null;
                                c0600q5.f28354r = null;
                                c0600q5.f28355s = null;
                                c0600q5.f28356t = j3;
                                c0600q5.f28359w = 7;
                                objM2475Q4 = ds7.m2475Q(c0600q5, new C0483n(c0047b8, c0452m10, (byte) 2), c0047b8.f2159a, false, true);
                                if (objM2475Q4 == ap1Var) {
                                    obj4 = objM2475Q4;
                                } else {
                                    obj4 = dc9Var;
                                }
                                if (obj4 == ap1Var) {
                                    return obj4;
                                }
                            }
                            return dc9Var;
                        }
                    }
                } else {
                    str7 = str6;
                    it6 = arrayList5.iterator();
                    j3 = j;
                    c0047b8 = c0047b7;
                    while (it6.hasNext()) {
                        s06 s06Var6 = (s06) it6.next();
                        String str114 = s06Var6.f31384a;
                        String strM2764d6 = AbstractC0454m7.f20948a.m2764d(t06.Companion.serializer(), s06Var6);
                        c0600q5.f28348l = c0047b8;
                        c0600q5.f28349m = str7;
                        c0600q5.f28350n = null;
                        c0600q5.f28351o = str4;
                        c0600q5.f28352p = null;
                        c0600q5.f28353q = null;
                        c0600q5.f28354r = null;
                        c0600q5.f28355s = it6;
                        c0600q5.f28356t = j3;
                        c0600q5.f28359w = 4;
                        objM2475Q3 = ds7.m2475Q(c0600q5, new C0749u5(strM2764d6, str7, str114, (byte) 0), c0047b8.f2159a, false, true);
                        if (objM2475Q3 != ap1Var) {
                            objM2475Q3 = dc9Var;
                        }
                        if (objM2475Q3 == ap1Var) {
                        }
                    }
                    c0600q5.f28348l = c0047b8;
                    c0600q5.f28349m = str7;
                    c0600q5.f28350n = null;
                    c0600q5.f28351o = str4;
                    c0600q5.f28352p = null;
                    c0600q5.f28353q = null;
                    c0600q5.f28354r = null;
                    c0600q5.f28355s = null;
                    c0600q5.f28356t = j3;
                    c0600q5.f28359w = 5;
                    objM2475Q6 = ds7.m2475Q(c0600q5, new C0712t5(str7, (byte) 1), c0047b8.f2159a, true, false);
                    if (objM2475Q6 != ap1Var) {
                        str8 = str4;
                        str9 = str7;
                        c0452m5 = (C0452m5) objM2475Q6;
                        if (str8 == null) {
                            if (c0452m5 != null) {
                                c0600q5.f28348l = null;
                                c0600q5.f28349m = null;
                                c0600q5.f28350n = null;
                                c0600q5.f28351o = null;
                                c0600q5.f28352p = null;
                                c0600q5.f28353q = null;
                                c0600q5.f28354r = null;
                                c0600q5.f28355s = null;
                                c0600q5.f28356t = j3;
                                c0600q5.f28359w = 6;
                                objM2475Q5 = ds7.m2475Q(c0600q5, new C0712t5(str9, (byte) 2), c0047b8.f2159a, false, true);
                                if (objM2475Q5 == ap1Var) {
                                    obj5 = objM2475Q5;
                                } else {
                                    obj5 = dc9Var;
                                }
                                if (obj5 != ap1Var) {
                                    return obj5;
                                }
                            }
                            return dc9Var;
                        }
                        if (c0452m5 != null) {
                            str10 = c0452m5.f20864b;
                        } else {
                            str10 = null;
                        }
                        if (!str8.equals(str10)) {
                            C0452m5 c0452m11 = new C0452m5(str9, str8);
                            c0600q5.f28348l = null;
                            c0600q5.f28349m = null;
                            c0600q5.f28350n = null;
                            c0600q5.f28351o = null;
                            c0600q5.f28352p = null;
                            c0600q5.f28353q = null;
                            c0600q5.f28354r = null;
                            c0600q5.f28355s = null;
                            c0600q5.f28356t = j3;
                            c0600q5.f28359w = 7;
                            objM2475Q4 = ds7.m2475Q(c0600q5, new C0483n(c0047b8, c0452m11, (byte) 2), c0047b8.f2159a, false, true);
                            if (objM2475Q4 == ap1Var) {
                                obj4 = objM2475Q4;
                            } else {
                                obj4 = dc9Var;
                            }
                            if (obj4 == ap1Var) {
                                return obj4;
                            }
                        }
                        return dc9Var;
                    }
                }
                return ap1Var;
            case 3:
                j2 = c0600q5.f28356t;
                arrayList5 = c0600q5.f28352p;
                str4 = c0600q5.f28351o;
                str6 = c0600q5.f28349m;
                c0047b7 = c0600q5.f28348l;
                yy4.m12769w(objM2475Q6);
                dc9Var = dc9Var2;
                j = j2;
                str7 = str6;
                it6 = arrayList5.iterator();
                j3 = j;
                c0047b8 = c0047b7;
                while (it6.hasNext()) {
                    s06 s06Var7 = (s06) it6.next();
                    String str115 = s06Var7.f31384a;
                    String strM2764d7 = AbstractC0454m7.f20948a.m2764d(t06.Companion.serializer(), s06Var7);
                    c0600q5.f28348l = c0047b8;
                    c0600q5.f28349m = str7;
                    c0600q5.f28350n = null;
                    c0600q5.f28351o = str4;
                    c0600q5.f28352p = null;
                    c0600q5.f28353q = null;
                    c0600q5.f28354r = null;
                    c0600q5.f28355s = it6;
                    c0600q5.f28356t = j3;
                    c0600q5.f28359w = 4;
                    objM2475Q3 = ds7.m2475Q(c0600q5, new C0749u5(strM2764d7, str7, str115, (byte) 0), c0047b8.f2159a, false, true);
                    if (objM2475Q3 != ap1Var) {
                        objM2475Q3 = dc9Var;
                    }
                    if (objM2475Q3 == ap1Var) {
                        return ap1Var;
                    }
                }
                c0600q5.f28348l = c0047b8;
                c0600q5.f28349m = str7;
                c0600q5.f28350n = null;
                c0600q5.f28351o = str4;
                c0600q5.f28352p = null;
                c0600q5.f28353q = null;
                c0600q5.f28354r = null;
                c0600q5.f28355s = null;
                c0600q5.f28356t = j3;
                c0600q5.f28359w = 5;
                objM2475Q6 = ds7.m2475Q(c0600q5, new C0712t5(str7, (byte) 1), c0047b8.f2159a, true, false);
                if (objM2475Q6 != ap1Var) {
                    str8 = str4;
                    str9 = str7;
                    c0452m5 = (C0452m5) objM2475Q6;
                    if (str8 == null) {
                        if (c0452m5 != null) {
                            c0600q5.f28348l = null;
                            c0600q5.f28349m = null;
                            c0600q5.f28350n = null;
                            c0600q5.f28351o = null;
                            c0600q5.f28352p = null;
                            c0600q5.f28353q = null;
                            c0600q5.f28354r = null;
                            c0600q5.f28355s = null;
                            c0600q5.f28356t = j3;
                            c0600q5.f28359w = 6;
                            objM2475Q5 = ds7.m2475Q(c0600q5, new C0712t5(str9, (byte) 2), c0047b8.f2159a, false, true);
                            if (objM2475Q5 == ap1Var) {
                                obj5 = objM2475Q5;
                            } else {
                                obj5 = dc9Var;
                            }
                            if (obj5 != ap1Var) {
                                return obj5;
                            }
                        }
                        return dc9Var;
                    }
                    if (c0452m5 != null) {
                        str10 = c0452m5.f20864b;
                    } else {
                        str10 = null;
                    }
                    if (!str8.equals(str10)) {
                        C0452m5 c0452m12 = new C0452m5(str9, str8);
                        c0600q5.f28348l = null;
                        c0600q5.f28349m = null;
                        c0600q5.f28350n = null;
                        c0600q5.f28351o = null;
                        c0600q5.f28352p = null;
                        c0600q5.f28353q = null;
                        c0600q5.f28354r = null;
                        c0600q5.f28355s = null;
                        c0600q5.f28356t = j3;
                        c0600q5.f28359w = 7;
                        objM2475Q4 = ds7.m2475Q(c0600q5, new C0483n(c0047b8, c0452m12, (byte) 2), c0047b8.f2159a, false, true);
                        if (objM2475Q4 == ap1Var) {
                            obj4 = objM2475Q4;
                        } else {
                            obj4 = dc9Var;
                        }
                        if (obj4 == ap1Var) {
                            return obj4;
                        }
                    }
                    return dc9Var;
                }
                return ap1Var;
            case 4:
                j3 = c0600q5.f28356t;
                it6 = c0600q5.f28355s;
                str4 = c0600q5.f28351o;
                String str21 = c0600q5.f28349m;
                c0047b7 = c0600q5.f28348l;
                yy4.m12769w(objM2475Q6);
                str7 = str21;
                dc9Var = dc9Var2;
                c0047b8 = c0047b7;
                while (it6.hasNext()) {
                    s06 s06Var8 = (s06) it6.next();
                    String str116 = s06Var8.f31384a;
                    String strM2764d8 = AbstractC0454m7.f20948a.m2764d(t06.Companion.serializer(), s06Var8);
                    c0600q5.f28348l = c0047b8;
                    c0600q5.f28349m = str7;
                    c0600q5.f28350n = null;
                    c0600q5.f28351o = str4;
                    c0600q5.f28352p = null;
                    c0600q5.f28353q = null;
                    c0600q5.f28354r = null;
                    c0600q5.f28355s = it6;
                    c0600q5.f28356t = j3;
                    c0600q5.f28359w = 4;
                    objM2475Q3 = ds7.m2475Q(c0600q5, new C0749u5(strM2764d8, str7, str116, (byte) 0), c0047b8.f2159a, false, true);
                    if (objM2475Q3 != ap1Var) {
                        objM2475Q3 = dc9Var;
                    }
                    if (objM2475Q3 == ap1Var) {
                        return ap1Var;
                    }
                }
                c0600q5.f28348l = c0047b8;
                c0600q5.f28349m = str7;
                c0600q5.f28350n = null;
                c0600q5.f28351o = str4;
                c0600q5.f28352p = null;
                c0600q5.f28353q = null;
                c0600q5.f28354r = null;
                c0600q5.f28355s = null;
                c0600q5.f28356t = j3;
                c0600q5.f28359w = 5;
                objM2475Q6 = ds7.m2475Q(c0600q5, new C0712t5(str7, (byte) 1), c0047b8.f2159a, true, false);
                if (objM2475Q6 != ap1Var) {
                    str8 = str4;
                    str9 = str7;
                    c0452m5 = (C0452m5) objM2475Q6;
                    if (str8 == null) {
                        if (c0452m5 != null) {
                            c0600q5.f28348l = null;
                            c0600q5.f28349m = null;
                            c0600q5.f28350n = null;
                            c0600q5.f28351o = null;
                            c0600q5.f28352p = null;
                            c0600q5.f28353q = null;
                            c0600q5.f28354r = null;
                            c0600q5.f28355s = null;
                            c0600q5.f28356t = j3;
                            c0600q5.f28359w = 6;
                            objM2475Q5 = ds7.m2475Q(c0600q5, new C0712t5(str9, (byte) 2), c0047b8.f2159a, false, true);
                            if (objM2475Q5 == ap1Var) {
                                obj5 = objM2475Q5;
                            } else {
                                obj5 = dc9Var;
                            }
                            if (obj5 != ap1Var) {
                                return obj5;
                            }
                        }
                        return dc9Var;
                    }
                    if (c0452m5 != null) {
                        str10 = c0452m5.f20864b;
                    } else {
                        str10 = null;
                    }
                    if (!str8.equals(str10)) {
                        C0452m5 c0452m13 = new C0452m5(str9, str8);
                        c0600q5.f28348l = null;
                        c0600q5.f28349m = null;
                        c0600q5.f28350n = null;
                        c0600q5.f28351o = null;
                        c0600q5.f28352p = null;
                        c0600q5.f28353q = null;
                        c0600q5.f28354r = null;
                        c0600q5.f28355s = null;
                        c0600q5.f28356t = j3;
                        c0600q5.f28359w = 7;
                        objM2475Q4 = ds7.m2475Q(c0600q5, new C0483n(c0047b8, c0452m13, (byte) 2), c0047b8.f2159a, false, true);
                        if (objM2475Q4 == ap1Var) {
                            obj4 = objM2475Q4;
                        } else {
                            obj4 = dc9Var;
                        }
                        if (obj4 == ap1Var) {
                            return obj4;
                        }
                    }
                    return dc9Var;
                }
                return ap1Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                j3 = c0600q5.f28356t;
                str8 = c0600q5.f28351o;
                str9 = c0600q5.f28349m;
                c0047b8 = c0600q5.f28348l;
                yy4.m12769w(objM2475Q6);
                dc9Var = dc9Var2;
                c0452m5 = (C0452m5) objM2475Q6;
                if (str8 == null) {
                    if (c0452m5 != null) {
                        c0600q5.f28348l = null;
                        c0600q5.f28349m = null;
                        c0600q5.f28350n = null;
                        c0600q5.f28351o = null;
                        c0600q5.f28352p = null;
                        c0600q5.f28353q = null;
                        c0600q5.f28354r = null;
                        c0600q5.f28355s = null;
                        c0600q5.f28356t = j3;
                        c0600q5.f28359w = 6;
                        objM2475Q5 = ds7.m2475Q(c0600q5, new C0712t5(str9, (byte) 2), c0047b8.f2159a, false, true);
                        if (objM2475Q5 == ap1Var) {
                            obj5 = objM2475Q5;
                        } else {
                            obj5 = dc9Var;
                        }
                        if (obj5 != ap1Var) {
                            return obj5;
                        }
                        return ap1Var;
                    }
                    return dc9Var;
                }
                if (c0452m5 != null) {
                    str10 = c0452m5.f20864b;
                } else {
                    str10 = null;
                }
                if (!str8.equals(str10)) {
                    C0452m5 c0452m14 = new C0452m5(str9, str8);
                    c0600q5.f28348l = null;
                    c0600q5.f28349m = null;
                    c0600q5.f28350n = null;
                    c0600q5.f28351o = null;
                    c0600q5.f28352p = null;
                    c0600q5.f28353q = null;
                    c0600q5.f28354r = null;
                    c0600q5.f28355s = null;
                    c0600q5.f28356t = j3;
                    c0600q5.f28359w = 7;
                    objM2475Q4 = ds7.m2475Q(c0600q5, new C0483n(c0047b8, c0452m14, (byte) 2), c0047b8.f2159a, false, true);
                    if (objM2475Q4 == ap1Var) {
                        obj4 = objM2475Q4;
                    } else {
                        obj4 = dc9Var;
                    }
                    if (obj4 == ap1Var) {
                        return ap1Var;
                    }
                    return obj4;
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                yy4.m12769w(objM2475Q6);
                return objM2475Q6;
            default:
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static Object m919b(C0047b6 c0047b6, pn1 pn1Var) {
        C0638r5 c0638r5;
        if (pn1Var instanceof C0638r5) {
            c0638r5 = (C0638r5) pn1Var;
            int i = c0638r5.f29998o;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0638r5.f29998o = i - Integer.MIN_VALUE;
            } else {
                c0638r5 = new C0638r5(c0047b6, pn1Var);
            }
        } else {
            c0638r5 = new C0638r5(c0047b6, pn1Var);
        }
        Object obj = c0638r5.f29996m;
        int i2 = c0638r5.f29998o;
        Object obj2 = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            c0638r5.f29995l = c0047b6;
            c0638r5.f29998o = 1;
            Object objM2475Q = ds7.m2475Q(c0638r5, new C0856x1((byte) 9), c0047b6.f2159a, false, true);
            if (objM2475Q != ap1Var) {
                objM2475Q = obj2;
            }
            if (objM2475Q != ap1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        c0047b6 = c0638r5.f29995l;
        yy4.m12769w(obj);
        c0638r5.f29995l = null;
        c0638r5.f29998o = 2;
        Object objM2475Q2 = ds7.m2475Q(c0638r5, new C0856x1((byte) 8), c0047b6.f2159a, false, true);
        if (objM2475Q2 == ap1Var) {
            obj2 = objM2475Q2;
        }
        return obj2 == ap1Var ? ap1Var : obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static Object m920c(C0047b6 c0047b6, String str, pn1 pn1Var) {
        C0675s5 c0675s5;
        List list;
        if (pn1Var instanceof C0675s5) {
            c0675s5 = (C0675s5) pn1Var;
            int i = c0675s5.f31588q;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0675s5.f31588q = i - Integer.MIN_VALUE;
            } else {
                c0675s5 = new C0675s5(c0047b6, pn1Var);
            }
        } else {
            c0675s5 = new C0675s5(c0047b6, pn1Var);
        }
        Object objM2475Q = c0675s5.f31586o;
        int i2 = c0675s5.f31588q;
        byte b = 0;
        byte b2 = 1;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objM2475Q);
            c0675s5.f31583l = c0047b6;
            c0675s5.f31584m = str;
            c0675s5.f31588q = 1;
            objM2475Q = ds7.m2475Q(c0675s5, new C0712t5(str, b), c0047b6.f2159a, true, false);
            if (objM2475Q != ap1Var) {
            }
            return ap1Var;
        }
        if (i2 == 1) {
            str = c0675s5.f31584m;
            c0047b6 = c0675s5.f31583l;
            yy4.m12769w(objM2475Q);
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = c0675s5.f31585n;
            yy4.m12769w(objM2475Q);
        }
        return new bi8(list, (C0452m5) objM2475Q);
        List list2 = (List) objM2475Q;
        c0675s5.f31583l = null;
        c0675s5.f31584m = null;
        c0675s5.f31585n = list2;
        c0675s5.f31588q = 2;
        Object objM2475Q2 = ds7.m2475Q(c0675s5, new C0712t5(str, b2), c0047b6.f2159a, true, false);
        if (objM2475Q2 != ap1Var) {
            objM2475Q = objM2475Q2;
            list = list2;
            return new bi8(list, (C0452m5) objM2475Q);
        }
        return ap1Var;
    }
}
