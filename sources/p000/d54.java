package p000;

import com.skiy.lane.internal.C0103N;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d54 extends x83 implements m83 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f5535p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d54(vw3 vw3Var) {
        super(2, vw3Var, vw3.class, "setPressed", "setPressed(Ljava/lang/String;Z)V", 0);
        this.f5535p = (byte) 18;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f3 A[LOOP:0: B:36:0x00f1->B:37:0x00f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x011d A[LOOP:1: B:39:0x011b->B:40:0x011d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0146 A[LOOP:2: B:42:0x0144->B:43:0x0146, LOOP_END] */
    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        int iIndexOf;
        Integer numValueOf;
        ArrayList arrayListM12042V0;
        int size;
        boolean z;
        List list;
        ArrayList arrayList;
        int size2;
        int i;
        List list2;
        ArrayList arrayList2;
        int size3;
        int i2;
        List list3;
        ArrayList arrayList3;
        int size4;
        byte b = this.f5535p;
        Integer numValueOf2 = null;
        dc9 dc9Var = dc9.f5870a;
        int i3 = 0;
        Object obj3 = this.f41330j;
        switch (b) {
            case 0:
                g48 g48Var = (g48) obj;
                int iIntValue = ((Number) obj2).intValue();
                g48Var.getClass();
                e54 e54Var = (e54) obj3;
                e54Var.getClass();
                boolean z2 = !g48Var.mo3931k(iIntValue) && g48Var.mo537j(iIntValue).mo3925c();
                e54Var.f7146b = z2;
                return Boolean.valueOf(z2);
            case 1:
                zt0 zt0Var = (zt0) obj3;
                zt0Var.getClass();
                return zt0Var.m13139s(new vs0((byte) 0, zt0Var, null, (String) obj), (nn1) obj2);
            case 2:
                return ((zt0) obj3).m13133j((ij0) obj, (nn1) obj2);
            case 3:
                p12 p12Var = (p12) obj3;
                p12Var.getClass();
                return p12Var.m8253c(new eo1((String) obj, p12Var, null, (byte) 7), (nn1) obj2);
            case 4:
                return ((qv2) obj3).m8971a((String) obj, (nn1) obj2);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((id0) obj3).m5009t((String) obj, (nn1) obj2);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((zg5) obj3).m12951i((String) obj, (nn1) obj2);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((zg5) obj3).m12951i((String) obj, (nn1) obj2);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                long jLongValue = ((Number) obj).longValue();
                long jLongValue2 = ((Number) obj2).longValue();
                C0432lm c0432lm = (C0432lm) ((dg5) obj3);
                c0432lm.getClass();
                return Boolean.valueOf(jLongValue >= 0 && jLongValue2 >= 0 && z14.m12812k(C0103N.f4874a.b04(c0432lm.f20036k.get(), 4, jLongValue, jLongValue2, ""), "0"));
            case 9:
                return ((zg5) obj3).m12951i((String) obj, (nn1) obj2);
            case 10:
                return ((zg5) obj3).m12953k((String) obj, (nn1) obj2);
            case 11:
                return ((zg5) obj3).m12951i((String) obj, (nn1) obj2);
            case 12:
                return ((zg5) obj3).m12953k((String) obj, (nn1) obj2);
            case 13:
                return ((v78) obj3).m10973a("track", (String) obj, (nn1) obj2);
            case 14:
                qh3 qh3Var = (qh3) obj;
                y73 y73Var = (y73) obj2;
                qh3Var.getClass();
                y73Var.getClass();
                uz4 uz4Var = (uz4) obj3;
                id0 id0Var = uz4Var.f36311c;
                if (qh3Var.f28814g.f43445a != bj7.f2766l) {
                    y73Var.mo37c(jd4.m5641b(mc4.f21642d4, new Object[0]));
                } else {
                    uz4Var.m10843t();
                    long j = uz4Var.f36322n;
                    String strM5004m = id0Var.m5004m();
                    if (strM5004m != null) {
                        uz4.m10838w(uz4Var, j, id0Var.m5005n(), strM5004m, y73Var, qh3Var, true);
                    }
                }
                return dc9Var;
            case 15:
                List list4 = (List) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                list4.getClass();
                uz4 uz4Var2 = (uz4) obj3;
                uz4Var2.getClass();
                uz4Var2.m10843t();
                l86.m6593H(uz4Var2.f36312d, list4, iIntValue2, null, null, new C0563p5(EnumC0309i9.f14078j), null, null, null, 1980);
                return dc9Var;
            case 16:
                List list5 = (List) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                list5.getClass();
                uz4 uz4Var3 = (uz4) obj3;
                uz4Var3.getClass();
                uz4Var3.m10843t();
                l86.m6593H(uz4Var3.f36312d, list5, iIntValue3, null, null, new C0563p5(EnumC0309i9.f14085q), null, null, null, 1964);
                return dc9Var;
            case 17:
                return ((v78) obj3).m10973a("track", (String) obj, (nn1) obj2);
            case 18:
                String str = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str.getClass();
                vw3 vw3Var = (vw3) obj3;
                vw3Var.getClass();
                qw3 qw3Var = vw3Var.f37702b;
                qw3Var.getClass();
                if (qw3Var.m8980i(str) && qw3Var.f29444e != zBooleanValue) {
                    qw3Var.f29444e = zBooleanValue;
                    if (zBooleanValue) {
                        qw3Var.m8985n();
                    } else {
                        qw3Var.m8988q();
                    }
                }
                return dc9Var;
            case 19:
                return ((ig9) obj3).m5087l((String) obj, (nn1) obj2);
            case 20:
                return ((ig9) obj3).m5087l((String) obj, (nn1) obj2);
            case 21:
                return ((rn5) obj3).m9358c((String) obj, (nn1) obj2);
            case 22:
                return ((ig9) obj3).m5088m((List) obj, (nn1) obj2);
            case 23:
                return ((rp5) obj3).m9375a((j39) obj, (nn1) obj2);
            case 24:
                return ((ig9) obj3).m5095t((String) obj, (nn1) obj2);
            case 25:
                C0039az c0039az = (C0039az) obj3;
                c0039az.getClass();
                return c0039az.m707c((nn1) obj2, new m41((cc6) obj, (byte) 18));
            case 26:
                int iIntValue4 = ((Number) obj).intValue();
                float fFloatValue = ((Number) obj2).floatValue();
                l86 l86Var = (l86) obj3;
                s86 s86Var = l86Var.f19334R.f36627e;
                s86Var.getClass();
                if (iIntValue4 >= 0 && iIntValue4 < s86.f31793b.size()) {
                    ArrayList arrayList4 = s86Var.f31794a;
                    ArrayList arrayList5 = new ArrayList(yb1.m12566V(arrayList4, 10));
                    int size5 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size5) {
                        Object obj4 = arrayList4.get(i4);
                        i4++;
                        int i5 = i3 + 1;
                        if (i3 < 0) {
                            zl5.m13018R();
                            throw null;
                        }
                        float fFloatValue2 = ((Number) obj4).floatValue();
                        if (iIntValue4 == i3) {
                            fFloatValue2 = fFloatValue;
                        }
                        arrayList5.add(Float.valueOf(fFloatValue2));
                        i3 = i5;
                    }
                    s86Var = new s86(arrayList5);
                }
                if (!s86Var.equals(l86Var.f19334R.f36627e)) {
                    l86Var.m6658s0(s86Var, null);
                }
                return dc9Var;
            case 27:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                str2.getClass();
                l86 l86Var2 = (l86) obj3;
                l86Var2.getClass();
                sa6 sa6Var = (sa6) l86Var2.f19399y.f32186i.getValue();
                j39 j39VarM9709c = sa6Var.m9709c();
                int i6 = sa6Var.f32008b;
                List list6 = sa6Var.f32020n;
                if (j39VarM9709c != null && (iIndexOf = list6.indexOf(str2)) > i6) {
                    if (str3 != null) {
                        int iIndexOf2 = list6.indexOf(str3);
                        numValueOf = Integer.valueOf(iIndexOf2);
                        if (iIndexOf2 <= i6) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                        }
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf == null) {
                        arrayListM12042V0 = xb1.m12042V0(l86Var2.f19380o0);
                        int iIntValue5 = ((Number) arrayListM12042V0.remove(iIndexOf)).intValue();
                        if (numValueOf2 != null) {
                            size = arrayListM12042V0.indexOf(Integer.valueOf(numValueOf2.intValue()));
                        } else {
                            size = arrayListM12042V0.size();
                        }
                        arrayListM12042V0.add(size, Integer.valueOf(iIntValue5));
                        if (!arrayListM12042V0.equals(l86Var2.f19380o0)) {
                            z = sa6Var.f32016j;
                            l86Var2.f19382p0 = z;
                            if (z) {
                                l86Var2.f19380o0 = arrayListM12042V0;
                            } else {
                                list = l86Var2.f19354b0;
                                arrayList = new ArrayList(yb1.m12566V(arrayListM12042V0, 10));
                                size2 = arrayListM12042V0.size();
                                i = 0;
                                while (i < size2) {
                                    Object obj5 = arrayListM12042V0.get(i);
                                    i++;
                                    arrayList.add((j39) list.get(((Number) obj5).intValue()));
                                }
                                l86Var2.f19354b0 = arrayList;
                                list2 = l86Var2.f19356c0;
                                arrayList2 = new ArrayList(yb1.m12566V(arrayListM12042V0, 10));
                                size3 = arrayListM12042V0.size();
                                i2 = 0;
                                while (i2 < size3) {
                                    Object obj6 = arrayListM12042V0.get(i2);
                                    i2++;
                                    arrayList2.add((j76) list2.get(((Number) obj6).intValue()));
                                }
                                l86Var2.f19356c0 = arrayList2;
                                list3 = l86Var2.f19358d0;
                                arrayList3 = new ArrayList(yb1.m12566V(arrayListM12042V0, 10));
                                size4 = arrayListM12042V0.size();
                                while (i3 < size4) {
                                    Object obj7 = arrayListM12042V0.get(i3);
                                    i3++;
                                    arrayList3.add(Long.valueOf(((Number) list3.get(((Number) obj7).intValue())).longValue()));
                                }
                                l86Var2.f19358d0 = arrayList3;
                                l86Var2.f19380o0 = xb1.m12040T0(zl5.m13045x(l86Var2.f19354b0));
                            }
                            l86Var2.m6617M(sa6Var);
                        }
                    } else if (numValueOf.intValue() != iIndexOf) {
                        numValueOf2 = Integer.valueOf(((Number) l86Var2.f19380o0.get(numValueOf.intValue())).intValue());
                        arrayListM12042V0 = xb1.m12042V0(l86Var2.f19380o0);
                        int iIntValue6 = ((Number) arrayListM12042V0.remove(iIndexOf)).intValue();
                        if (numValueOf2 != null) {
                            size = arrayListM12042V0.indexOf(Integer.valueOf(numValueOf2.intValue()));
                        } else {
                            size = arrayListM12042V0.size();
                        }
                        arrayListM12042V0.add(size, Integer.valueOf(iIntValue6));
                        if (!arrayListM12042V0.equals(l86Var2.f19380o0)) {
                            z = sa6Var.f32016j;
                            l86Var2.f19382p0 = z;
                            if (z) {
                                l86Var2.f19380o0 = arrayListM12042V0;
                            } else {
                                list = l86Var2.f19354b0;
                                arrayList = new ArrayList(yb1.m12566V(arrayListM12042V0, 10));
                                size2 = arrayListM12042V0.size();
                                i = 0;
                                while (i < size2) {
                                    Object obj8 = arrayListM12042V0.get(i);
                                    i++;
                                    arrayList.add((j39) list.get(((Number) obj8).intValue()));
                                }
                                l86Var2.f19354b0 = arrayList;
                                list2 = l86Var2.f19356c0;
                                arrayList2 = new ArrayList(yb1.m12566V(arrayListM12042V0, 10));
                                size3 = arrayListM12042V0.size();
                                i2 = 0;
                                while (i2 < size3) {
                                    Object obj9 = arrayListM12042V0.get(i2);
                                    i2++;
                                    arrayList2.add((j76) list2.get(((Number) obj9).intValue()));
                                }
                                l86Var2.f19356c0 = arrayList2;
                                list3 = l86Var2.f19358d0;
                                arrayList3 = new ArrayList(yb1.m12566V(arrayListM12042V0, 10));
                                size4 = arrayListM12042V0.size();
                                while (i3 < size4) {
                                    Object obj10 = arrayListM12042V0.get(i3);
                                    i3++;
                                    arrayList3.add(Long.valueOf(((Number) list3.get(((Number) obj10).intValue())).longValue()));
                                }
                                l86Var2.f19358d0 = arrayList3;
                                l86Var2.f19380o0 = xb1.m12040T0(zl5.m13045x(l86Var2.f19354b0));
                            }
                            l86Var2.m6617M(sa6Var);
                        }
                    }
                }
                return dc9Var;
            case 28:
                String str4 = (String) obj;
                nn1 nn1Var = (nn1) obj2;
                sh6 sh6Var = (sh6) obj3;
                sh6Var.getClass();
                return !sh6.m9792h(str4) ? sh6.m9791f("Invalid playlist ID") : sh6.m9789d(sh6Var, new oh6(sh6Var, str4, null, (byte) 2), null, new ph6(sh6Var, null, (byte) 1), nn1Var, 2);
            default:
                return ((sh6) obj3).m9795b((String) obj, (nn1) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d54(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f5535p = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d54(v78 v78Var) {
        super(2, v78Var, v78.class, "createTrackLink", "createTrackLink(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.f5535p = (byte) 17;
    }
}
