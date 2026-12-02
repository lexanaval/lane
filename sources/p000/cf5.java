package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class cf5 extends nd8 {

    /* JADX INFO: renamed from: n */
    public static final int[] f4173n = new int[0];

    /* JADX INFO: renamed from: e */
    public final y73 f4174e;

    /* JADX INFO: renamed from: f */
    public final y73 f4175f;

    /* JADX INFO: renamed from: g */
    public int f4176g;

    /* JADX INFO: renamed from: h */
    public ye5 f4177h;

    /* JADX INFO: renamed from: i */
    public ArrayList f4178i;

    /* JADX INFO: renamed from: j */
    public rd8 f4179j;

    /* JADX INFO: renamed from: k */
    public int[] f4180k;

    /* JADX INFO: renamed from: l */
    public int f4181l;

    /* JADX INFO: renamed from: m */
    public boolean f4182m;

    public cf5(long j, rd8 rd8Var, y73 y73Var, y73 y73Var2) {
        super(j, rd8Var);
        this.f4174e = y73Var;
        this.f4175f = y73Var2;
        this.f4179j = rd8.f30331m;
        this.f4180k = f4173n;
        this.f4181l = 1;
    }

    /* JADX INFO: renamed from: A */
    public final void m1700A(long j) {
        synchronized (sd8.f32154c) {
            this.f4179j = this.f4179j.m9254h(j);
        }
    }

    /* JADX INFO: renamed from: B */
    public void mo1701B(ye5 ye5Var) {
        this.f4177h = ye5Var;
    }

    /* JADX INFO: renamed from: C */
    public cf5 mo1702C(y73 y73Var, y73 y73Var2) {
        wj5 wj5Var;
        if (this.f23699c) {
            yu6.m12719a("Cannot use a disposed snapshot");
        }
        if (this.f4182m && this.f23700d < 0) {
            yu6.m12720b("Unsupported operation on a disposed or applied snapshot");
        }
        m1700A(mo2857g());
        Object obj = sd8.f32154c;
        synchronized (obj) {
            long j = sd8.f32156e;
            sd8.f32156e = j + 1;
            sd8.f32155d = sd8.f32155d.m9254h(j);
            rd8 rd8VarMo2855d = mo2855d();
            mo2858r(rd8VarMo2855d.m9254h(j));
            wj5Var = new wj5(j, sd8.m9754a(rd8VarMo2855d, mo2857g() + 1, j), sd8.m9762i(y73Var, mo1705e(), true), sd8.m9763j(y73Var2, mo1707i()), this);
        }
        if (this.f4182m || this.f23699c) {
            return wj5Var;
        }
        long jMo2857g = mo2857g();
        synchronized (obj) {
            long j2 = sd8.f32156e;
            sd8.f32156e = j2 + 1;
            mo2859s(j2);
            sd8.f32155d = sd8.f32155d.m9254h(mo2857g());
        }
        mo2858r(sd8.m9754a(mo2855d(), jMo2857g + 1, mo2857g()));
        return wj5Var;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: b */
    public final void mo1703b() {
        sd8.f32155d = sd8.f32155d.m9251c(mo2857g()).m9250a(this.f4179j);
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: c */
    public void mo1704c() {
        if (this.f23699c) {
            return;
        }
        this.f23699c = true;
        synchronized (sd8.f32154c) {
            m7470o();
        }
        mo1709l();
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: h */
    public int mo1706h() {
        return this.f4176g;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: i */
    public y73 mo1707i() {
        return this.f4175f;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: k */
    public void mo1708k() {
        this.f4181l++;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x008d A[LOOP:0: B:17:0x0038->B:34:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x0090 A[EDGE_INSN: B:38:0x0090->B:35:0x0090 BREAK  A[LOOP:0: B:17:0x0038->B:34:0x008d], SYNTHETIC] */
    @Override // p000.nd8
    /* JADX INFO: renamed from: l */
    public void mo1709l() {
        if (this.f4181l <= 0) {
            yu6.m12719a("no pending nested snapshots");
        }
        int i = this.f4181l - 1;
        this.f4181l = i;
        if (i != 0 || this.f4182m) {
            return;
        }
        ye5 ye5VarMo1717x = mo1717x();
        if (ye5VarMo1717x != null) {
            if (this.f4182m) {
                yu6.m12720b("Unsupported operation on a snapshot that has been applied");
            }
            mo1701B(null);
            long jMo2857g = mo2857g();
            Object[] objArr = ye5VarMo1717x.f41744b;
            long[] jArr = ye5VarMo1717x.f41743a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                for (ug8 ug8VarMo2374a = ((sg8) objArr[(i2 << 3) + i4]).mo2374a(); ug8VarMo2374a != null; ug8VarMo2374a = ug8VarMo2374a.f35653b) {
                                    long j2 = ug8VarMo2374a.f35652a;
                                    if (j2 == jMo2857g || xb1.m12051b0(this.f4179j, Long.valueOf(j2))) {
                                        a78 a78Var = sd8.f32152a;
                                        ug8VarMo2374a.f35652a = 0L;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        m7468a();
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: m */
    public void mo1710m() {
        if (this.f4182m || this.f23699c) {
            return;
        }
        m1715v();
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: n */
    public void mo1711n(sg8 sg8Var) {
        ye5 ye5VarMo1717x = mo1717x();
        if (ye5VarMo1717x == null) {
            ye5 ye5Var = hx7.f13446a;
            ye5VarMo1717x = new ye5();
            mo1701B(ye5VarMo1717x);
        }
        ye5VarMo1717x.m12610a(sg8Var);
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: p */
    public final void mo1712p() {
        int length = this.f4180k.length;
        for (int i = 0; i < length; i++) {
            sd8.m9773t(this.f4180k[i]);
        }
        m7470o();
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: t */
    public void mo1713t(int i) {
        this.f4176g = i;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: u */
    public nd8 mo1714u(y73 y73Var) {
        xj5 xj5Var;
        if (this.f23699c) {
            yu6.m12719a("Cannot use a disposed snapshot");
        }
        if (this.f4182m && this.f23700d < 0) {
            yu6.m12720b("Unsupported operation on a disposed or applied snapshot");
        }
        long jMo2857g = mo2857g();
        m1700A(mo2857g());
        Object obj = sd8.f32154c;
        synchronized (obj) {
            long j = sd8.f32156e;
            sd8.f32156e = j + 1;
            sd8.f32155d = sd8.f32155d.m9254h(j);
            xj5Var = new xj5(j, sd8.m9754a(mo2855d(), jMo2857g + 1, j), sd8.m9762i(y73Var, mo1705e(), true), this);
        }
        if (this.f4182m || this.f23699c) {
            return xj5Var;
        }
        long jMo2857g2 = mo2857g();
        synchronized (obj) {
            long j2 = sd8.f32156e;
            sd8.f32156e = j2 + 1;
            mo2859s(j2);
            sd8.f32155d = sd8.f32155d.m9254h(mo2857g());
        }
        mo2858r(sd8.m9754a(mo2855d(), jMo2857g2 + 1, mo2857g()));
        return xj5Var;
    }

    /* JADX INFO: renamed from: v */
    public final void m1715v() {
        m1700A(mo2857g());
        if (this.f4182m || this.f23699c) {
            return;
        }
        long jMo2857g = mo2857g();
        synchronized (sd8.f32154c) {
            long j = sd8.f32156e;
            sd8.f32156e = j + 1;
            mo2859s(j);
            sd8.f32155d = sd8.f32155d.m9254h(mo2857g());
        }
        mo2858r(sd8.m9754a(mo2855d(), jMo2857g + 1, mo2857g()));
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0101 A[Catch: all -> 0x0160, LOOP:2: B:45:0x00d2->B:55:0x0101, LOOP_END, TryCatch #0 {, blocks: (B:40:0x00b6, B:42:0x00c6, B:45:0x00d2, B:47:0x00de, B:49:0x00e8, B:51:0x00ee, B:52:0x00f9, B:58:0x010a, B:61:0x0114, B:63:0x011e, B:65:0x0128, B:67:0x012e, B:68:0x0138, B:71:0x0140, B:72:0x0143, B:74:0x0147, B:76:0x014e, B:77:0x015a, B:55:0x0101), top: B:87:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0140 A[Catch: all -> 0x0160, LOOP:4: B:61:0x0114->B:71:0x0140, LOOP_END, TryCatch #0 {, blocks: (B:40:0x00b6, B:42:0x00c6, B:45:0x00d2, B:47:0x00de, B:49:0x00e8, B:51:0x00ee, B:52:0x00f9, B:58:0x010a, B:61:0x0114, B:63:0x011e, B:65:0x0128, B:67:0x012e, B:68:0x0138, B:71:0x0140, B:72:0x0143, B:74:0x0147, B:76:0x014e, B:77:0x015a, B:55:0x0101), top: B:87:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0108 A[EDGE_INSN: B:93:0x0108->B:57:0x0108 BREAK  A[LOOP:2: B:45:0x00d2->B:55:0x0101], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0143 A[EDGE_INSN: B:98:0x0143->B:72:0x0143 BREAK  A[LOOP:4: B:61:0x0114->B:71:0x0140], SYNTHETIC] */
    /* JADX INFO: renamed from: w */
    public yy4 mo1716w() {
        HashMap mapM9766m;
        List list;
        ye5 ye5Var;
        long j;
        long j2;
        ye5 ye5VarMo1717x = mo1717x();
        if (ye5VarMo1717x != null) {
            long j3 = sd8.f32161j.f23698b;
            mapM9766m = sd8.m9766m(j3, this, sd8.f32155d.m9251c(j3));
        } else {
            mapM9766m = null;
        }
        wn2 wn2Var = wn2.f38991i;
        synchronized (sd8.f32154c) {
            sd8.m9775v(this);
            if (ye5VarMo1717x == null || ye5VarMo1717x.f41746d == 0) {
                mo1703b();
                wb3 wb3Var = sd8.f32161j;
                ye5 ye5Var2 = wb3Var.f4177h;
                sd8.m9774u(wb3Var, sd8.f32152a);
                if (ye5Var2 == null || !ye5Var2.m12617h()) {
                    list = wn2Var;
                    ye5Var = null;
                } else {
                    list = sd8.f32159h;
                    ye5Var = ye5Var2;
                }
            } else {
                wb3 wb3Var2 = sd8.f32161j;
                yy4 yy4VarM1719z = m1719z(sd8.f32156e, ye5VarMo1717x, mapM9766m, sd8.f32155d.m9251c(wb3Var2.f23698b));
                if (!yy4VarM1719z.equals(pd8.f27161d)) {
                    return yy4VarM1719z;
                }
                mo1703b();
                ye5Var = wb3Var2.f4177h;
                sd8.m9774u(wb3Var2, sd8.f32152a);
                mo1701B(null);
                wb3Var2.f4177h = null;
                list = sd8.f32159h;
            }
            this.f4182m = true;
            if (ye5Var != null) {
                ix7 ix7Var = new ix7(ye5Var);
                if (!ye5Var.m12616g()) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ((m83) list.get(i)).mo5o(ix7Var, this);
                    }
                }
            }
            if (ye5VarMo1717x != null && ye5VarMo1717x.m12617h()) {
                ix7 ix7Var2 = new ix7(ye5VarMo1717x);
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((m83) list.get(i2)).mo5o(ix7Var2, this);
                }
            }
            synchronized (sd8.f32154c) {
                mo1712p();
                sd8.m9757d();
                if (ye5Var != null) {
                    Object[] objArr = ye5Var.f41744b;
                    long[] jArr = ye5Var.f41743a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i3 = 0;
                        j = 128;
                        while (true) {
                            long j4 = jArr[i3];
                            j2 = 255;
                            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i3 != length) {
                                    break;
                                    break;
                                }
                                i3++;
                            } else {
                                int i4 = 8 - ((~(i3 - length)) >>> 31);
                                for (int i5 = 0; i5 < i4; i5++) {
                                    if ((j4 & 255) < 128) {
                                        sd8.m9769p((sg8) objArr[(i3 << 3) + i5]);
                                    }
                                    j4 >>= 8;
                                }
                                if (i4 != 8) {
                                    break;
                                }
                                if (i3 != length) {
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else {
                        j = 128;
                        j2 = 255;
                    }
                } else {
                    j = 128;
                    j2 = 255;
                }
                if (ye5VarMo1717x != null) {
                    Object[] objArr2 = ye5VarMo1717x.f41744b;
                    long[] jArr2 = ye5VarMo1717x.f41743a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j5 = jArr2[i6];
                            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i6 != length2) {
                                    break;
                                    break;
                                }
                                i6++;
                            } else {
                                int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                for (int i8 = 0; i8 < i7; i8++) {
                                    if ((j5 & j2) < j) {
                                        sd8.m9769p((sg8) objArr2[(i6 << 3) + i8]);
                                    }
                                    j5 >>= 8;
                                }
                                if (i7 != 8) {
                                    break;
                                }
                                if (i6 != length2) {
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                ArrayList arrayList = this.f4178i;
                if (arrayList != null) {
                    int size3 = arrayList.size();
                    for (int i9 = 0; i9 < size3; i9++) {
                        sd8.m9769p((sg8) arrayList.get(i9));
                    }
                }
                this.f4178i = null;
            }
            return pd8.f27161d;
        }
    }

    /* JADX INFO: renamed from: x */
    public ye5 mo1717x() {
        return this.f4177h;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: y */
    public y73 mo1705e() {
        return this.f4174e;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x016f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0194  */
    /* JADX WARN: Code duplicated, block: B:78:0x019b A[LOOP:3: B:77:0x0199->B:78:0x019b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:85:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: z */
    public final yy4 m1719z(long j, ye5 ye5Var, HashMap map, rd8 rd8Var) {
        ArrayList arrayList;
        ArrayList arrayListM12073x0;
        ArrayList arrayList2;
        int size;
        int i;
        ArrayList arrayList3;
        int size2;
        int i2;
        sg8 sg8Var;
        ug8 ug8Var;
        rd8 rd8Var2;
        Object[] objArr;
        long[] jArr;
        rd8 rd8Var3;
        Object[] objArr2;
        long[] jArr2;
        int i3;
        long j2;
        ug8 ug8VarM9771r;
        ug8 ug8VarMo4299c;
        rd8 rd8VarM9253g = mo2855d().m9254h(mo2857g()).m9253g(this.f4179j);
        Object[] objArr3 = ye5Var.f41744b;
        long[] jArr3 = ye5Var.f41743a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i4 = 0;
            arrayList2 = null;
            arrayListM12073x0 = null;
            while (true) {
                long j3 = jArr3[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            sg8 sg8Var2 = (sg8) objArr3[(i4 << 3) + i6];
                            jArr2 = jArr3;
                            ug8 ug8VarMo2374a = sg8Var2.mo2374a();
                            i3 = i6;
                            ArrayList arrayList4 = arrayList2;
                            ug8 ug8VarM9771r2 = sd8.m9771r(ug8VarMo2374a, j, rd8Var);
                            ArrayList arrayList5 = arrayListM12073x0;
                            j2 = j3;
                            if (ug8VarM9771r2 == null || (ug8VarM9771r = sd8.m9771r(ug8VarMo2374a, mo2857g(), rd8VarM9253g)) == null || ug8VarM9771r.f35652a == 1 || ug8VarM9771r2.equals(ug8VarM9771r)) {
                                rd8Var3 = rd8VarM9253g;
                            } else {
                                rd8Var3 = rd8VarM9253g;
                                ug8 ug8VarM9771r3 = sd8.m9771r(ug8VarMo2374a, mo2857g(), mo2855d());
                                if (ug8VarM9771r3 == null) {
                                    sd8.m9770q();
                                    throw null;
                                }
                                if (map == null || (ug8VarMo4299c = (ug8) map.get(ug8VarM9771r2)) == null) {
                                    ug8VarMo4299c = sg8Var2.mo4299c(ug8VarM9771r, ug8VarM9771r2, ug8VarM9771r3);
                                }
                                if (ug8VarMo4299c == null) {
                                    return new od8(this);
                                }
                                if (!ug8VarMo4299c.equals(ug8VarM9771r3)) {
                                    if (ug8VarMo4299c.equals(ug8VarM9771r2)) {
                                        ArrayList arrayList6 = arrayList4 == null ? new ArrayList() : arrayList4;
                                        arrayList6.add(new ox5(sg8Var2, ug8VarM9771r2.mo2888c(mo2857g())));
                                        arrayListM12073x0 = arrayList5 == null ? new ArrayList() : arrayList5;
                                        arrayListM12073x0.add(sg8Var2);
                                        arrayList2 = arrayList6;
                                    } else {
                                        arrayList2 = arrayList4 == null ? new ArrayList() : arrayList4;
                                        arrayList2.add(!ug8VarMo4299c.equals(ug8VarM9771r) ? new ox5(sg8Var2, ug8VarMo4299c) : new ox5(sg8Var2, ug8VarM9771r.mo2888c(mo2857g())));
                                    }
                                }
                                arrayListM12073x0 = arrayList5;
                            }
                            arrayList2 = arrayList4;
                            arrayListM12073x0 = arrayList5;
                        } else {
                            rd8Var3 = rd8VarM9253g;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i3 = i6;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i6 = i3 + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        rd8VarM9253g = rd8Var3;
                    }
                    rd8Var2 = rd8VarM9253g;
                    objArr = objArr3;
                    jArr = jArr3;
                    arrayList2 = arrayList2;
                    arrayListM12073x0 = arrayListM12073x0;
                    if (i5 != 8) {
                        break;
                    }
                } else {
                    rd8Var2 = rd8VarM9253g;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i4 != length) {
                    i4++;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    rd8VarM9253g = rd8Var2;
                } else {
                    arrayList = arrayList2;
                }
            }
            if (arrayList2 != null) {
                m1715v();
                size2 = arrayList2.size();
                for (i2 = 0; i2 < size2; i2++) {
                    ox5 ox5Var = (ox5) arrayList2.get(i2);
                    sg8Var = (sg8) ox5Var.f26456i;
                    ug8Var = (ug8) ox5Var.f26457j;
                    ug8Var.f35652a = j;
                    synchronized (sd8.f32154c) {
                        ug8Var.f35653b = sg8Var.mo2374a();
                        sg8Var.mo2375f(ug8Var);
                    }
                }
            }
            if (arrayListM12073x0 != null) {
                size = arrayListM12073x0.size();
                for (i = 0; i < size; i++) {
                    ye5Var.m12621l((sg8) arrayListM12073x0.get(i));
                }
                arrayList3 = this.f4178i;
                if (arrayList3 != null) {
                    arrayListM12073x0 = xb1.m12073x0(arrayList3, arrayListM12073x0);
                }
                this.f4178i = arrayListM12073x0;
            }
            return pd8.f27161d;
        }
        arrayList = null;
        arrayListM12073x0 = null;
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            m1715v();
            size2 = arrayList2.size();
            while (i2 < size2) {
                ox5 ox5Var2 = (ox5) arrayList2.get(i2);
                sg8Var = (sg8) ox5Var2.f26456i;
                ug8Var = (ug8) ox5Var2.f26457j;
                ug8Var.f35652a = j;
                synchronized (sd8.f32154c) {
                    ug8Var.f35653b = sg8Var.mo2374a();
                    sg8Var.mo2375f(ug8Var);
                }
            }
        }
        if (arrayListM12073x0 != null) {
            size = arrayListM12073x0.size();
            while (i < size) {
                ye5Var.m12621l((sg8) arrayListM12073x0.get(i));
            }
            arrayList3 = this.f4178i;
            if (arrayList3 != null) {
                arrayListM12073x0 = xb1.m12073x0(arrayList3, arrayListM12073x0);
            }
            this.f4178i = arrayListM12073x0;
        }
        return pd8.f27161d;
    }
}
