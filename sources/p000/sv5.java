package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sv5 implements s15 {

    /* JADX INFO: renamed from: a */
    public final y73 f32932a;

    /* JADX INFO: renamed from: b */
    public final boolean f32933b;

    /* JADX INFO: renamed from: c */
    public final cu8 f32934c;

    /* JADX INFO: renamed from: d */
    public final zt8 f32935d;

    /* JADX INFO: renamed from: e */
    public final zt8 f32936e;

    /* JADX INFO: renamed from: f */
    public final zt8 f32937f;

    /* JADX INFO: renamed from: g */
    public final iw5 f32938g;

    /* JADX INFO: renamed from: h */
    public final float f32939h;

    public sv5(y73 y73Var, boolean z, cu8 cu8Var, zt8 zt8Var, zt8 zt8Var2, zt8 zt8Var3, iw5 iw5Var, float f) {
        this.f32932a = y73Var;
        this.f32933b = z;
        this.f32934c = cu8Var;
        this.f32935d = zt8Var;
        this.f32936e = zt8Var2;
        this.f32937f = zt8Var3;
        this.f32938g = iw5Var;
        this.f32939h = f;
    }

    /* JADX INFO: renamed from: j */
    public static final int m9934j(int i, sv5 sv5Var, int i2, int i3, l36 l36Var, l36 l36Var2) {
        if (sv5Var.f32933b) {
            i3 = Math.round(((i2 - l36Var2.f19044j) / 2.0f) * 1.0f);
        }
        return Math.max(i + i3, (l36Var != null ? l36Var.f19044j : 0) / 2);
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: a */
    public final int mo1675a(t14 t14Var, List list, int i) {
        return m9938h(t14Var, list, i, new yi5((byte) 3));
    }

    /* JADX INFO: renamed from: b */
    public final int m9935b(e42 e42Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        int[] iArr = {i7, i3, i4, i15.m4844n(f, i6, 0)};
        for (int i9 = 0; i9 < 4; i9++) {
            i5 = Math.max(i5, iArr[i9]);
        }
        iw5 iw5Var = this.f32938g;
        float fMo859r0 = e42Var.mo859r0(iw5Var.f15307b);
        return ol1.m8076f(Math.max(i, Math.max(i2, j15.m5435C(i15.m4843m(fMo859r0, Math.max(fMo859r0, i6 / 2.0f), f) + i5 + e42Var.mo859r0(iw5Var.f15309d)))) + i8, j);
    }

    /* JADX INFO: renamed from: c */
    public final int m9936c(e42 e42Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, float f) {
        int i8 = i3 + i4;
        int iMax = Math.max(i5 + i8, Math.max(i7 + i8, i15.m4844n(f, i6, 0))) + i + i2;
        iw5 iw5Var = this.f32938g;
        ce4 ce4Var = ce4.f4130i;
        return ol1.m8077g(Math.max(iMax, j15.m5435C((i6 + e42Var.mo859r0(iw5Var.mo1369c(ce4Var) + iw5Var.mo1368b(ce4Var))) * f)), j);
    }

    /* JADX INFO: renamed from: d */
    public final int m9937d(t14 t14Var, List list, int i, m83 m83Var) {
        Object obj;
        int iM46B;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int iIntValue4;
        Object obj6;
        Object obj7;
        sv5 sv5Var = this;
        float fMo10983b = sv5Var.f32935d.mo10983b();
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (z14.m12812k(a25.m61o((o15) obj), "Leading")) {
                break;
            }
            i2++;
        }
        o15 o15Var = (o15) obj;
        if (o15Var != null) {
            iM46B = a25.m46B(i, o15Var.mo29q(Integer.MAX_VALUE));
            iIntValue = ((Number) m83Var.mo5o(o15Var, Integer.valueOf(i))).intValue();
        } else {
            iM46B = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i3);
            if (z14.m12812k(a25.m61o((o15) obj2), "Trailing")) {
                break;
            }
            i3++;
        }
        o15 o15Var2 = (o15) obj2;
        if (o15Var2 != null) {
            iM46B = a25.m46B(iM46B, o15Var2.mo29q(Integer.MAX_VALUE));
            iIntValue2 = ((Number) m83Var.mo5o(o15Var2, Integer.valueOf(i))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i4);
            if (z14.m12812k(a25.m61o((o15) obj3), "Label")) {
                break;
            }
            i4++;
        }
        Object obj8 = (o15) obj3;
        int iIntValue5 = obj8 != null ? ((Number) m83Var.mo5o(obj8, Integer.valueOf(i15.m4844n(fMo10983b, iM46B, i)))).intValue() : 0;
        int size4 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i5);
            if (z14.m12812k(a25.m61o((o15) obj4), "Prefix")) {
                break;
            }
            i5++;
        }
        o15 o15Var3 = (o15) obj4;
        if (o15Var3 != null) {
            iIntValue3 = ((Number) m83Var.mo5o(o15Var3, Integer.valueOf(iM46B))).intValue();
            iM46B = a25.m46B(iM46B, o15Var3.mo29q(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i6);
            if (z14.m12812k(a25.m61o((o15) obj5), "Suffix")) {
                break;
            }
            i6++;
        }
        o15 o15Var4 = (o15) obj5;
        if (o15Var4 != null) {
            iIntValue4 = ((Number) m83Var.mo5o(o15Var4, Integer.valueOf(iM46B))).intValue();
            iM46B = a25.m46B(iM46B, o15Var4.mo29q(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj9 = list.get(i7);
            if (z14.m12812k(a25.m61o((o15) obj9), "TextField")) {
                int iIntValue6 = ((Number) m83Var.mo5o(obj9, Integer.valueOf(iM46B))).intValue();
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i8);
                    if (z14.m12812k(a25.m61o((o15) obj6), "Hint")) {
                        break;
                    }
                    i8++;
                }
                Object obj10 = (o15) obj6;
                int iIntValue7 = obj10 != null ? ((Number) m83Var.mo5o(obj10, Integer.valueOf(iM46B))).intValue() : 0;
                int size8 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i9);
                    if (z14.m12812k(a25.m61o((o15) obj7), "Supporting")) {
                        break;
                    }
                    i9++;
                }
                Object obj11 = (o15) obj7;
                return sv5Var.m9935b(t14Var, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue6, iIntValue5, iIntValue7, obj11 != null ? ((Number) m83Var.mo5o(obj11, Integer.valueOf(i))).intValue() : 0, ol1.m8072b(0, 0, 0, 0, 15), fMo10983b);
            }
            i7++;
            iIntValue4 = iIntValue4;
            sv5Var = this;
            iIntValue3 = iIntValue3;
        }
        rp4.m9373b("Collection contains no element matching the predicate.");
        fr2.m3617p();
        return 0;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v4 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final p000.t15 mo590e(p000.u15 r45, java.util.List r46, long r47) {
        /*
            Method dump skipped, instruction units count: 1100
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sv5.mo590e(u15, java.util.List, long):t15");
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: f */
    public final int mo1676f(t14 t14Var, List list, int i) {
        return m9938h(t14Var, list, i, new yi5((byte) 5));
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: g */
    public final int mo1677g(t14 t14Var, List list, int i) {
        return m9937d(t14Var, list, i, new yi5((byte) 4));
    }

    /* JADX INFO: renamed from: h */
    public final int m9938h(t14 t14Var, List list, int i, m83 m83Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (z14.m12812k(a25.m61o((o15) obj7), "TextField")) {
                int iIntValue = ((Number) m83Var.mo5o(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (z14.m12812k(a25.m61o((o15) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                o15 o15Var = (o15) obj2;
                int iIntValue2 = o15Var != null ? ((Number) m83Var.mo5o(o15Var, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (z14.m12812k(a25.m61o((o15) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                o15 o15Var2 = (o15) obj3;
                int iIntValue3 = o15Var2 != null ? ((Number) m83Var.mo5o(o15Var2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (z14.m12812k(a25.m61o((o15) obj4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                o15 o15Var3 = (o15) obj4;
                int iIntValue4 = o15Var3 != null ? ((Number) m83Var.mo5o(o15Var3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (z14.m12812k(a25.m61o((o15) obj5), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                o15 o15Var4 = (o15) obj5;
                int iIntValue5 = o15Var4 != null ? ((Number) m83Var.mo5o(o15Var4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (z14.m12812k(a25.m61o((o15) obj6), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                o15 o15Var5 = (o15) obj6;
                int iIntValue6 = o15Var5 != null ? ((Number) m83Var.mo5o(o15Var5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    Object obj8 = list.get(i8);
                    if (z14.m12812k(a25.m61o((o15) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                o15 o15Var6 = (o15) obj;
                return m9936c(t14Var, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, o15Var6 != null ? ((Number) m83Var.mo5o(o15Var6, Integer.valueOf(i))).intValue() : 0, ol1.m8072b(0, 0, 0, 0, 15), this.f32935d.mo10983b());
            }
        }
        rp4.m9373b("Collection contains no element matching the predicate.");
        fr2.m3617p();
        return 0;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: i */
    public final int mo1678i(t14 t14Var, List list, int i) {
        return m9937d(t14Var, list, i, new yi5((byte) 2));
    }
}
