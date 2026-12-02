package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dm5 extends nm5 {

    /* JADX INFO: renamed from: c */
    public final nb5 f6372c;

    /* JADX INFO: renamed from: d */
    public final tf1 f6373d;

    /* JADX INFO: renamed from: e */
    public final tu4 f6374e;

    /* JADX INFO: renamed from: f */
    public im5 f6375f;

    /* JADX INFO: renamed from: g */
    public ft6 f6376g;

    /* JADX INFO: renamed from: h */
    public boolean f6377h;

    /* JADX INFO: renamed from: i */
    public boolean f6378i;

    /* JADX INFO: renamed from: j */
    public boolean f6379j;

    public dm5(nb5 nb5Var) {
        this.f6372c = nb5Var;
        tf1 tf1Var = new tf1((byte) 7);
        tf1Var.f33881k = new long[2];
        this.f6373d = tf1Var;
        this.f6374e = new tu4(2);
        this.f6378i = true;
        this.f6379j = true;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x030e A[EDGE_INSN: B:154:0x030e->B:155:0x0310 BREAK  A[LOOP:9: B:149:0x02f1->B:152:0x0309]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [nb5] */
    /* JADX WARN: Type inference failed for: r5v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40, types: [nb5] */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [kf5] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26, types: [kf5] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    @Override // p000.nm5
    /* JADX INFO: renamed from: a */
    public final boolean mo2420a(tu4 tu4Var, be4 be4Var, h12 h12Var, boolean z) {
        tf1 tf1Var;
        tu4 tu4Var2;
        Object obj;
        boolean z2;
        boolean z3;
        ft6 ft6Var;
        boolean z4;
        byte b;
        int i;
        boolean z5;
        boolean zMo2420a = super.mo2420a(tu4Var, be4Var, h12Var, z);
        ?? M11348K = this.f6372c;
        boolean z6 = true;
        if (M11348K.f23514v) {
            ?? kf5Var = 0;
            while (M11348K != 0) {
                if (M11348K instanceof qt6) {
                    this.f6375f = C0823w5.m11352O((qt6) M11348K, 16);
                } else if ((M11348K.f23503k & 16) != 0 && (M11348K instanceof k32)) {
                    nb5 nb5Var = ((k32) M11348K).f17225x;
                    int i2 = 0;
                    M11348K = M11348K;
                    kf5Var = kf5Var;
                    while (nb5Var != null) {
                        if ((nb5Var.f23503k & 16) != 0) {
                            i2++;
                            kf5Var = kf5Var;
                            if (i2 == 1) {
                                M11348K = nb5Var;
                            } else {
                                if (kf5Var == 0) {
                                    kf5Var = new kf5(0, new nb5[16]);
                                }
                                if (M11348K != 0) {
                                    kf5Var.m6248b(M11348K);
                                    M11348K = 0;
                                }
                                kf5Var.m6248b(nb5Var);
                            }
                        }
                        nb5Var = nb5Var.f23506n;
                        M11348K = M11348K;
                        kf5Var = kf5Var;
                    }
                    if (i2 != 1) {
                    }
                }
                M11348K = C0823w5.m11348K(kf5Var);
            }
            if (this.f6375f != null) {
                int iM10410e = tu4Var.m10410e();
                int i3 = 0;
                while (true) {
                    tf1Var = this.f6373d;
                    tu4Var2 = this.f6374e;
                    if (i3 >= iM10410e) {
                        break;
                    }
                    long jM10407b = tu4Var.m10407b(i3);
                    nt6 nt6Var = (nt6) tu4Var.m10411f(i3);
                    if (tf1Var.m10281g(jM10407b)) {
                        boolean z7 = z6;
                        long j = nt6Var.f24349g;
                        long j2 = nt6Var.f24345c;
                        if ((((j & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z5 = z7;
                            ArrayList arrayList = new ArrayList(nt6Var.m7708b().size());
                            List listM7708b = nt6Var.m7708b();
                            int size = listM7708b.size();
                            int i4 = 0;
                            while (i4 < size) {
                                List list = listM7708b;
                                uf3 uf3Var = (uf3) listM7708b.get(i4);
                                tu4 tu4Var3 = tu4Var2;
                                long j3 = jM10407b;
                                long j4 = uf3Var.f35598b;
                                if ((((j4 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    long j5 = uf3Var.f35597a;
                                    im5 im5Var = this.f6375f;
                                    im5Var.getClass();
                                    arrayList.add(new uf3(j5, im5Var.mo634M(be4Var, j4), uf3Var.f35599c, uf3Var.f35600d, uf3Var.f35601e));
                                }
                                i4++;
                                size = size;
                                listM7708b = list;
                                tu4Var2 = tu4Var3;
                                jM10407b = j3;
                                nt6Var = nt6Var;
                            }
                            tu4 tu4Var4 = tu4Var2;
                            long j6 = jM10407b;
                            im5 im5Var2 = this.f6375f;
                            im5Var2.getClass();
                            long jMo634M = im5Var2.mo634M(be4Var, j);
                            im5 im5Var3 = this.f6375f;
                            im5Var3.getClass();
                            nt6 nt6Var2 = new nt6(nt6Var.f24343a, nt6Var.f24344b, im5Var3.mo634M(be4Var, j2), nt6Var.f24346d, nt6Var.f24347e, nt6Var.f24348f, jMo634M, nt6Var.f24350h, nt6Var.f24351i, arrayList, nt6Var.f24352j, nt6Var.f24353k, nt6Var.f24354l, nt6Var.f24356n);
                            nt6 nt6Var3 = nt6Var.f24359q;
                            if (nt6Var3 == null) {
                                nt6Var3 = nt6Var;
                            }
                            nt6Var2.f24359q = nt6Var3;
                            nt6 nt6Var4 = nt6Var.f24359q;
                            if (nt6Var4 != null) {
                                nt6Var = nt6Var4;
                            }
                            nt6Var2.f24359q = nt6Var;
                            tu4Var4.m10408c(j6, nt6Var2);
                        } else {
                            z5 = z7;
                        }
                    } else {
                        z5 = z6;
                    }
                    i3++;
                    z6 = z5;
                    iM10410e = iM10410e;
                    zMo2420a = zMo2420a;
                }
                boolean z8 = zMo2420a;
                boolean z9 = z6;
                if (tu4Var2.m10410e() == 0) {
                    tf1Var.f33880j = 0;
                    this.f24065a.m6253g();
                    return z9;
                }
                int i5 = tf1Var.f33880j;
                while (true) {
                    i5--;
                    if (-1 >= i5) {
                        break;
                    }
                    long j7 = ((long[]) tf1Var.f33881k)[i5];
                    if (tu4Var.f34691i) {
                        int i6 = tu4Var.f34694l;
                        long[] jArr = tu4Var.f34692j;
                        Object[] objArr = tu4Var.f34693k;
                        int i7 = 0;
                        for (int i8 = 0; i8 < i6; i8++) {
                            Object obj2 = objArr[i8];
                            if (obj2 != z14.f42698h) {
                                if (i8 != i7) {
                                    jArr[i7] = jArr[i8];
                                    objArr[i7] = obj2;
                                    objArr[i8] = null;
                                }
                                i7++;
                            }
                        }
                        tu4Var.f34691i = false;
                        tu4Var.f34694l = i7;
                    }
                    if (j15.m5452h(tu4Var.f34692j, tu4Var.f34694l, j7) < 0 && i5 < (i = tf1Var.f33880j)) {
                        int i9 = i - 1;
                        int i10 = i5;
                        while (i10 < i9) {
                            long[] jArr2 = (long[]) tf1Var.f33881k;
                            int i11 = i10 + 1;
                            jArr2[i10] = jArr2[i11];
                            i10 = i11;
                        }
                        tf1Var.f33880j--;
                    }
                }
                ArrayList arrayList2 = new ArrayList(tu4Var2.m10410e());
                int iM10410e2 = tu4Var2.m10410e();
                for (int i12 = 0; i12 < iM10410e2; i12++) {
                    arrayList2.add(tu4Var2.m10411f(i12));
                }
                ft6 ft6Var2 = new ft6(arrayList2, h12Var);
                int size2 = arrayList2.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i13);
                    if (h12Var.m4347g(((nt6) obj).f24343a)) {
                        break;
                    }
                    i13++;
                }
                nt6 nt6Var5 = (nt6) obj;
                if (nt6Var5 != null) {
                    boolean z10 = nt6Var5.f24346d;
                    z2 = false;
                    if (z) {
                        z4 = this.f6378i;
                        if (!z4 && (z10 || nt6Var5.f24350h)) {
                            im5 im5Var4 = this.f6375f;
                            im5Var4.getClass();
                            long j8 = im5Var4.f19045k;
                            long j9 = nt6Var5.f24345c;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L));
                            z4 = !((fIntBitsToFloat < 0.0f ? z9 : false) | (fIntBitsToFloat > ((float) ((int) (j8 >> 32))) ? z9 : false) | (fIntBitsToFloat2 < 0.0f ? z9 : false) | (fIntBitsToFloat2 > ((float) ((int) (j8 & 4294967295L))) ? z9 : false));
                            this.f6378i = z4;
                        }
                    } else {
                        this.f6378i = false;
                        z4 = false;
                    }
                    boolean z11 = this.f6377h;
                    if (z4 == z11 || !((b = ft6Var2.f9988f) == 3 || b == 4 || b == 5)) {
                        byte b2 = ft6Var2.f9988f;
                        if (b2 == 4 && z11 && !this.f6379j) {
                            ft6Var2.f9988f = (byte) 3;
                        } else if (b2 == 5 && z4 && z10) {
                            ft6Var2.f9988f = (byte) 3;
                        }
                    } else {
                        ft6Var2.f9988f = z4 ? (byte) 4 : (byte) 5;
                    }
                } else {
                    z2 = false;
                }
                if (z8 || ft6Var2.f9988f != 3 || (ft6Var = this.f6376g) == null) {
                    z3 = z9;
                    break;
                }
                ?? r1 = ft6Var.f9983a;
                int size3 = r1.size();
                ?? r4 = ft6Var2.f9983a;
                if (size3 != r4.size()) {
                    z3 = z9;
                    break;
                }
                int size4 = r4.size();
                ?? r5 = z2;
                while (true) {
                    if (r5 >= size4) {
                        z3 = z2;
                        break;
                    }
                    if (!nq5.m7691c(((nt6) r1.get(r5)).f24345c, ((nt6) r4.get(r5)).f24345c)) {
                        z3 = z9;
                        break;
                    }
                    r5++;
                }
                this.f6376g = ft6Var2;
                return z3;
            }
        }
        return true;
    }

    @Override // p000.nm5
    /* JADX INFO: renamed from: b */
    public final void mo2421b(h12 h12Var) {
        super.mo2421b(h12Var);
        ft6 ft6Var = this.f6376g;
        if (ft6Var == null) {
            return;
        }
        this.f6377h = this.f6378i;
        List list = ft6Var.f9983a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            nt6 nt6Var = (nt6) list.get(i);
            boolean z = nt6Var.f24346d;
            long j = nt6Var.f24343a;
            boolean zM4347g = h12Var.m4347g(j);
            boolean z2 = this.f6378i;
            if (!z && (!zM4347g || !z2)) {
                this.f6373d.m10292w(j);
            }
        }
        this.f6378i = false;
        this.f6379j = ft6Var.f9988f == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [kf5] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [kf5] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [nb5] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [nb5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: c */
    public final void m2422c() {
        kf5 kf5Var = this.f24065a;
        Object[] objArr = kf5Var.f17776i;
        int i = kf5Var.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            ((dm5) objArr[i2]).m2422c();
        }
        ?? M11348K = this.f6372c;
        ?? kf5Var2 = 0;
        while (M11348K != 0) {
            if (M11348K instanceof qt6) {
                ((qt6) M11348K).mo3599R();
            } else if ((M11348K.f23503k & 16) != 0 && (M11348K instanceof k32)) {
                nb5 nb5Var = ((k32) M11348K).f17225x;
                int i3 = 0;
                kf5Var2 = kf5Var2;
                M11348K = M11348K;
                while (nb5Var != null) {
                    if ((nb5Var.f23503k & 16) != 0) {
                        i3++;
                        kf5Var2 = kf5Var2;
                        if (i3 == 1) {
                            M11348K = nb5Var;
                        } else {
                            if (kf5Var2 == 0) {
                                kf5Var2 = new kf5(0, new nb5[16]);
                            }
                            if (M11348K != 0) {
                                kf5Var2.m6248b(M11348K);
                                M11348K = 0;
                            }
                            kf5Var2.m6248b(nb5Var);
                        }
                    }
                    nb5Var = nb5Var.f23506n;
                    kf5Var2 = kf5Var2;
                    M11348K = M11348K;
                }
                if (i3 != 1) {
                }
            }
            M11348K = C0823w5.m11348K(kf5Var2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [nb5] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: d */
    public final boolean m2423d(h12 h12Var) {
        boolean z;
        te4 te4Var;
        tu4 tu4Var = this.f6374e;
        if (tu4Var.m10410e() != 0) {
            nb5 nb5Var = this.f6372c;
            if (nb5Var.f23514v) {
                im5 im5Var = nb5Var.f23508p;
                if ((im5Var == null || (te4Var = im5Var.f14787C) == null) ? false : te4Var.m10214L()) {
                    ft6 ft6Var = this.f6376g;
                    ft6Var.getClass();
                    im5 im5Var2 = this.f6375f;
                    im5Var2.getClass();
                    long j = im5Var2.f19045k;
                    ?? M11348K = nb5Var;
                    ?? kf5Var = 0;
                    while (true) {
                        z = true;
                        if (M11348K == 0) {
                            break;
                        }
                        if (M11348K instanceof qt6) {
                            ((qt6) M11348K).mo3598F(ft6Var, gt6.f11792k, j);
                        } else if ((M11348K.f23503k & 16) != 0 && (M11348K instanceof k32)) {
                            nb5 nb5Var2 = ((k32) M11348K).f17225x;
                            int i = 0;
                            M11348K = M11348K;
                            kf5Var = kf5Var;
                            while (nb5Var2 != null) {
                                if ((nb5Var2.f23503k & 16) != 0) {
                                    i++;
                                    kf5Var = kf5Var;
                                    if (i == 1) {
                                        M11348K = nb5Var2;
                                    } else {
                                        if (kf5Var == 0) {
                                            kf5Var = new kf5(0, new nb5[16]);
                                        }
                                        if (M11348K != 0) {
                                            kf5Var.m6248b(M11348K);
                                            M11348K = 0;
                                        }
                                        kf5Var.m6248b(nb5Var2);
                                    }
                                }
                                nb5Var2 = nb5Var2.f23506n;
                                M11348K = M11348K;
                                kf5Var = kf5Var;
                            }
                            if (i != 1) {
                            }
                        }
                        M11348K = C0823w5.m11348K(kf5Var);
                    }
                    if (nb5Var.f23514v) {
                        kf5 kf5Var2 = this.f24065a;
                        Object[] objArr = kf5Var2.f17776i;
                        int i2 = kf5Var2.f17778k;
                        for (int i3 = 0; i3 < i2; i3++) {
                            ((dm5) objArr[i3]).m2423d(h12Var);
                        }
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        mo2421b(h12Var);
        int i4 = tu4Var.f34694l;
        Object[] objArr2 = tu4Var.f34693k;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr2[i5] = null;
        }
        tu4Var.f34694l = 0;
        tu4Var.f34691i = false;
        this.f6375f = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [nb5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [nb5] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [nb5] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [kf5] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [kf5] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r6v10, types: [nb5] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [kf5] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [kf5] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: e */
    public final boolean m2424e(h12 h12Var, boolean z) {
        te4 te4Var;
        if (this.f6374e.m10410e() == 0) {
            return false;
        }
        ?? M11348K = this.f6372c;
        if (M11348K.f23514v) {
            im5 im5Var = M11348K.f23508p;
            if ((im5Var == null || (te4Var = im5Var.f14787C) == null) ? false : te4Var.m10214L()) {
                ft6 ft6Var = this.f6376g;
                ft6Var.getClass();
                im5 im5Var2 = this.f6375f;
                im5Var2.getClass();
                long j = im5Var2.f19045k;
                ?? M11348K2 = M11348K;
                ?? kf5Var = 0;
                while (M11348K2 != 0) {
                    if (M11348K2 instanceof qt6) {
                        ((qt6) M11348K2).mo3598F(ft6Var, gt6.f11790i, j);
                    } else if ((M11348K2.f23503k & 16) != 0 && (M11348K2 instanceof k32)) {
                        nb5 nb5Var = ((k32) M11348K2).f17225x;
                        int i = 0;
                        M11348K2 = M11348K2;
                        kf5Var = kf5Var;
                        while (nb5Var != null) {
                            if ((nb5Var.f23503k & 16) != 0) {
                                i++;
                                kf5Var = kf5Var;
                                if (i == 1) {
                                    M11348K2 = nb5Var;
                                } else {
                                    if (kf5Var == 0) {
                                        kf5Var = new kf5(0, new nb5[16]);
                                    }
                                    if (M11348K2 != 0) {
                                        kf5Var.m6248b(M11348K2);
                                        M11348K2 = 0;
                                    }
                                    kf5Var.m6248b(nb5Var);
                                }
                            }
                            nb5Var = nb5Var.f23506n;
                            M11348K2 = M11348K2;
                            kf5Var = kf5Var;
                        }
                        if (i != 1) {
                        }
                    }
                    M11348K2 = C0823w5.m11348K(kf5Var);
                }
                if (M11348K.f23514v) {
                    kf5 kf5Var2 = this.f24065a;
                    Object[] objArr = kf5Var2.f17776i;
                    int i2 = kf5Var2.f17778k;
                    for (int i3 = 0; i3 < i2; i3++) {
                        dm5 dm5Var = (dm5) objArr[i3];
                        this.f6375f.getClass();
                        dm5Var.m2424e(h12Var, z);
                    }
                }
                if (M11348K.f23514v) {
                    ?? kf5Var3 = 0;
                    while (M11348K != 0) {
                        if (M11348K instanceof qt6) {
                            ((qt6) M11348K).mo3598F(ft6Var, gt6.f11791j, j);
                        } else if ((M11348K.f23503k & 16) != 0 && (M11348K instanceof k32)) {
                            nb5 nb5Var2 = ((k32) M11348K).f17225x;
                            int i4 = 0;
                            M11348K = M11348K;
                            kf5Var3 = kf5Var3;
                            while (nb5Var2 != null) {
                                if ((nb5Var2.f23503k & 16) != 0) {
                                    i4++;
                                    kf5Var3 = kf5Var3;
                                    if (i4 == 1) {
                                        M11348K = nb5Var2;
                                    } else {
                                        if (kf5Var3 == 0) {
                                            kf5Var3 = new kf5(0, new nb5[16]);
                                        }
                                        if (M11348K != 0) {
                                            kf5Var3.m6248b(M11348K);
                                            M11348K = 0;
                                        }
                                        kf5Var3.m6248b(nb5Var2);
                                    }
                                }
                                nb5Var2 = nb5Var2.f23506n;
                                M11348K = M11348K;
                                kf5Var3 = kf5Var3;
                            }
                            if (i4 != 1) {
                            }
                        }
                        M11348K = C0823w5.m11348K(kf5Var3);
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m2425f(long j, pe5 pe5Var) {
        tf1 tf1Var = this.f6373d;
        if (tf1Var.m10281g(j) && !pe5Var.m8397e(this)) {
            tf1Var.m10292w(j);
            this.f6374e.m10409d(j);
        }
        kf5 kf5Var = this.f24065a;
        Object[] objArr = kf5Var.f17776i;
        int i = kf5Var.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            ((dm5) objArr[i2]).m2425f(j, pe5Var);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.f6372c + ", children=" + this.f24065a + ", pointerIds=" + this.f6373d + ")";
    }
}
