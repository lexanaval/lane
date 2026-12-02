package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gh4 {

    /* JADX INFO: renamed from: a */
    public final xe5 f11105a;

    /* JADX INFO: renamed from: b */
    public C0950zl f11106b;

    /* JADX INFO: renamed from: c */
    public int f11107c;

    /* JADX INFO: renamed from: d */
    public final ye5 f11108d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f11109e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f11110f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f11111g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f11112h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f11113i;

    /* JADX INFO: renamed from: j */
    public u92 f11114j;

    public gh4() {
        long[] jArr = gx7.f11914a;
        this.f11105a = new xe5();
        ye5 ye5Var = hx7.f13446a;
        this.f11108d = new ye5();
        this.f11109e = new ArrayList();
        this.f11110f = new ArrayList();
        this.f11111g = new ArrayList();
        this.f11112h = new ArrayList();
        this.f11113i = new ArrayList();
    }

    /* JADX INFO: renamed from: c */
    public static void m4091c(oh4 oh4Var, int i, eh4 eh4Var, boolean z) {
        int i2 = 0;
        long jMo2395g = oh4Var.mo2395g(0);
        long jM8245a = z ? p04.m8245a(0, i, 1, jMo2395g) : p04.m8245a(i, 0, 2, jMo2395g);
        ch4[] ch4VarArr = eh4Var.f7680a;
        int length = ch4VarArr.length;
        int i3 = 0;
        while (i2 < length) {
            ch4 ch4Var = ch4VarArr[i2];
            int i4 = i3 + 1;
            if (ch4Var != null) {
                ch4Var.f4303l = p04.m8248d(jM8245a, p04.m8247c(oh4Var.mo2395g(i3), jMo2395g));
            }
            i2++;
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m4092h(int[] iArr, oh4 oh4Var, boolean z) {
        int iMo2396h = oh4Var.mo2396h();
        int iMo2390b = oh4Var.mo2390b() + iMo2396h;
        int iMax = 0;
        while (iMo2396h < iMo2390b) {
            int iM6272G = kg3.m6272G(oh4Var, z) + iArr[iMo2396h];
            iArr[iMo2396h] = iM6272G;
            iMax = Math.max(iMax, iM6272G);
            iMo2396h++;
        }
        return iMax;
    }

    /* JADX INFO: renamed from: a */
    public final ch4 m4093a(int i, Object obj) {
        eh4 eh4Var = (eh4) this.f11105a.m12116g(obj);
        if (eh4Var != null) {
            return eh4Var.f7680a[i];
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final long m4094b() {
        ArrayList arrayList = this.f11113i;
        int size = arrayList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            ch4 ch4Var = (ch4) arrayList.get(i);
            dd3 dd3Var = ch4Var.f4306o;
            if (dd3Var != null) {
                jMax = (((long) Math.max((int) (jMax >> 32), ((int) (ch4Var.f4303l >> 32)) + ((int) (dd3Var.f5909u >> 32)))) << 32) | (((long) Math.max((int) (jMax & 4294967295L), ((int) (ch4Var.f4303l & 4294967295L)) + ((int) (dd3Var.f5909u & 4294967295L)))) & 4294967295L);
            }
        }
        return jMax;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:254:0x00d4 A[EDGE_INSN: B:254:0x00d4->B:47:0x00d4 BREAK  A[LOOP:2: B:33:0x0094->B:45:0x00cd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd A[LOOP:2: B:33:0x0094->B:45:0x00cd, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [cp1, qo1] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r20v5, types: [nn1] */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r3v33, types: [ch4[]] */
    /* JADX WARN: Type inference failed for: r6v49, types: [ch4[]] */
    /* JADX INFO: renamed from: d */
    public final void m4095d(int i, int i2, int i3, ArrayList arrayList, C0950zl c0950zl, iv0 iv0Var, boolean z, boolean z2, int i4, boolean z3, int i5, int i6, zo1 zo1Var, ad3 ad3Var) {
        boolean z4;
        xe5 xe5Var;
        long j;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ye5 ye5Var;
        ArrayList arrayList5;
        int[] iArr;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        C0950zl c0950zl2;
        int[] iArr2;
        int i7;
        C0950zl c0950zl3;
        ArrayList arrayList9;
        int i8;
        ye5 ye5Var2;
        ArrayList arrayList10;
        int i9;
        ArrayList arrayList11;
        ArrayList arrayList12;
        C0950zl c0950zl4;
        ArrayList arrayList13;
        int i10;
        int i11;
        int i12;
        int i13;
        ?? r13;
        byte b;
        int i14;
        int i15;
        xe5 xe5Var2;
        long j2;
        long j3;
        int i16;
        int i17;
        long j4;
        ArrayList arrayList14 = arrayList;
        int i18 = i4;
        C0950zl c0950zl5 = this.f11106b;
        this.f11106b = c0950zl;
        int size = arrayList14.size();
        int i19 = 0;
        loop0: while (true) {
            z4 = false;
            xe5Var = this.f11105a;
            if (i19 >= size) {
                if (!xe5Var.m12118i()) {
                    break;
                }
                m4096e();
                return;
            }
            oh4 oh4Var = (oh4) arrayList14.get(i19);
            int size2 = oh4Var.mo2393e().size();
            for (int i20 = 0; i20 < size2; i20++) {
                Object objMo31y = ((l36) oh4Var.mo2393e().get(i20)).mo31y();
                if ((objMo31y instanceof rg4 ? (rg4) objMo31y : null) != null) {
                    break loop0;
                }
            }
            i19++;
        }
        int i21 = this.f11107c;
        oh4 oh4Var2 = (oh4) xb1.m12060k0(arrayList14);
        this.f11107c = oh4Var2 != null ? oh4Var2.getIndex() : 0;
        long j5 = i;
        long j6 = z ? j5 & 4294967295L : j5 << 32;
        boolean z5 = z2 || !z3;
        Object[] objArr = xe5Var.f40201b;
        long[] jArr = xe5Var.f40200a;
        int length = jArr.length - 2;
        ye5 ye5Var3 = this.f11108d;
        if (length >= 0) {
            int i22 = 0;
            while (true) {
                long j7 = jArr[i22];
                j = j6;
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i23 = 8 - ((~(i22 - length)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j7 & 255) < 128) {
                            ye5Var3.m12610a(objArr[(i22 << 3) + i24]);
                        }
                        j7 >>= 8;
                    }
                    if (i23 != 8) {
                        break;
                    }
                    if (i22 != length) {
                        break;
                    }
                    i22++;
                    j6 = j;
                } else if (i22 != length) {
                    break;
                    break;
                } else {
                    i22++;
                    j6 = j;
                }
            }
        } else {
            j = j6;
        }
        int size3 = arrayList14.size();
        int i25 = 0;
        while (true) {
            arrayList2 = this.f11113i;
            arrayList3 = this.f11110f;
            arrayList4 = this.f11109e;
            if (i25 >= size3) {
                break;
            }
            oh4 oh4Var3 = (oh4) arrayList14.get(i25);
            ye5Var3.m12621l(oh4Var3.getKey());
            int size4 = oh4Var3.mo2393e().size();
            int i26 = 0;
            while (true) {
                i14 = size3;
                if (i26 >= size4) {
                    i15 = i25;
                    xe5Var2 = xe5Var;
                    j2 = j;
                    m4097f(oh4Var3.getKey());
                    break;
                }
                Object objMo31y2 = ((l36) oh4Var3.mo2393e().get(i26)).mo31y();
                i15 = i25;
                if ((objMo31y2 instanceof rg4 ? (rg4) objMo31y2 : null) != null) {
                    eh4 eh4Var = (eh4) xe5Var.m12116g(oh4Var3.getKey());
                    int iM12995f = c0950zl5 != null ? c0950zl5.m12995f(oh4Var3.getKey()) : -1;
                    boolean z6 = iM12995f == -1 && c0950zl5 != null;
                    if (eh4Var != null) {
                        xe5Var2 = xe5Var;
                        j3 = j;
                        if (z5) {
                            ArrayList arrayList15 = arrayList2;
                            eh4.m2895b(eh4Var, oh4Var3, zo1Var, ad3Var, i5, i6, z);
                            ch4[] ch4VarArr = eh4Var.f7680a;
                            int length2 = ch4VarArr.length;
                            int i27 = 0;
                            while (i27 < length2) {
                                ch4 ch4Var = ch4VarArr[i27];
                                if (ch4Var != null) {
                                    long j8 = j3;
                                    i17 = length2;
                                    i16 = i27;
                                    if (p04.m8246b(ch4Var.f4303l, 9223372034707292159L)) {
                                        j4 = j8;
                                    } else {
                                        j4 = j8;
                                        ch4Var.f4303l = p04.m8248d(ch4Var.f4303l, j4);
                                    }
                                } else {
                                    i16 = i27;
                                    i17 = length2;
                                    j4 = j3;
                                }
                                long j9 = j4;
                                length2 = i17;
                                j3 = j9;
                                i27 = i16 + 1;
                            }
                            j2 = j3;
                            if (z6) {
                                for (ch4 ch4Var2 : eh4Var.f7680a) {
                                    if (ch4Var2 != null) {
                                        if (ch4Var2.m1732b()) {
                                            arrayList15.remove(ch4Var2);
                                            u92 u92Var = this.f11114j;
                                            if (u92Var != null) {
                                                x11.m11768C(u92Var);
                                            }
                                        }
                                        ch4Var2.m1731a();
                                    }
                                }
                            }
                            m4098g(oh4Var3, false);
                            break;
                        }
                    } else {
                        eh4 eh4Var2 = new eh4(this);
                        xe5Var2 = xe5Var;
                        ArrayList arrayList16 = arrayList3;
                        ArrayList arrayList17 = arrayList4;
                        j3 = j;
                        eh4.m2895b(eh4Var2, oh4Var3, zo1Var, ad3Var, i5, i6, z);
                        xe5Var2.m12122m(oh4Var3.getKey(), eh4Var2);
                        if (oh4Var3.getIndex() == iM12995f || iM12995f == -1) {
                            long jMo2395g = oh4Var3.mo2395g(0);
                            m4091c(oh4Var3, (int) (z ? jMo2395g & 4294967295L : jMo2395g >> 32), eh4Var2, z);
                            if (z6) {
                                for (ch4 ch4Var3 : eh4Var2.f7680a) {
                                    if (ch4Var3 != null) {
                                        ch4Var3.m1731a();
                                    }
                                }
                            }
                        } else if (iM12995f < i21) {
                            arrayList17.add(oh4Var3);
                        } else {
                            arrayList16.add(oh4Var3);
                        }
                    }
                    j2 = j3;
                    break;
                }
                i26++;
                arrayList3 = arrayList3;
                arrayList2 = arrayList2;
                i21 = i21;
                j = j;
                xe5Var = xe5Var;
                arrayList4 = arrayList4;
                size3 = i14;
                i25 = i15;
            }
            i25 = i15 + 1;
            arrayList14 = arrayList;
            xe5Var = xe5Var2;
            i21 = i21;
            size3 = i14;
            j = j2;
        }
        ArrayList arrayList18 = arrayList2;
        xe5 xe5Var3 = xe5Var;
        ArrayList arrayList19 = arrayList4;
        int[] iArr3 = new int[i18];
        if (z5 && c0950zl5 != null) {
            if (arrayList19.isEmpty()) {
                b = 0;
            } else {
                if (arrayList19.size() > 1) {
                    ac1.m224X(arrayList19, new fh4(c0950zl5, (byte) 2));
                }
                int size5 = arrayList19.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    oh4 oh4Var4 = (oh4) arrayList19.get(i28);
                    int iM4092h = i5 - m4092h(iArr3, oh4Var4, z);
                    Object objM12116g = xe5Var3.m12116g(oh4Var4.getKey());
                    objM12116g.getClass();
                    m4091c(oh4Var4, iM4092h, (eh4) objM12116g, z);
                    m4098g(oh4Var4, false);
                }
                b = 0;
                Arrays.fill(iArr3, 0, i18, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    ac1.m224X(arrayList3, new fh4(c0950zl5, b));
                }
                int size6 = arrayList3.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    oh4 oh4Var5 = (oh4) arrayList3.get(i29);
                    int iM4092h2 = (m4092h(iArr3, oh4Var5, z) + i6) - kg3.m6272G(oh4Var5, z);
                    Object objM12116g2 = xe5Var3.m12116g(oh4Var5.getKey());
                    objM12116g2.getClass();
                    m4091c(oh4Var5, iM4092h2, (eh4) objM12116g2, z);
                    m4098g(oh4Var5, false);
                }
                Arrays.fill(iArr3, 0, i18, 0);
            }
        }
        Object[] objArr2 = ye5Var3.f41744b;
        long[] jArr2 = ye5Var3.f41743a;
        int length3 = jArr2.length - 2;
        ArrayList arrayList20 = this.f11112h;
        ArrayList arrayList21 = this.f11111g;
        if (length3 >= 0) {
            arrayList6 = arrayList3;
            int i30 = 0;
            while (true) {
                long j10 = jArr2[i30];
                long[] jArr3 = jArr2;
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i31 = 8 - ((~(i30 - length3)) >>> 31);
                    long j11 = j10;
                    int i32 = 0;
                    boolean z7 = z4;
                    while (i32 < i31) {
                        if ((j11 & 255) < 128) {
                            Object obj = objArr2[(i30 << 3) + i32];
                            eh4 eh4Var3 = (eh4) xe5Var3.m12116g(obj);
                            ye5Var2 = ye5Var3;
                            arrayList10 = arrayList19;
                            if (eh4Var3 != null) {
                                int iM12995f2 = c0950zl.m12995f(obj);
                                i9 = i32;
                                int iMin = Math.min(i18, eh4Var3.f7684e);
                                eh4Var3.f7684e = iMin;
                                int i33 = i31;
                                eh4Var3.f7683d = Math.min(i18 - iMin, eh4Var3.f7683d);
                                if (iM12995f2 == -1) {
                                    ch4[] ch4VarArr2 = eh4Var3.f7680a;
                                    int length4 = ch4VarArr2.length;
                                    int i34 = 0;
                                    boolean z8 = false;
                                    int i35 = 0;
                                    ?? r20 = z7;
                                    while (i34 < length4) {
                                        ch4[] ch4VarArr3 = ch4VarArr2;
                                        ch4 ch4Var4 = ch4VarArr3[i34];
                                        int i36 = i35 + 1;
                                        if (ch4Var4 != null) {
                                            i13 = i34;
                                            if (ch4Var4.m1732b()) {
                                                length4 = length4;
                                                i30 = i30;
                                                r13 = r20;
                                            } else {
                                                if (((Boolean) ch4Var4.f4302k.getValue()).booleanValue()) {
                                                    ch4Var4.m1733c();
                                                    eh4Var3.f7680a[i35] = r20;
                                                    arrayList18.remove(ch4Var4);
                                                    u92 u92Var2 = this.f11114j;
                                                    if (u92Var2 != null) {
                                                        x11.m11768C(u92Var2);
                                                    }
                                                } else {
                                                    dd3 dd3Var = ch4Var4.f4306o;
                                                    if (dd3Var != null) {
                                                        k99 k99Var = ch4Var4.f4297f;
                                                        if (ch4Var4.m1732b() || k99Var == null) {
                                                            r13 = r20;
                                                        } else {
                                                            ch4Var4.f4301j.setValue(Boolean.TRUE);
                                                            ?? r14 = r20;
                                                            e65.m2776G(ch4Var4.f4292a, r14, r14, new x42(ch4Var4, k99Var, dd3Var, (nn1) r20, (byte) 13), 3);
                                                            r13 = r14;
                                                        }
                                                    } else {
                                                        r13 = r20;
                                                    }
                                                    if (ch4Var4.m1732b()) {
                                                        arrayList18.add(ch4Var4);
                                                        u92 u92Var3 = this.f11114j;
                                                        r13 = r13;
                                                        if (u92Var3 != null) {
                                                            x11.m11768C(u92Var3);
                                                            r13 = r13;
                                                        }
                                                    } else {
                                                        ch4Var4.m1733c();
                                                        eh4Var3.f7680a[i35] = r13;
                                                    }
                                                }
                                                i34 = i13 + 1;
                                                i30 = i30;
                                                r20 = r13;
                                                ch4VarArr2 = ch4VarArr3;
                                                i35 = i36;
                                                length4 = length4;
                                            }
                                            z8 = true;
                                            i34 = i13 + 1;
                                            i30 = i30;
                                            r20 = r13;
                                            ch4VarArr2 = ch4VarArr3;
                                            i35 = i36;
                                            length4 = length4;
                                        } else {
                                            i13 = i34;
                                        }
                                        length4 = length4;
                                        i30 = i30;
                                        r13 = r20;
                                        i34 = i13 + 1;
                                        i30 = i30;
                                        r20 = r13;
                                        ch4VarArr2 = ch4VarArr3;
                                        i35 = i36;
                                        length4 = length4;
                                    }
                                    i12 = i30;
                                    if (!z8) {
                                        m4097f(obj);
                                    }
                                    arrayList11 = arrayList20;
                                } else {
                                    i12 = i30;
                                    nl1 nl1Var = eh4Var3.f7681b;
                                    nl1Var.getClass();
                                    ArrayList arrayList22 = arrayList20;
                                    oh4 oh4VarMo5293e1 = iv0Var.mo5293e1(iM12995f2, eh4Var3.f7683d, eh4Var3.f7684e, nl1Var.f24018a);
                                    oh4VarMo5293e1.mo2398j();
                                    ch4[] ch4VarArr4 = eh4Var3.f7680a;
                                    int length5 = ch4VarArr4.length;
                                    int i37 = 0;
                                    while (true) {
                                        oh4 oh4Var6 = oh4VarMo5293e1;
                                        if (i37 < length5) {
                                            ch4 ch4Var5 = ch4VarArr4[i37];
                                            if (ch4Var5 != null && ((Boolean) ch4Var5.f4299h.getValue()).booleanValue()) {
                                            }
                                            i37++;
                                            oh4VarMo5293e1 = oh4Var6;
                                            ch4VarArr4 = ch4VarArr4;
                                        } else if (c0950zl5 != null && iM12995f2 == c0950zl5.m12995f(obj)) {
                                            m4097f(obj);
                                            arrayList11 = arrayList22;
                                        }
                                        iArr3 = iArr3;
                                        c0950zl4 = c0950zl5;
                                        i11 = i12;
                                        arrayList12 = arrayList21;
                                        arrayList11 = arrayList22;
                                        arrayList13 = arrayList18;
                                        i10 = i33;
                                        eh4Var3.m2896a(oh4Var6, zo1Var, ad3Var, i5, i6, eh4Var3.f7682c);
                                        if (iM12995f2 < this.f11107c) {
                                            arrayList12.add(oh4Var6);
                                        } else {
                                            arrayList11.add(oh4Var6);
                                        }
                                    }
                                }
                                arrayList12 = arrayList21;
                                c0950zl4 = c0950zl5;
                                arrayList13 = arrayList18;
                                i10 = i33;
                                i11 = i12;
                            }
                            j11 >>= 8;
                            i18 = i4;
                            arrayList20 = arrayList11;
                            arrayList21 = arrayList12;
                            i32 = i9 + 1;
                            i30 = i11;
                            i31 = i10;
                            c0950zl5 = c0950zl4;
                            arrayList18 = arrayList13;
                            iArr3 = iArr3;
                            ye5Var3 = ye5Var2;
                            arrayList19 = arrayList10;
                            z7 = false;
                        } else {
                            ye5Var2 = ye5Var3;
                            arrayList10 = arrayList19;
                        }
                        iArr3 = iArr3;
                        i9 = i32;
                        arrayList11 = arrayList20;
                        arrayList12 = arrayList21;
                        c0950zl4 = c0950zl5;
                        arrayList13 = arrayList18;
                        i10 = i31;
                        i11 = i30;
                        j11 >>= 8;
                        i18 = i4;
                        arrayList20 = arrayList11;
                        arrayList21 = arrayList12;
                        i32 = i9 + 1;
                        i30 = i11;
                        i31 = i10;
                        c0950zl5 = c0950zl4;
                        arrayList18 = arrayList13;
                        iArr3 = iArr3;
                        ye5Var3 = ye5Var2;
                        arrayList19 = arrayList10;
                        z7 = false;
                    }
                    ye5Var = ye5Var3;
                    arrayList5 = arrayList19;
                    iArr = iArr3;
                    arrayList7 = arrayList20;
                    arrayList8 = arrayList21;
                    c0950zl3 = c0950zl5;
                    arrayList9 = arrayList18;
                    c0950zl2 = c0950zl;
                    i8 = i30;
                    if (i31 != 8) {
                        break;
                    }
                } else {
                    ye5Var = ye5Var3;
                    arrayList5 = arrayList19;
                    iArr = iArr3;
                    arrayList7 = arrayList20;
                    arrayList8 = arrayList21;
                    c0950zl3 = c0950zl5;
                    arrayList9 = arrayList18;
                    c0950zl2 = c0950zl;
                    i8 = i30;
                }
                if (i8 == length3) {
                    break;
                }
                i30 = i8 + 1;
                i18 = i4;
                arrayList20 = arrayList7;
                arrayList21 = arrayList8;
                c0950zl5 = c0950zl3;
                arrayList18 = arrayList9;
                iArr3 = iArr;
                jArr2 = jArr3;
                ye5Var3 = ye5Var;
                arrayList19 = arrayList5;
                z4 = false;
            }
        } else {
            ye5Var = ye5Var3;
            arrayList5 = arrayList19;
            iArr = iArr3;
            arrayList6 = arrayList3;
            arrayList7 = arrayList20;
            arrayList8 = arrayList21;
            c0950zl2 = c0950zl;
        }
        if (arrayList8.isEmpty()) {
            iArr2 = iArr;
        } else {
            if (arrayList8.size() > 1) {
                ac1.m224X(arrayList8, new fh4(c0950zl2, (byte) 3));
            }
            int size7 = arrayList8.size();
            int i38 = 0;
            while (i38 < size7) {
                oh4 oh4Var7 = (oh4) arrayList8.get(i38);
                Object objM12116g3 = xe5Var3.m12116g(oh4Var7.getKey());
                objM12116g3.getClass();
                eh4 eh4Var4 = (eh4) objM12116g3;
                int[] iArr4 = iArr;
                int iM4092h3 = m4092h(iArr4, oh4Var7, z);
                if (z2) {
                    long jMo2395g2 = ((oh4) xb1.m12058i0(arrayList)).mo2395g(0);
                    i7 = (int) (z ? jMo2395g2 & 4294967295L : jMo2395g2 >> 32);
                } else {
                    i7 = eh4Var4.f7685f;
                }
                oh4Var7.mo2399k(i7 - iM4092h3, eh4Var4.f7682c, i2, i3);
                if (z5) {
                    m4098g(oh4Var7, true);
                }
                i38++;
                iArr = iArr4;
            }
            iArr2 = iArr;
            Arrays.fill(iArr2, 0, i4, 0);
        }
        if (!arrayList7.isEmpty()) {
            if (arrayList7.size() > 1) {
                ac1.m224X(arrayList7, new fh4(c0950zl2, (byte) 1));
            }
            int size8 = arrayList7.size();
            for (int i39 = 0; i39 < size8; i39++) {
                oh4 oh4Var8 = (oh4) arrayList7.get(i39);
                Object objM12116g4 = xe5Var3.m12116g(oh4Var8.getKey());
                objM12116g4.getClass();
                eh4 eh4Var5 = (eh4) objM12116g4;
                oh4Var8.mo2399k((eh4Var5.f7686g - kg3.m6272G(oh4Var8, z)) + m4092h(iArr2, oh4Var8, z), eh4Var5.f7682c, i2, i3);
                if (z5) {
                    m4098g(oh4Var8, true);
                }
            }
        }
        Collections.reverse(arrayList8);
        arrayList.addAll(0, arrayList8);
        arrayList.addAll(arrayList7);
        arrayList5.clear();
        arrayList6.clear();
        arrayList8.clear();
        arrayList7.clear();
        ye5Var.m12611b();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[LOOP:0: B:7:0x0013->B:22:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[EDGE_INSN: B:26:0x005a->B:23:0x005a BREAK  A[LOOP:0: B:7:0x0013->B:22:0x0057], SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final void m4096e() {
        xe5 xe5Var = this.f11105a;
        if (xe5Var.m12119j()) {
            Object[] objArr = xe5Var.f40202c;
            long[] jArr = xe5Var.f40200a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                for (ch4 ch4Var : ((eh4) objArr[(i << 3) + i3]).f7680a) {
                                    if (ch4Var != null) {
                                        ch4Var.m1733c();
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            xe5Var.m12110a();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4097f(Object obj) {
        eh4 eh4Var = (eh4) this.f11105a.m12120k(obj);
        if (eh4Var != null) {
            for (ch4 ch4Var : eh4Var.f7680a) {
                if (ch4Var != null) {
                    ch4Var.m1733c();
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4098g(oh4 oh4Var, boolean z) {
        Object objM12116g = this.f11105a.m12116g(oh4Var.getKey());
        objM12116g.getClass();
        ch4[] ch4VarArr = ((eh4) objM12116g).f7680a;
        int length = ch4VarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            ch4 ch4Var = ch4VarArr[i];
            int i3 = i2 + 1;
            if (ch4Var != null) {
                long jMo2395g = oh4Var.mo2395g(i2);
                long j = ch4Var.f4303l;
                if (!p04.m8246b(j, 9223372034707292159L) && !p04.m8246b(j, jMo2395g)) {
                    long jM8247c = p04.m8247c(jMo2395g, j);
                    ev2 ev2Var = ch4Var.f4296e;
                    if (ev2Var != null) {
                        long jM8247c2 = p04.m8247c(((p04) ch4Var.f4309r.getValue()).f26552a, jM8247c);
                        ch4Var.m1734d(jM8247c2);
                        ch4Var.f4299h.setValue(Boolean.TRUE);
                        ch4Var.f4298g = z;
                        e65.m2776G(ch4Var.f4292a, null, null, new C0631r(ch4Var, ev2Var, jM8247c2, (nn1) null, (byte) 7), 3);
                    }
                }
                ch4Var.f4303l = jMo2395g;
            }
            i++;
            i2 = i3;
        }
    }
}
