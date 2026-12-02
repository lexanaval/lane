package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cd5 implements s15 {

    /* JADX INFO: renamed from: a */
    public final vy2 f4107a;

    public cd5(vy2 vy2Var) {
        this.f4107a = vy2Var;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: a */
    public final int mo1675a(t14 t14Var, List list, int i) {
        ArrayList arrayListM10908s = v15.m10908s(t14Var);
        vy2 vy2Var = this.f4107a;
        ty2 ty2Var = vy2Var.f37815f;
        List list2 = (List) xb1.m12061l0(1, arrayListM10908s);
        o15 o15Var = list2 != null ? (o15) xb1.m12060k0(list2) : null;
        List list3 = (List) xb1.m12061l0(2, arrayListM10908s);
        ty2Var.m10580a(o15Var, list3 != null ? (o15) xb1.m12060k0(list3) : null, ol1.m8072b(0, 0, 0, i, 7));
        List list4 = (List) xb1.m12060k0(arrayListM10908s);
        if (list4 == null) {
            list4 = wn2.f38991i;
        }
        int iMo849H0 = t14Var.mo849H0(vy2Var.f37812c);
        int size = list4.size();
        int i2 = 0;
        int iMax = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < size) {
            int iMo29q = ((o15) list4.get(i2)).mo29q(i) + iMo849H0;
            int i5 = i2 + 1;
            if (i5 - i3 == Integer.MAX_VALUE || i5 == list4.size()) {
                iMax = Math.max(iMax, (i4 + iMo29q) - iMo849H0);
                i3 = i2;
                i4 = 0;
            } else {
                i4 += iMo29q;
            }
            i2 = i5;
        }
        return iMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        o15 o15Var;
        l36 l36Var;
        j04 j04Var;
        char c;
        Integer num;
        Integer numValueOf;
        oy2 oy2Var;
        int i;
        int i2;
        o15 o15Var2;
        l36 l36Var2;
        j04 j04Var2;
        Integer num2;
        Integer numValueOf2;
        j04 j04Var3;
        oy2 oy2Var2;
        int i3;
        Integer numValueOf3;
        long jM5391a;
        l36 l36Var3;
        long jM5391a2;
        l36 l36VarMo30s;
        ArrayList arrayListM10908s = v15.m10908s(u15Var);
        final vy2 vy2Var = this.f4107a;
        final ty2 ty2Var = vy2Var.f37815f;
        boolean zIsEmpty = arrayListM10908s.isEmpty();
        byte b = 10;
        xn2 xn2Var = xn2.f40641i;
        final byte b2 = 0;
        if (!zIsEmpty) {
            if (nl1.m7602g(j) != 0) {
                List list2 = (List) xb1.m12058i0(arrayListM10908s);
                if (list2.isEmpty()) {
                    return u15Var.mo7507T(0, 0, xn2Var, new iq2((byte) 11));
                }
                final byte b3 = 1;
                List list3 = (List) xb1.m12061l0(1, arrayListM10908s);
                o15 o15Var3 = list3 != null ? (o15) xb1.m12060k0(list3) : null;
                List list4 = (List) xb1.m12061l0(2, arrayListM10908s);
                o15 o15Var4 = list4 != null ? (o15) xb1.m12060k0(list4) : null;
                list2.size();
                ty2Var.getClass();
                hf4 hf4Var = hf4.f12702i;
                long jM9408z = rq4.m9408z(rq4.m9392j(10, rq4.m9391i(j, hf4Var)));
                if (o15Var3 != null) {
                    hz0.m4784r0(o15Var3, vy2Var, jM9408z, new y73() { // from class: sy2
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj) {
                            int iMo3180X;
                            int iMo3180X2;
                            byte b4 = b2;
                            dc9 dc9Var = dc9.f5870a;
                            int iMo3181Z = 0;
                            vy2 vy2Var2 = vy2Var;
                            ty2 ty2Var2 = ty2Var;
                            l36 l36Var4 = (l36) obj;
                            switch (b4) {
                                case 0:
                                    if (l36Var4 != null) {
                                        vy2Var2.getClass();
                                        iMo3181Z = l36Var4.mo3181Z();
                                        iMo3180X = l36Var4.mo3180X();
                                    } else {
                                        iMo3180X = 0;
                                    }
                                    new j04(j04.m5391a(iMo3181Z, iMo3180X));
                                    ty2Var2.getClass();
                                    break;
                                default:
                                    if (l36Var4 != null) {
                                        vy2Var2.getClass();
                                        iMo3181Z = l36Var4.mo3181Z();
                                        iMo3180X2 = l36Var4.mo3180X();
                                    } else {
                                        iMo3180X2 = 0;
                                    }
                                    new j04(j04.m5391a(iMo3181Z, iMo3180X2));
                                    ty2Var2.getClass();
                                    break;
                            }
                            return dc9Var;
                        }
                    });
                }
                if (o15Var4 != null) {
                    hz0.m4784r0(o15Var4, vy2Var, jM9408z, new y73() { // from class: sy2
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj) {
                            int iMo3180X;
                            int iMo3180X2;
                            byte b4 = b3;
                            dc9 dc9Var = dc9.f5870a;
                            int iMo3181Z = 0;
                            vy2 vy2Var2 = vy2Var;
                            ty2 ty2Var2 = ty2Var;
                            l36 l36Var4 = (l36) obj;
                            switch (b4) {
                                case 0:
                                    if (l36Var4 != null) {
                                        vy2Var2.getClass();
                                        iMo3181Z = l36Var4.mo3181Z();
                                        iMo3180X = l36Var4.mo3180X();
                                    } else {
                                        iMo3180X = 0;
                                    }
                                    new j04(j04.m5391a(iMo3181Z, iMo3180X));
                                    ty2Var2.getClass();
                                    break;
                                default:
                                    if (l36Var4 != null) {
                                        vy2Var2.getClass();
                                        iMo3181Z = l36Var4.mo3181Z();
                                        iMo3180X2 = l36Var4.mo3180X();
                                    } else {
                                        iMo3180X2 = 0;
                                    }
                                    new j04(j04.m5391a(iMo3181Z, iMo3180X2));
                                    ty2Var2.getClass();
                                    break;
                            }
                            return dc9Var;
                        }
                    });
                }
                Iterator it = list2.iterator();
                float f = vy2Var.f37812c;
                float f2 = vy2Var.f37814e;
                long jM9391i = rq4.m9391i(j, hf4Var);
                ty2 ty2Var2 = vy2Var.f37815f;
                kf5 kf5Var = new kf5(0, new t15[16]);
                int iM7603h = nl1.m7603h(jM9391i);
                int iM7605j = nl1.m7605j(jM9391i);
                int iM7602g = nl1.m7602g(jM9391i);
                ce5 ce5Var = o04.f24623a;
                ce5 ce5Var2 = new ce5();
                ArrayList arrayList = new ArrayList();
                int iCeil = (int) Math.ceil(u15Var.mo859r0(f));
                int iCeil2 = (int) Math.ceil(u15Var.mo859r0(f2));
                long jM8071a = ol1.m8071a(0, iM7603h, 0, iM7602g);
                long jM9408z2 = rq4.m9408z(rq4.m9392j(14, jM8071a));
                if (it.hasNext()) {
                    try {
                        o15Var = (o15) it.next();
                    } catch (IndexOutOfBoundsException unused) {
                        o15Var = null;
                    }
                } else {
                    o15Var = null;
                }
                if (o15Var != null) {
                    if (xo4.m12283r(xo4.m12281p(o15Var)) == 0.0f) {
                        xo4.m12281p(o15Var);
                        l36VarMo30s = o15Var.mo30s(jM9408z2);
                        jM5391a2 = j04.m5391a(l36VarMo30s.mo3181Z(), l36VarMo30s.mo3180X());
                    } else {
                        int iMo28l = o15Var.mo28l(Integer.MAX_VALUE);
                        jM5391a2 = j04.m5391a(iMo28l, o15Var.mo26S(iMo28l));
                        l36VarMo30s = null;
                    }
                    j04Var = new j04(jM5391a2);
                    l36Var = l36VarMo30s;
                } else {
                    jM8071a = jM8071a;
                    l36Var = null;
                    j04Var = null;
                }
                if (j04Var != null) {
                    c = ' ';
                    long j2 = j04Var.f15460a;
                    Integer numValueOf4 = Integer.valueOf((int) (j2 >> 32));
                    numValueOf = Integer.valueOf((int) (j2 & 4294967295L));
                    num = numValueOf4;
                } else {
                    c = ' ';
                    num = null;
                    numValueOf = null;
                }
                int[] iArr = new int[16];
                int[] iArr2 = new int[16];
                j04 j04Var4 = j04Var;
                de5 de5Var = new de5();
                py2 py2Var = new py2(ty2Var2, jM9391i, iCeil, iCeil2);
                oy2 oy2VarM8578b = py2Var.m8578b(it.hasNext(), 0, j04.m5391a(iM7603h, iM7602g), j04Var4, 0, 0, 0, false, false);
                Integer num3 = numValueOf;
                if (oy2VarM8578b.f26484b) {
                    oy2Var = oy2VarM8578b;
                    py2Var.m8577a(oy2Var, j04Var4 != null, -1, 0, iM7603h, 0);
                } else {
                    oy2Var = oy2VarM8578b;
                }
                o15 o15Var5 = o15Var;
                int i4 = iM7605j;
                int i5 = iM7602g;
                de5 de5Var2 = de5Var;
                int[] iArrCopyOf = iArr;
                oy2 oy2Var3 = oy2Var;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int[] iArrCopyOf2 = iArr2;
                int i14 = iM7603h;
                l36 l36Var4 = l36Var;
                while (!oy2Var3.f26484b && o15Var5 != null) {
                    num.getClass();
                    int iIntValue = num.intValue();
                    num3.getClass();
                    int iIntValue2 = num3.intValue();
                    int i15 = i9;
                    int i16 = i10 + iIntValue;
                    int iMax = Math.max(i6, iIntValue2);
                    int i17 = i14 - iIntValue;
                    int i18 = i7 + 1;
                    ty2Var2.getClass();
                    arrayList.add(o15Var5);
                    ce5Var2.m1685i(i7, l36Var4);
                    o15Var5.mo31y();
                    int i19 = i18 - i11;
                    if (it.hasNext()) {
                        try {
                            o15Var2 = (o15) it.next();
                        } catch (IndexOutOfBoundsException unused2) {
                            o15Var2 = null;
                        }
                    } else {
                        o15Var2 = null;
                    }
                    if (o15Var2 != null) {
                        if (xo4.m12283r(xo4.m12281p(o15Var2)) == 0.0f) {
                            xo4.m12281p(o15Var2);
                            l36 l36VarMo30s2 = o15Var2.mo30s(jM9408z2);
                            jM5391a = j04.m5391a(l36VarMo30s2.mo3181Z(), l36VarMo30s2.mo3180X());
                            l36Var3 = l36VarMo30s2;
                        } else {
                            int iMo28l2 = o15Var2.mo28l(Integer.MAX_VALUE);
                            jM5391a = j04.m5391a(iMo28l2, o15Var2.mo26S(iMo28l2));
                            l36Var3 = null;
                        }
                        j04Var2 = new j04(jM5391a);
                        l36Var2 = l36Var3;
                    } else {
                        l36Var2 = null;
                        j04Var2 = null;
                    }
                    l36 l36Var5 = l36Var2;
                    if (j04Var2 != null) {
                        long j3 = j04Var2.f15460a;
                        Integer numValueOf5 = Integer.valueOf(((int) (j3 >> c)) + iCeil);
                        numValueOf2 = Integer.valueOf((int) (j3 & 4294967295L));
                        num2 = numValueOf5;
                    } else {
                        num2 = null;
                        numValueOf2 = null;
                    }
                    boolean zHasNext = it.hasNext();
                    long jM5391a3 = j04.m5391a(i17, i5);
                    if (j04Var2 == null) {
                        j04Var3 = null;
                    } else {
                        num2.getClass();
                        int iIntValue3 = num2.intValue();
                        numValueOf2.getClass();
                        j04Var3 = new j04(j04.m5391a(iIntValue3, numValueOf2.intValue()));
                    }
                    oy2 oy2VarM8578b2 = py2Var.m8578b(zHasNext, i19, jM5391a3, j04Var3, i12, i13, iMax, false, false);
                    if (oy2VarM8578b2.f26483a) {
                        int iMin = Math.min(Math.max(i4, i16), iM7603h);
                        int i20 = i13 + iMax;
                        oy2Var2 = oy2VarM8578b2;
                        int i21 = i12;
                        py2Var.m8577a(oy2Var2, j04Var2 != null, i21, i20, i17, i19);
                        int i22 = i15 + 1;
                        if (iArrCopyOf2.length < i22) {
                            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, Math.max(i22, (iArrCopyOf2.length * 3) / 2));
                        }
                        iArrCopyOf2[i15] = iMax;
                        i9 = i15 + 1;
                        i5 = (i5 - i20) - iCeil2;
                        int i23 = i8 + 1;
                        if (iArrCopyOf.length < i23) {
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i23, (iArrCopyOf.length * 3) / 2));
                        }
                        iArrCopyOf[i8] = i18;
                        i8++;
                        numValueOf3 = num2 != 0 ? Integer.valueOf(num2.intValue() - iCeil) : null;
                        i12 = i21 + 1;
                        i13 = i20 + iCeil2;
                        i4 = iMin;
                        i17 = iM7603h;
                        i11 = i18;
                        i3 = 0;
                        i6 = 0;
                    } else {
                        oy2Var2 = oy2VarM8578b2;
                        i3 = i16;
                        i9 = i15;
                        numValueOf3 = num2;
                        i6 = iMax;
                    }
                    int i24 = i3;
                    o15Var5 = o15Var2;
                    num = numValueOf3;
                    oy2Var3 = oy2Var2;
                    i10 = i24;
                    l36Var4 = l36Var5;
                    i7 = i18;
                    i14 = i17;
                    num3 = numValueOf2;
                }
                int i25 = i9;
                int size = arrayList.size();
                int[] iArr3 = iArrCopyOf;
                l36[] l36VarArr = new l36[size];
                for (int i26 = 0; i26 < size; i26++) {
                    l36VarArr[i26] = ce5Var2.m7396b(i26);
                }
                int[] iArr4 = new int[i8];
                int[] iArr5 = new int[i8];
                int iMax2 = i4;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                while (i28 < i8) {
                    int[] iArr6 = iArrCopyOf2;
                    int i30 = iArr3[i28];
                    if (i28 < 0 || i28 >= (i2 = i25)) {
                        fr2.m3616o("Index must be between 0 and size");
                        return null;
                    }
                    int iM7602g2 = iArr6[i28];
                    de5 de5Var3 = de5Var2;
                    if (!de5Var3.m2347c(i28)) {
                        if (nl1.m7602g(jM8071a) == Integer.MAX_VALUE) {
                            iM7602g2 = Integer.MAX_VALUE;
                        } else {
                            iM7602g2 = nl1.m7602g(jM8071a) - i29;
                        }
                    }
                    de5Var2 = de5Var3;
                    int[] iArr7 = iArr3;
                    int i31 = i8;
                    int[] iArr8 = iArr4;
                    t15 t15VarM2002I = cp4.m2002I(vy2Var, iMax2, nl1.m7604i(jM8071a), nl1.m7603h(jM8071a), iM7602g2, iCeil, u15Var, arrayList, l36VarArr, i27, i30, iArr8, i28);
                    int iMo277b = t15VarM2002I.mo277b();
                    int iMo276a = t15VarM2002I.mo276a();
                    iArr5[i28] = iMo276a;
                    iMax2 = Math.max(iMax2, iMo277b);
                    kf5Var.m6248b(t15VarM2002I);
                    i28++;
                    i27 = i30;
                    iArr4 = iArr8;
                    i25 = i2;
                    i8 = i31;
                    iArr3 = iArr7;
                    iArrCopyOf2 = iArr6;
                    i29 += iMo276a;
                }
                int[] iArr9 = iArr4;
                int i32 = i29;
                if (kf5Var.f17778k == 0) {
                    iMax2 = 0;
                    i = 0;
                } else {
                    i = i32;
                }
                b00 b00Var = vy2Var.f37811b;
                int iMo849H0 = ((kf5Var.f17778k - 1) * u15Var.mo849H0(b00Var.mo734a())) + i;
                int iM7604i = nl1.m7604i(jM9391i);
                int iM7602g3 = nl1.m7602g(jM9391i);
                if (iMo849H0 < iM7604i) {
                    iMo849H0 = iM7604i;
                }
                if (iMo849H0 <= iM7602g3) {
                    iM7602g3 = iMo849H0;
                }
                b00Var.mo735o(u15Var, iM7602g3, iArr5, iArr9);
                int iM7605j2 = nl1.m7605j(jM9391i);
                int iM7603h2 = nl1.m7603h(jM9391i);
                if (iMax2 < iM7605j2) {
                    iMax2 = iM7605j2;
                }
                if (iMax2 <= iM7603h2) {
                    iM7603h2 = iMax2;
                }
                return u15Var.mo7507T(iM7603h2, iM7602g3, xn2Var, new s11(kf5Var, (byte) 19));
            }
            ty2Var.getClass();
        }
        return u15Var.mo7507T(0, 0, xn2Var, new iq2(b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cd5) && z14.m12812k(this.f4107a, ((cd5) obj).f4107a);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x021e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x020e A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.s15
    /* JADX INFO: renamed from: f */
    public final int mo1676f(t14 t14Var, List list, int i) {
        int i2;
        int i3;
        int[] iArr;
        long jM5391a;
        int i4;
        int i5;
        ArrayList arrayListM10908s = v15.m10908s(t14Var);
        vy2 vy2Var = this.f4107a;
        ty2 ty2Var = vy2Var.f37815f;
        int i6 = 1;
        List list2 = (List) xb1.m12061l0(1, arrayListM10908s);
        o15 o15Var = list2 != null ? (o15) xb1.m12060k0(list2) : null;
        List list3 = (List) xb1.m12061l0(2, arrayListM10908s);
        ty2Var.m10580a(o15Var, list3 != null ? (o15) xb1.m12060k0(list3) : null, ol1.m8072b(0, 0, 0, i, 7));
        List list4 = (List) xb1.m12060k0(arrayListM10908s);
        if (list4 == null) {
            list4 = wn2.f38991i;
        }
        int iMo849H0 = t14Var.mo849H0(vy2Var.f37812c);
        int iMo849H1 = t14Var.mo849H0(vy2Var.f37814e);
        ty2 ty2Var2 = vy2Var.f37815f;
        long jM5391a2 = j04.m5391a(0, 0);
        if (list4.isEmpty()) {
            return 0;
        }
        int size = list4.size();
        int[] iArr2 = new int[size];
        int size2 = list4.size();
        int[] iArr3 = new int[size2];
        int size3 = list4.size();
        for (int i7 = 0; i7 < size3; i7++) {
            o15 o15Var2 = (o15) list4.get(i7);
            int iMo28l = o15Var2.mo28l(i);
            iArr2[i7] = iMo28l;
            iArr3[i7] = o15Var2.mo26S(iMo28l);
        }
        int i8 = Integer.MAX_VALUE;
        if (Integer.MAX_VALUE < list4.size()) {
            ty2Var2.getClass();
        }
        if (Integer.MAX_VALUE >= list4.size()) {
            ty2Var2.getClass();
        }
        int iMin = Math.min(Integer.MAX_VALUE, list4.size());
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += iArr2[i10];
        }
        int size4 = ((list4.size() - 1) * iMo849H0) + i9;
        if (size2 == 0) {
            bf2.m1136e();
            return 0;
        }
        int i11 = iArr3[0];
        int i12 = size2 - 1;
        int i13 = 0;
        if (1 <= i12) {
            int i14 = 1;
            while (true) {
                int i15 = iArr3[i14];
                if (i11 < i15) {
                    i11 = i15;
                }
                if (i14 == i12) {
                    break;
                }
                i14++;
            }
        }
        if (size == 0) {
            bf2.m1136e();
            return 0;
        }
        int i16 = iArr2[0];
        int i17 = size - 1;
        if (1 <= i17) {
            int i18 = 1;
            while (true) {
                int i19 = iArr2[i18];
                if (i16 < i19) {
                    i16 = i19;
                }
                if (i18 == i17) {
                    break;
                }
                i18++;
            }
        }
        int i20 = size4;
        while (i16 <= i20 && i11 != i) {
            int i21 = (i16 + i20) / 2;
            if (list4.isEmpty()) {
                iArr = iArr2;
            } else {
                int i22 = i13;
                py2 py2Var = new py2(ty2Var2, ol1.m8071a(i22, i21, i22, i8), iMo849H0, iMo849H1);
                o15 o15Var3 = (o15) xb1.m12061l0(i22, list4);
                if (o15Var3 != null) {
                    i3 = iArr3[i22];
                    i2 = iArr2[i22];
                } else {
                    i2 = 0;
                    i3 = 0;
                }
                iArr = iArr2;
                int i23 = 0;
                if (py2Var.m8578b(list4.size() > i6 ? i6 : 0, 0, j04.m5391a(i21, Integer.MAX_VALUE), o15Var3 == null ? null : new j04(j04.m5391a(i2, i3)), 0, 0, 0, false, false).f26484b) {
                    ty2Var2.getClass();
                } else {
                    int size5 = list4.size();
                    jM5391a2 = jM5391a2;
                    int i24 = i21;
                    int i25 = i2;
                    int i26 = i3;
                    int i27 = 0;
                    int i28 = 0;
                    int i29 = 0;
                    int i30 = 0;
                    int i31 = 0;
                    while (true) {
                        if (i29 >= size5) {
                            list4 = list4;
                            break;
                        }
                        int i32 = i24 - i25;
                        i31 = i29 + 1;
                        int iMax = Math.max(i28, i26);
                        o15 o15Var4 = (o15) xb1.m12061l0(i31, list4);
                        if (o15Var4 != null) {
                            i4 = iArr3[i31];
                            i5 = iArr[i31] + iMo849H0;
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        list4 = list4;
                        int i33 = i31 - i30;
                        int i34 = i27;
                        oy2 oy2VarM8578b = py2Var.m8578b(i29 + 2 < list4.size(), i33, j04.m5391a(i32, Integer.MAX_VALUE), o15Var4 == null ? null : new j04(j04.m5391a(i5, i4)), i34, i23, iMax, false, false);
                        if (oy2VarM8578b.f26483a) {
                            int i35 = iMax + iMo849H1 + i23;
                            py2Var.m8577a(oy2VarM8578b, o15Var4 != null, i34, i35, i32, i33);
                            i5 -= iMo849H0;
                            i27 = i34 + 1;
                            if (oy2VarM8578b.f26484b) {
                                i23 = i35;
                                break;
                            }
                            i24 = i21;
                            i30 = i31;
                            i23 = i35;
                            i28 = 0;
                        } else {
                            i27 = i34;
                            i28 = iMax;
                            i24 = i32;
                        }
                        int i36 = i5;
                        i26 = i4;
                        i25 = i36;
                        i29 = i31;
                        list4 = list4;
                    }
                    jM5391a = j04.m5391a(i23 - iMo849H1, i31);
                }
                i11 = (int) (jM5391a >> 32);
                int i37 = (int) (jM5391a & 4294967295L);
                if (i11 <= i || i37 < iMin) {
                    i16 = i21 + 1;
                    if (i16 > i20) {
                        return i16;
                    }
                } else {
                    if (i11 >= i) {
                        return i21;
                    }
                    i20 = i21 - 1;
                }
                size4 = i21;
                iArr2 = iArr;
                jM5391a2 = jM5391a2;
                list4 = list4;
                i6 = 1;
                i8 = Integer.MAX_VALUE;
                i13 = 0;
            }
            jM5391a = jM5391a2;
            i11 = (int) (jM5391a >> 32);
            int i38 = (int) (jM5391a & 4294967295L);
            if (i11 <= i) {
                i16 = i21 + 1;
                if (i16 > i20) {
                    return i16;
                }
            } else {
                i16 = i21 + 1;
                if (i16 > i20) {
                    return i16;
                }
            }
            size4 = i21;
            iArr2 = iArr;
            jM5391a2 = jM5391a2;
            list4 = list4;
            i6 = 1;
            i8 = Integer.MAX_VALUE;
            i13 = 0;
        }
        return size4;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: g */
    public final int mo1677g(t14 t14Var, List list, int i) {
        ArrayList arrayListM10908s = v15.m10908s(t14Var);
        vy2 vy2Var = this.f4107a;
        ty2 ty2Var = vy2Var.f37815f;
        List list2 = (List) xb1.m12061l0(1, arrayListM10908s);
        o15 o15Var = list2 != null ? (o15) xb1.m12060k0(list2) : null;
        List list3 = (List) xb1.m12061l0(2, arrayListM10908s);
        ty2Var.m10580a(o15Var, list3 != null ? (o15) xb1.m12060k0(list3) : null, ol1.m8072b(0, i, 0, 0, 13));
        List list4 = (List) xb1.m12060k0(arrayListM10908s);
        if (list4 == null) {
            list4 = wn2.f38991i;
        }
        return vy2.m11156a(list4, i, t14Var.mo849H0(vy2Var.f37812c), t14Var.mo849H0(vy2Var.f37814e), vy2Var.f37815f);
    }

    public final int hashCode() {
        return this.f4107a.hashCode();
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: i */
    public final int mo1678i(t14 t14Var, List list, int i) {
        ArrayList arrayListM10908s = v15.m10908s(t14Var);
        vy2 vy2Var = this.f4107a;
        ty2 ty2Var = vy2Var.f37815f;
        List list2 = (List) xb1.m12061l0(1, arrayListM10908s);
        o15 o15Var = list2 != null ? (o15) xb1.m12060k0(list2) : null;
        List list3 = (List) xb1.m12061l0(2, arrayListM10908s);
        ty2Var.m10580a(o15Var, list3 != null ? (o15) xb1.m12060k0(list3) : null, ol1.m8072b(0, i, 0, 0, 13));
        List list4 = (List) xb1.m12060k0(arrayListM10908s);
        if (list4 == null) {
            list4 = wn2.f38991i;
        }
        return vy2.m11156a(list4, i, t14Var.mo849H0(vy2Var.f37812c), t14Var.mo849H0(vy2Var.f37814e), vy2Var.f37815f);
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.f4107a + ")";
    }
}
