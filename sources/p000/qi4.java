package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qi4 implements mh4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yi4 f28855a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f28856b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ iw5 f28857c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ y64 f28858d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ b00 f28859e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC0927yz f28860f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ zo1 f28861g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ ad3 f28862h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ de7 f28863i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ kx0 f28864j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lx0 f28865k;

    public qi4(yi4 yi4Var, boolean z, iw5 iw5Var, y64 y64Var, b00 b00Var, InterfaceC0927yz interfaceC0927yz, zo1 zo1Var, ad3 ad3Var, de7 de7Var, kx0 kx0Var, lx0 lx0Var) {
        this.f28855a = yi4Var;
        this.f28856b = z;
        this.f28857c = iw5Var;
        this.f28858d = y64Var;
        this.f28859e = b00Var;
        this.f28860f = interfaceC0927yz;
        this.f28861g = zo1Var;
        this.f28862h = ad3Var;
        this.f28863i = de7Var;
        this.f28864j = kx0Var;
        this.f28865k = lx0Var;
    }

    /* JADX WARN: Code duplicated, block: B:305:0x0717  */
    /* JADX WARN: Code duplicated, block: B:314:0x073a  */
    @Override // p000.mh4
    /* JADX INFO: renamed from: a */
    public final t15 mo294a(nh4 nh4Var, long j) {
        int iMo849H0;
        int iMo849H1;
        float fMo734a;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        si4 si4Var;
        int i8;
        ArrayList arrayList;
        int i9;
        ni4 ni4Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i10;
        ArrayList arrayList4;
        int iM8076f;
        int i11;
        pi4 pi4Var;
        Integer numValueOf;
        Integer numValueOf2;
        ri4 ri4Var;
        wm8 wm8Var;
        int[] iArr;
        ArrayList arrayList5;
        int i12;
        wm8 wm8Var2 = nh4Var.f23824j;
        yi4 yi4Var = this.f28855a;
        yi4Var.f41931t.getValue();
        boolean z = yi4Var.f41913b || wm8Var2.mo1151o0();
        bv5 bv5Var = bv5.f3295j;
        bv5 bv5Var2 = bv5.f3294i;
        boolean z2 = this.f28856b;
        x11.m11792n(j, z2 ? bv5Var2 : bv5Var);
        iw5 iw5Var = this.f28857c;
        if (z2) {
            iMo849H0 = wm8Var2.mo849H0(iw5Var.mo1368b(wm8Var2.getLayoutDirection()));
            iMo849H1 = wm8Var2.mo849H0(iw5Var.mo1369c(wm8Var2.getLayoutDirection()));
        } else {
            iMo849H0 = wm8Var2.mo849H0(ni0.m7574v(iw5Var, wm8Var2.getLayoutDirection()));
            iMo849H1 = wm8Var2.mo849H0(ni0.m7573u(iw5Var, wm8Var2.getLayoutDirection()));
        }
        int iMo849H2 = wm8Var2.mo849H0(iw5Var.f15307b);
        int iMo849H3 = wm8Var2.mo849H0(iw5Var.f15309d) + iMo849H2;
        int i13 = iMo849H0 + iMo849H1;
        int i14 = z2 ? iMo849H3 : i13;
        int i15 = z2 ? iMo849H2 : z2 ? iMo849H1 : iMo849H0;
        int i16 = i14 - i15;
        long jM8079i = ol1.m8079i(-i13, -iMo849H3, j);
        ni4 ni4Var2 = (ni4) this.f28858d.mo240b();
        pg4 pg4Var = ni4Var2.f23878c;
        int iM7603h = nl1.m7603h(jM8079i);
        int iM7602g = nl1.m7602g(jM8079i);
        pg4Var.f27248a.m4728i(iM7603h);
        pg4Var.f27249b.m4728i(iM7602g);
        InterfaceC0927yz interfaceC0927yz = this.f28860f;
        b00 b00Var = this.f28859e;
        if (z2) {
            if (b00Var == null) {
                throw ml1.m7215c("null verticalArrangement when isVertical == true");
            }
            fMo734a = b00Var.mo734a();
        } else {
            if (interfaceC0927yz == null) {
                throw ml1.m7215c("null horizontalAlignment when isVertical == false");
            }
            fMo734a = interfaceC0927yz.mo734a();
        }
        int iMo849H4 = wm8Var2.mo849H0(fMo734a);
        int iMo5698a = ni4Var2.mo5698a();
        long j3 = (((long) iMo849H0) << 32) | (((long) iMo849H2) & 4294967295L);
        int iM7602g2 = z2 ? nl1.m7602g(j) - iMo849H3 : nl1.m7603h(j) - i13;
        int i17 = i15;
        pi4 pi4Var2 = new pi4(jM8079i, this.f28856b, ni4Var2, nh4Var, iMo5698a, iMo849H4, this.f28864j, this.f28865k, i17, i16, j3, this.f28855a);
        int i18 = iMo5698a;
        ni4 ni4Var3 = pi4Var2.f27330j;
        C0950zl c0950zl = ni4Var3.f23879d;
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            int iM12644h = yi4Var.m12644h();
            fg4 fg4Var = yi4Var.f41916e;
            int iM2640U = dz0.m2640U(iM12644h, ni4Var2, fg4Var.f9357e);
            if (iM12644h != iM2640U) {
                fg4Var.f9354b.m4728i(iM2640U);
                fg4Var.f9358f.m8430a(iM12644h);
            }
            int iM12645i = yi4Var.m12645i();
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            be5 be5VarM7303k = mr9.m7303k(ni4Var2, yi4Var.f41930s, yi4Var.f41927p);
            float fFloatValue = (wm8Var2.mo1151o0() || !z) ? yi4Var.f41919h : ((Number) ((C0255gt) yi4Var.f41935x.f6938k).f11763j.getValue()).floatValue();
            gh4 gh4Var = yi4Var.f41926o;
            boolean zMo1151o0 = wm8Var2.mo1151o0();
            ef5 ef5Var = yi4Var.f41934w;
            boolean z3 = yi4Var.f41920i;
            if (i17 < 0) {
                vy3.m11157a("invalid beforeContentPadding");
            }
            if (i16 < 0) {
                vy3.m11157a("invalid afterContentPadding");
            }
            xn2 xn2Var = xn2.f40641i;
            boolean z4 = this.f28856b;
            zo1 zo1Var = this.f28861g;
            ad3 ad3Var = this.f28862h;
            wn2 wn2Var = wn2.f38991i;
            if (i18 <= 0) {
                int iM7605j = nl1.m7605j(jM8079i);
                int iM7604i = nl1.m7604i(jM8079i);
                gh4Var.m4095d(0, iM7605j, iM7604i, new ArrayList(), c0950zl, pi4Var2, z4, zMo1151o0, 1, z, 0, 0, zo1Var, ad3Var);
                if (!zMo1151o0) {
                    long jM4094b = gh4Var.m4094b();
                    if (!x04.m11749a(jM4094b, 0L)) {
                        iM7605j = ol1.m8077g((int) (jM4094b >> 32), jM8079i);
                        iM7604i = ol1.m8076f((int) (jM4094b & 4294967295L), jM8079i);
                    }
                }
                wm8Var = wm8Var2;
                ri4Var = new ri4(null, 0, false, 0.0f, wm8Var2.mo7507T(ol1.m8077g(iM7605j + i13, j), ol1.m8076f(iM7604i + iMo849H3, j), xn2Var, new q24((byte) 29)), 0.0f, false, zo1Var, nh4Var, pi4Var2.f27332l, 0, wn2Var, -i17, iM7602g2 + i16, 0, z4 ? bv5Var2 : bv5Var, i16, iMo849H4);
            } else {
                pi4 pi4Var3 = pi4Var2;
                if (iM2640U >= i18) {
                    iM2640U = i18 - 1;
                    iM12645i = 0;
                }
                int iRound = Math.round(fFloatValue);
                int i19 = iM12645i - iRound;
                if (iM2640U == 0 && i19 < 0) {
                    iRound += i19;
                    i19 = 0;
                }
                g00 g00Var = new g00();
                int i20 = -i17;
                int i21 = (iMo849H4 < 0 ? iMo849H4 : 0) + i20;
                int iM9829m = i19 + i21;
                int i22 = iM2640U;
                int iMax = 0;
                while (true) {
                    j2 = pi4Var3.f27332l;
                    if (iM9829m >= 0 || i22 <= 0) {
                        break;
                    }
                    float f2 = fFloatValue;
                    int i23 = i22 - 1;
                    si4 si4VarM8433G1 = pi4Var3.m8433G1(i23, j2);
                    g00Var.add(0, si4VarM8433G1);
                    iMax = Math.max(iMax, si4VarM8433G1.f32364u);
                    iM9829m += si4VarM8433G1.m9829m();
                    i22 = i23;
                    fFloatValue = f2;
                }
                float f3 = fFloatValue;
                if (iM9829m < i21) {
                    iRound -= i21 - iM9829m;
                    iM9829m = i21;
                }
                int i24 = iRound;
                int i25 = iM9829m - i21;
                int i26 = iM7602g2 + i16;
                int i27 = i26 >= 0 ? i26 : 0;
                int i28 = iMax;
                int i29 = -i25;
                int iM9829m2 = i25;
                int i30 = i22;
                int i31 = 0;
                boolean z5 = false;
                while (i31 < g00Var.f10289k) {
                    if (i29 >= i27) {
                        g00Var.mo527c(i31);
                        z5 = true;
                    } else {
                        i30++;
                        int iM9829m3 = ((si4) g00Var.get(i31)).m9829m() + i29;
                        i31++;
                        i29 = iM9829m3;
                    }
                }
                int iMax2 = i28;
                boolean z6 = z5;
                int i32 = i30;
                while (i32 < i18 && (i29 < i27 || i29 <= 0 || g00Var.isEmpty())) {
                    int i33 = i27;
                    si4 si4VarM8433G2 = pi4Var3.m8433G1(i32, j2);
                    int iM9829m4 = si4VarM8433G2.m9829m() + i29;
                    if (iM9829m4 <= i21) {
                        i12 = iM9829m4;
                        if (i32 != i18 - 1) {
                            iM9829m2 -= si4VarM8433G2.m9829m();
                            i22 = i32 + 1;
                            z6 = true;
                        }
                        i32++;
                        i27 = i33;
                        i29 = i12;
                    } else {
                        i12 = iM9829m4;
                    }
                    iMax2 = Math.max(iMax2, si4VarM8433G2.f32364u);
                    g00Var.addLast(si4VarM8433G2);
                    i32++;
                    i27 = i33;
                    i29 = i12;
                }
                if (i29 < iM7602g2) {
                    int i34 = iM7602g2 - i29;
                    int i35 = i29 + i34;
                    int iM9829m5 = iM9829m2 - i34;
                    while (iM9829m5 < i17 && i22 > 0) {
                        int i36 = i35;
                        int i37 = i22 - 1;
                        int i38 = i32;
                        si4 si4VarM8433G3 = pi4Var3.m8433G1(i37, j2);
                        i22 = i37;
                        g00Var.add(0, si4VarM8433G3);
                        iMax2 = Math.max(iMax2, si4VarM8433G3.f32364u);
                        iM9829m5 += si4VarM8433G3.m9829m();
                        i35 = i36;
                        i32 = i38;
                    }
                    int i39 = i35;
                    i = i32;
                    i2 = i24;
                    int i40 = i2 + i34;
                    if (iM9829m5 < 0) {
                        int i41 = i40 + iM9829m5;
                        i3 = i39 + iM9829m5;
                        i4 = i22;
                        i6 = i41;
                        i5 = 0;
                    } else {
                        i5 = iM9829m5;
                        i4 = i22;
                        i3 = i39;
                        i6 = i40;
                    }
                } else {
                    i = i32;
                    i2 = i24;
                    i3 = i29;
                    i4 = i22;
                    i5 = iM9829m2;
                    i6 = i2;
                }
                int i42 = iMax2;
                if (Integer.signum(Math.round(f3)) != Integer.signum(i6) || Math.abs(Math.round(f3)) < Math.abs(i6)) {
                    i7 = i6;
                    f = f3;
                } else {
                    i7 = i6;
                    f = i7;
                }
                float f4 = f3 - f;
                float f5 = 0.0f;
                if (zMo1151o0 && i7 > i2 && f4 <= 0.0f) {
                    f5 = (i7 - i2) + f4;
                }
                float f6 = f5;
                if (i5 < 0) {
                    vy3.m11157a("negative currentFirstItemScrollOffset");
                }
                int i43 = -i5;
                si4 si4Var2 = (si4) g00Var.first();
                if (i17 > 0 || iMo849H4 < 0) {
                    int iMo526a = g00Var.mo526a();
                    si4 si4Var3 = si4Var2;
                    int i44 = 0;
                    while (i44 < iMo526a) {
                        int i45 = iMo526a;
                        int iM9829m6 = ((si4) g00Var.get(i44)).m9829m();
                        if (i5 == 0 || iM9829m6 > i5 || i44 == g00Var.mo526a() - 1) {
                            break;
                        }
                        i5 -= iM9829m6;
                        i44++;
                        si4Var3 = (si4) g00Var.get(i44);
                        iMo526a = i45;
                    }
                    si4Var = si4Var3;
                } else {
                    si4Var = si4Var2;
                }
                int i46 = i5;
                int iMax3 = Math.max(0, i4);
                int i47 = i4 - 1;
                if (iMax3 <= i47) {
                    ArrayList arrayList6 = null;
                    while (true) {
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                        }
                        i8 = i18;
                        arrayList = arrayList6;
                        arrayList.add(pi4Var3.m8433G1(i47, j2));
                        if (i47 == iMax3) {
                            break;
                        }
                        i47--;
                        arrayList6 = arrayList;
                        i18 = i8;
                    }
                } else {
                    i8 = i18;
                    arrayList = null;
                }
                int[] iArr2 = be5VarM7303k.f2554a;
                int i48 = be5VarM7303k.f2555b - 1;
                ArrayList arrayList7 = arrayList;
                while (-1 < i48) {
                    int i49 = iArr2[i48];
                    if (i49 < iMax3) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                        }
                        ArrayList arrayList8 = arrayList7;
                        arrayList8.add(pi4Var3.m8433G1(i49, j2));
                        arrayList7 = arrayList8;
                    }
                    i48--;
                    iMax3 = iMax3;
                }
                List list = arrayList7 == null ? wn2Var : arrayList7;
                int iMax4 = i42;
                int i50 = 0;
                for (int size = list.size(); i50 < size; size = size) {
                    iMax4 = Math.max(iMax4, ((si4) list.get(i50)).f32364u);
                    i50++;
                }
                int iMin = Math.min(((si4) xb1.m12067r0(g00Var)).f32344a, i8 - 1);
                int i51 = ((si4) xb1.m12067r0(g00Var)).f32344a + 1;
                if (i51 <= iMin) {
                    ArrayList arrayList9 = null;
                    while (true) {
                        if (arrayList9 == null) {
                            arrayList9 = new ArrayList();
                        }
                        i9 = iMax4;
                        ni4Var = ni4Var3;
                        arrayList2 = arrayList9;
                        arrayList2.add(pi4Var3.m8433G1(i51, j2));
                        if (i51 == iMin) {
                            break;
                        }
                        i51++;
                        arrayList9 = arrayList2;
                        iMax4 = i9;
                        ni4Var3 = ni4Var;
                    }
                } else {
                    i9 = iMax4;
                    ni4Var = ni4Var3;
                    arrayList2 = null;
                }
                if (arrayList2 != null && ((si4) xb1.m12067r0(arrayList2)).f32344a > iMin) {
                    iMin = ((si4) xb1.m12067r0(arrayList2)).f32344a;
                }
                int[] iArr3 = be5VarM7303k.f2554a;
                int i52 = be5VarM7303k.f2555b;
                List arrayList10 = arrayList2;
                int i53 = 0;
                while (i53 < i52) {
                    int i54 = i52;
                    int i55 = iArr3[i53];
                    if (i55 > iMin) {
                        if (arrayList10 == null) {
                            arrayList10 = new ArrayList();
                        }
                        arrayList10.add(pi4Var3.m8433G1(i55, j2));
                    }
                    i53++;
                    i52 = i54;
                }
                if (arrayList10 == null) {
                    arrayList10 = wn2Var;
                }
                int size2 = arrayList10.size();
                int iMax5 = i9;
                for (int i56 = 0; i56 < size2; i56++) {
                    iMax5 = Math.max(iMax5, ((si4) arrayList10.get(i56)).f32364u);
                }
                boolean z7 = z14.m12812k(si4Var, g00Var.first()) && list.isEmpty() && arrayList10.isEmpty();
                int iM8077g = ol1.m8077g(z4 ? iMax5 : i3, jM8079i);
                if (z4) {
                    iMax5 = i3;
                }
                int iM8076f2 = ol1.m8076f(iMax5, jM8079i);
                int i57 = z4 ? iM8076f2 : iM8077g;
                boolean z8 = i3 < Math.min(i57, iM7602g2);
                if (z8 && i43 != 0) {
                    vy3.m11159c("non-zero itemsScrollOffset");
                }
                si4 si4Var4 = si4Var;
                ArrayList arrayList11 = new ArrayList(arrayList10.size() + list.size() + g00Var.mo526a());
                if (z8) {
                    if (!list.isEmpty() || !arrayList10.isEmpty()) {
                        vy3.m11157a("no extra items");
                    }
                    int iMo526a2 = g00Var.mo526a();
                    int[] iArr4 = new int[iMo526a2];
                    for (int i58 = 0; i58 < iMo526a2; i58++) {
                        iArr4[i58] = ((si4) g00Var.get(i58)).f32359p;
                    }
                    int[] iArr5 = new int[iMo526a2];
                    if (z4) {
                        if (b00Var == null) {
                            throw ml1.m7215c("null verticalArrangement when isVertical == true");
                        }
                        b00Var.mo735o(nh4Var, i57, iArr4, iArr5);
                        iArr = iArr5;
                        i10 = iM7602g2;
                        arrayList5 = arrayList11;
                    } else {
                        if (interfaceC0927yz == null) {
                            throw ml1.m7215c("null horizontalArrangement when isVertical == false");
                        }
                        iArr = iArr5;
                        i10 = iM7602g2;
                        arrayList5 = arrayList11;
                        interfaceC0927yz.mo6875i(nh4Var, i57, iArr4, ce4.f4130i, iArr);
                    }
                    s04 s04VarM9060L = r00.m9060L(iArr);
                    int i59 = s04VarM9060L.f28186j;
                    int i60 = s04VarM9060L.f28187k;
                    if ((i60 > 0 && i59 >= 0) || (i60 < 0 && i59 <= 0)) {
                        int i61 = 0;
                        while (true) {
                            int i62 = iArr[i61];
                            si4 si4Var5 = (si4) g00Var.get(i61);
                            si4Var5.m9831o(i62, iM8077g, iM8076f2);
                            arrayList5.add(si4Var5);
                            if (i61 == i59) {
                                break;
                            }
                            i61 += i60;
                        }
                    }
                    arrayList3 = arrayList5;
                } else {
                    pi4Var3 = pi4Var3;
                    arrayList3 = arrayList11;
                    i10 = iM7602g2;
                    int size3 = list.size();
                    int iM9829m7 = i43;
                    int i63 = 0;
                    while (i63 < size3) {
                        List list2 = list;
                        si4 si4Var6 = (si4) list.get(i63);
                        iM9829m7 -= si4Var6.m9829m();
                        si4Var6.m9831o(iM9829m7, iM8077g, iM8076f2);
                        arrayList3.add(si4Var6);
                        i63++;
                        list = list2;
                    }
                    int iMo526a3 = g00Var.mo526a();
                    int iM9829m8 = i43;
                    for (int i64 = 0; i64 < iMo526a3; i64++) {
                        si4 si4Var7 = (si4) g00Var.get(i64);
                        si4Var7.m9831o(iM9829m8, iM8077g, iM8076f2);
                        arrayList3.add(si4Var7);
                        iM9829m8 += si4Var7.m9829m();
                    }
                    int size4 = arrayList10.size();
                    for (int i65 = 0; i65 < size4; i65++) {
                        si4 si4Var8 = (si4) arrayList10.get(i65);
                        si4Var8.m9831o(iM9829m8, iM8077g, iM8076f2);
                        arrayList3.add(si4Var8);
                        iM9829m8 += si4Var8.m9829m();
                    }
                }
                if (z3) {
                    arrayList4 = arrayList3;
                    iM8076f = iM8076f2;
                    i11 = i3;
                    pi4Var = pi4Var3;
                } else {
                    ArrayList arrayList12 = arrayList3;
                    int i66 = i3;
                    pi4 pi4Var4 = pi4Var3;
                    gh4Var.m4095d((int) f, iM8077g, iM8076f2, arrayList12, c0950zl, pi4Var4, z4, zMo1151o0, 1, z, i46, i66, zo1Var, ad3Var);
                    iM8076f = iM8076f2;
                    arrayList4 = arrayList12;
                    pi4Var = pi4Var4;
                    i11 = i66;
                }
                if (!zMo1151o0) {
                    long jM4094b2 = gh4Var.m4094b();
                    if (!x04.m11749a(jM4094b2, 0L)) {
                        int i67 = z4 ? iM8076f : iM8077g;
                        iM8077g = ol1.m8077g(Math.max(iM8077g, (int) (jM4094b2 >> 32)), jM8079i);
                        iM8076f = ol1.m8076f(Math.max(iM8076f, (int) (jM4094b2 & 4294967295L)), jM8079i);
                        int i68 = z4 ? iM8076f : iM8077g;
                        if (i68 != i67) {
                            int size5 = arrayList4.size();
                            for (int i69 = 0; i69 < size5; i69++) {
                                si4 si4Var9 = (si4) arrayList4.get(i69);
                                si4Var9.f32366w = i68;
                                si4Var9.f32368y = si4Var9.f32351h + i68;
                            }
                        }
                    }
                }
                int i70 = iM8076f;
                int i71 = iM8077g;
                si4 si4Var10 = (si4) g00Var.m3878h();
                int i72 = si4Var10 != null ? si4Var10.f32344a : 0;
                si4 si4Var11 = (si4) g00Var.m3880j();
                int i73 = si4Var11 != null ? si4Var11.f32344a : 0;
                ni4Var.f23877b.getClass();
                ArrayList arrayList13 = arrayList4;
                List listM6459f = l14.m6459f(this.f28863i, i72, i73, arrayList13, m04.f20637a, i17, i71, i70, z4, new mi3((Object) pi4Var, (byte) 22));
                if (z7) {
                    si4 si4Var12 = (si4) xb1.m12060k0(arrayList13);
                    if (si4Var12 != null) {
                        numValueOf = Integer.valueOf(si4Var12.f32344a);
                    } else {
                        numValueOf = null;
                    }
                } else {
                    si4 si4Var13 = (si4) g00Var.m3878h();
                    if (si4Var13 != null) {
                        numValueOf = Integer.valueOf(si4Var13.f32344a);
                    } else {
                        numValueOf = null;
                    }
                }
                if (z7) {
                    si4 si4Var14 = (si4) xb1.m12068s0(arrayList13);
                    if (si4Var14 != null) {
                        numValueOf2 = Integer.valueOf(si4Var14.f32344a);
                    } else {
                        numValueOf2 = null;
                    }
                } else {
                    si4 si4Var15 = (si4) g00Var.m3880j();
                    if (si4Var15 != null) {
                        numValueOf2 = Integer.valueOf(si4Var15.f32344a);
                    } else {
                        numValueOf2 = null;
                    }
                }
                boolean z9 = i < i8 || i11 > i10;
                t15 t15VarMo7507T = wm8Var2.mo7507T(ol1.m8077g(i71 + i13, j), ol1.m8076f(i70 + iMo849H3, j), xn2Var, new bg4(ef5Var, arrayList13, listM6459f, zMo1151o0, (byte) 1));
                List listM6280Q = kg3.m6280Q(numValueOf != null ? numValueOf.intValue() : 0, numValueOf2 != null ? numValueOf2.intValue() : 0, arrayList13, listM6459f);
                bv5 bv5Var3 = z4 ? bv5Var2 : bv5Var;
                int size6 = listM6459f.size();
                int i74 = 0;
                for (int i75 = 0; i75 < size6; i75++) {
                    i74 += ((si4) listM6459f.get(i75)).f32359p;
                }
                wm8Var = wm8Var2;
                ri4Var = new ri4(si4Var4, i46, z9, f, t15VarMo7507T, f6, z6, zo1Var, nh4Var, pi4Var.f27332l, i74, listM6280Q, i20, i26, i8, bv5Var3, i16, iMo849H4);
            }
            yi4Var.m12643g(ri4Var, wm8Var.mo1151o0(), false);
            c12 c12Var = yi4Var.f41912a;
            return ri4Var;
        } catch (Throwable th) {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            throw th;
        }
    }
}
