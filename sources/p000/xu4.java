package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xu4 extends l36 implements nc5, aw5, u15 {

    /* JADX INFO: renamed from: A */
    public static final ui4 f40897A = new ui4((byte) 26);

    /* JADX INFO: renamed from: B */
    public static final ui4 f40898B = new ui4((byte) 27);

    /* JADX INFO: renamed from: n */
    public vu4 f40899n;

    /* JADX INFO: renamed from: o */
    public y73 f40900o;

    /* JADX INFO: renamed from: p */
    public m83 f40901p;

    /* JADX INFO: renamed from: q */
    public y73 f40902q;

    /* JADX INFO: renamed from: r */
    public n36 f40903r;

    /* JADX INFO: renamed from: s */
    public xe5 f40904s;

    /* JADX INFO: renamed from: t */
    public boolean f40905t;

    /* JADX INFO: renamed from: u */
    public xe5 f40906u;

    /* JADX INFO: renamed from: v */
    public boolean f40907v;

    /* JADX INFO: renamed from: w */
    public boolean f40908w;

    /* JADX INFO: renamed from: x */
    public final yu4 f40909x = new yu4(this, (byte) 0);

    /* JADX INFO: renamed from: y */
    public C0628qx f40910y;

    /* JADX INFO: renamed from: z */
    public xe5 f40911z;

    /* JADX INFO: renamed from: J0 */
    public static void m12318J0(im5 im5Var) {
        ue4 ue4Var;
        im5 im5Var2 = im5Var.f14788D;
        te4 te4Var = im5Var.f14787C;
        if (!z14.m12812k(im5Var2 != null ? im5Var2.f14787C : null, te4Var)) {
            te4Var.f33829O.f40198p.f29736G.m10695f();
            return;
        }
        InterfaceC0870xf interfaceC0870xfMo3186f = te4Var.f33829O.f40198p.mo3186f();
        if (interfaceC0870xfMo3186f == null || (ue4Var = ((r15) interfaceC0870xfMo3186f).f29736G) == null) {
            return;
        }
        ue4Var.m10695f();
    }

    /* JADX INFO: renamed from: A0 */
    public abstract boolean mo5147A0();

    /* JADX INFO: renamed from: B0 */
    public abstract te4 mo5149B0();

    /* JADX INFO: renamed from: C0 */
    public abstract t15 mo5151C0();

    @Override // p000.nc5
    /* JADX INFO: renamed from: D */
    public final void mo3175D(boolean z) {
        xu4 xu4VarMo5153D0 = mo5153D0();
        te4 te4VarMo5149B0 = xu4VarMo5153D0 != null ? xu4VarMo5153D0.mo5149B0() : null;
        if (z14.m12812k(te4VarMo5149B0, mo5149B0())) {
            this.f40905t = z;
            return;
        }
        if ((te4VarMo5149B0 != null ? te4VarMo5149B0.f33829O.f40186d : null) != pe4.f27189k) {
            if ((te4VarMo5149B0 != null ? te4VarMo5149B0.f33829O.f40186d : null) != pe4.f27190l) {
                return;
            }
        }
        this.f40905t = z;
    }

    /* JADX INFO: renamed from: D0 */
    public abstract xu4 mo5153D0();

    /* JADX INFO: renamed from: E0 */
    public abstract long mo5155E0();

    /* JADX INFO: renamed from: I0 */
    public final vu4 m12319I0() {
        vu4 vu4Var = this.f40899n;
        if (vu4Var != null) {
            return vu4Var;
        }
        vu4 vu4Var2 = new vu4(this);
        this.f40899n = vu4Var2;
        return vu4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M0 */
    public final void m12320M0(ye5 ye5Var) {
        te4 te4Var;
        Object[] objArr = ye5Var.f41744b;
        long[] jArr = ye5Var.f41743a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128 && (te4Var = (te4) ((hl9) objArr[(i << 3) + i3]).get()) != null) {
                        if (mo1151o0()) {
                            te4Var.m10224V(false);
                        } else {
                            te4Var.m10225X(false);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    public abstract void mo5163R0();

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:1: B:14:0x0033->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:1: B:14:0x0033->B:24:0x006a], SYNTHETIC] */
    /* JADX INFO: renamed from: T0 */
    public final void m12321T0() {
        C0628qx c0628qx = this.f40910y;
        if (c0628qx != null) {
            int i = c0628qx.f29492a;
            for (int i2 = 0; i2 < i; i2++) {
                ((lk3[]) c0628qx.f29493b)[i2] = null;
                ((float[]) c0628qx.f29494c)[i2] = Float.NaN;
                ((byte[]) c0628qx.f29495d)[i2] = 0;
            }
            c0628qx.f29492a = 0;
        }
        xe5 xe5Var = this.f40911z;
        if (xe5Var == null) {
            return;
        }
        Object[] objArr = xe5Var.f40202c;
        long[] jArr = xe5Var.f40200a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            m12320M0((ye5) objArr[(i3 << 3) + i5]);
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        xe5Var.m12110a();
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: W */
    public final int mo3179W(AbstractC0685sf abstractC0685sf) {
        int iMo6775p0;
        if (!mo5147A0() || (iMo6775p0 = mo6775p0(abstractC0685sf)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        boolean z = abstractC0685sf instanceof kj9;
        long j = this.f19047m;
        return iMo6775p0 + ((int) (z ? j >> 32 : j & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Code duplicated, block: B:65:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x015e A[LOOP:4: B:53:0x011c->B:66:0x015e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x0161 A[EDGE_INSN: B:87:0x0161->B:67:0x0161 BREAK  A[LOOP:4: B:53:0x011c->B:66:0x015e], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m0 */
    public final void m12322m0(te4 te4Var, lk3 lk3Var) {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        char c2;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        xe5 xe5Var = this.f40911z;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i5 = 8;
        if (xe5Var != null) {
            Object[] objArr = xe5Var.f40202c;
            long[] jArr3 = xe5Var.f40200a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                long j8 = 128;
                while (true) {
                    long j9 = jArr3[i6];
                    j2 = 255;
                    if ((((~j9) << c3) & j9 & j7) != j7) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j9 & 255) < j8) {
                                c2 = c3;
                                ye5 ye5Var = (ye5) objArr[(i6 << 3) + i8];
                                j5 = j7;
                                Object[] objArr2 = ye5Var.f41744b;
                                long[] jArr4 = ye5Var.f41743a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j6 = j8;
                                    int i9 = 0;
                                    int i10 = i5;
                                    while (true) {
                                        int i11 = length2;
                                        long j10 = jArr4[i9];
                                        jArr2 = jArr3;
                                        j4 = j9;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i12 = 8 - ((~(i9 - i11)) >>> 31);
                                            int i13 = 0;
                                            while (i13 < i12) {
                                                if ((j10 & 255) < j6) {
                                                    int i14 = (i9 << 3) + i13;
                                                    te4 te4Var2 = (te4) ((hl9) objArr2[i14]).get();
                                                    i3 = i13;
                                                    if (te4Var2 != null) {
                                                        boolean zM10213K = te4Var2.m10213K();
                                                        i4 = i8;
                                                        if (zM10213K) {
                                                        }
                                                    } else {
                                                        i4 = i8;
                                                    }
                                                    ye5Var.m12622m(i14);
                                                } else {
                                                    i3 = i13;
                                                    i4 = i8;
                                                }
                                                j10 >>= i10;
                                                i13 = i3 + 1;
                                                i8 = i4;
                                            }
                                            i = i8;
                                            if (i12 != i10) {
                                                break;
                                            }
                                        } else {
                                            i = i8;
                                        }
                                        length2 = i11;
                                        if (i9 == length2) {
                                            break;
                                        }
                                        i9++;
                                        jArr3 = jArr2;
                                        j9 = j4;
                                        i8 = i;
                                        i10 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j4 = j9;
                                    i = i8;
                                    j6 = j8;
                                }
                                i2 = 8;
                            } else {
                                jArr2 = jArr3;
                                j4 = j9;
                                i = i8;
                                c2 = c3;
                                j5 = j7;
                                j6 = j8;
                                i2 = i5;
                            }
                            i5 = i2;
                            j9 = j4 >> i2;
                            c3 = c2;
                            j7 = j5;
                            j8 = j6;
                            i8 = i + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                        if (i7 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c3 = c;
                    j7 = j;
                    j8 = j3;
                    jArr3 = jArr;
                    i5 = 8;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 255;
                j3 = 128;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 255;
            j3 = 128;
        }
        xe5 xe5Var2 = this.f40911z;
        if (xe5Var2 != null) {
            long[] jArr5 = xe5Var2.f40200a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i15 = 0;
                while (true) {
                    long j11 = jArr5[i15];
                    if ((((~j11) << c) & j11 & j) == j) {
                        if (i15 != length3) {
                            break;
                            break;
                        }
                        i15++;
                    } else {
                        int i16 = 8 - ((~(i15 - length3)) >>> 31);
                        for (int i17 = 0; i17 < i16; i17++) {
                            if ((j11 & j2) < j3) {
                                int i18 = (i15 << 3) + i17;
                                if (((ye5) xe5Var2.f40202c[i18]).m12616g()) {
                                    xe5Var2.m12121l(i18);
                                }
                            }
                            j11 >>= 8;
                        }
                        if (i16 != 8) {
                            break;
                        } else if (i15 != length3) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                }
            }
        }
        xe5 xe5Var3 = this.f40911z;
        if (xe5Var3 == null) {
            xe5Var3 = new xe5();
            this.f40911z = xe5Var3;
        }
        Object objM12116g = xe5Var3.m12116g(lk3Var);
        if (objM12116g == null) {
            objM12116g = new ye5();
            xe5Var3.m12122m(lk3Var, objM12116g);
        }
        ((ye5) objM12116g).m12620k(new hl9(te4Var));
    }

    @Override // p000.t14
    /* JADX INFO: renamed from: o0 */
    public boolean mo1151o0() {
        return false;
    }

    /* JADX INFO: renamed from: p0 */
    public abstract int mo6775p0(AbstractC0685sf abstractC0685sf);

    @Override // p000.u15
    /* JADX INFO: renamed from: s0 */
    public final t15 mo1152s0(int i, int i2, Map map, m41 m41Var, y73 y73Var) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            sy3.m9965b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new wu4(i, i2, map, m41Var, y73Var, this);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01b6 A[EDGE_INSN: B:114:0x01b6->B:92:0x01b6 BREAK  A[LOOP:6: B:75:0x0170->B:91:0x01b3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x01b3 A[LOOP:6: B:75:0x0170->B:91:0x01b3, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t0 */
    public final void m12323t0(n36 n36Var, long j, long j2) {
        boolean z;
        char c;
        long j3;
        long j4;
        long j5;
        te4 te4Var;
        boolean z2;
        int i;
        char c2;
        long j6;
        bw5 snapshotObserver;
        xe5 xe5Var = this.f40911z;
        C0628qx c0628qx = this.f40910y;
        if (c0628qx == null) {
            c0628qx = new C0628qx();
            this.f40910y = c0628qx;
        }
        C0628qx c0628qx2 = c0628qx;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = mo5149B0().f33853v;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null && (snapshotObserver = viewTreeObserverOnGlobalLayoutListenerC0429lj.getSnapshotObserver()) != null) {
            snapshotObserver.f3348a.m4495d(new uu4(this, j, j2, n36Var), f40897A, n36Var);
        }
        boolean zMo1151o0 = mo1151o0();
        ye5 ye5Var = (ye5) c0628qx2.f29496e;
        ye5 ye5Var2 = (ye5) c0628qx2.f29497f;
        int i2 = c0628qx2.f29492a;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = ((byte[]) c0628qx2.f29495d)[i3];
            if (b == 3) {
                lk3 lk3Var = ((lk3[]) c0628qx2.f29493b)[i3];
                lk3Var.getClass();
                ye5Var2.m12620k(lk3Var);
            } else if (b != 0 && xe5Var != null) {
                lk3 lk3Var2 = ((lk3[]) c0628qx2.f29493b)[i3];
                lk3Var2.getClass();
                ye5 ye5Var3 = (ye5) xe5Var.m12120k(lk3Var2);
                if (ye5Var3 != null) {
                    ye5Var.m12619j(ye5Var3);
                }
            }
        }
        int i4 = c0628qx2.f29492a;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = (byte[]) c0628qx2.f29495d;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                lk3[] lk3VarArr = (lk3[]) c0628qx2.f29493b;
                lk3VarArr[i6 - i5] = lk3VarArr[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = c0628qx2.f29492a;
        for (int i8 = i7 - i5; i8 < i7; i8++) {
            ((lk3[]) c0628qx2.f29493b)[i8] = null;
        }
        c0628qx2.f29492a -= i5;
        xu4 xu4VarMo5153D0 = mo5153D0();
        Object[] objArr = ye5Var2.f41744b;
        long[] jArr = ye5Var2.f41743a;
        int length = jArr.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            j4 = 128;
            int i10 = 0;
            while (true) {
                long j8 = jArr[i10];
                j5 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            lk3 lk3Var3 = (lk3) objArr[(i10 << 3) + i12];
                            j6 = j7;
                            xu4 xu4Var = xu4VarMo5153D0 == null ? this : xu4VarMo5153D0;
                            i = i9;
                            xu4 xu4Var2 = xu4Var;
                            while (true) {
                                C0628qx c0628qx3 = xu4Var2.f40910y;
                                if (c0628qx3 != null) {
                                    z2 = zMo1151o0;
                                    if (r00.m9097l((lk3[]) c0628qx3.f29493b, lk3Var3)) {
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                                z2 = zMo1151o0;
                                xu4 xu4VarMo5153D1 = xu4Var2.mo5153D0();
                                if (xu4VarMo5153D1 == null) {
                                    break;
                                }
                                xu4Var2 = xu4VarMo5153D1;
                                zMo1151o0 = z2;
                            }
                            xe5 xe5Var2 = xu4Var2.f40911z;
                            ye5 ye5Var4 = xe5Var2 != null ? (ye5) xe5Var2.m12120k(lk3Var3) : null;
                            if (ye5Var4 != null) {
                                xu4Var.m12320M0(ye5Var4);
                            }
                        } else {
                            z2 = zMo1151o0;
                            i = i9;
                            c2 = c3;
                            j6 = j7;
                        }
                        j8 >>= i;
                        i12++;
                        c3 = c2;
                        j7 = j6;
                        i9 = i;
                        zMo1151o0 = z2;
                    }
                    z = zMo1151o0;
                    c = c3;
                    j3 = j7;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    z = zMo1151o0;
                    c = c3;
                    j3 = j7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j7 = j3;
                zMo1151o0 = z;
                i9 = 8;
            }
        } else {
            z = zMo1151o0;
            c = 7;
            j3 = -9187201950435737472L;
            j4 = 128;
            j5 = 255;
        }
        ye5Var2.m12611b();
        Object[] objArr2 = ye5Var.f41744b;
        long[] jArr2 = ye5Var.f41743a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j9 = jArr2[i13];
                if ((((~j9) << c) & j9 & j3) == j3) {
                    if (i13 != length2) {
                        break;
                        break;
                    }
                    i13++;
                } else {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j9 & j5) < j4 && (te4Var = (te4) ((hl9) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (z) {
                                te4Var.m10224V(false);
                            } else {
                                te4Var.m10225X(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    } else if (i13 != length2) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
        }
        ye5Var.m12611b();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x011b  */
    /* JADX WARN: Code duplicated, block: B:64:0x011f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0126  */
    /* JADX WARN: Code duplicated, block: B:68:0x012e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0131  */
    /* JADX INFO: renamed from: v0 */
    public final void m12324v0(t15 t15Var) {
        long j;
        char c;
        long j2;
        long j3;
        vu4 vu4Var;
        xe5 xe5Var;
        long[] jArr;
        Object[] objArr;
        int i;
        long[] jArr2;
        Object[] objArr2;
        int i2;
        boolean z;
        C0628qx c0628qx;
        xe5 xe5Var2;
        ye5 ye5Var;
        vu4 vu4Var2;
        long j4;
        if (this.f40908w) {
            return;
        }
        y73 y73VarMo280g = t15Var.mo280g();
        m83 m83VarMo1699f = t15Var.mo1699f();
        y73 y73VarMo1698e = t15Var.mo1698e();
        long jMo642k = 0;
        if (m83VarMo1699f == null) {
            long jM2649d0 = 9223372034707292159L;
            if (y73VarMo280g == null) {
                m12321T0();
                this.f40900o = null;
                this.f40901p = null;
                this.f40902q = null;
                vu4 vu4Var3 = this.f40899n;
                if (vu4Var3 != null) {
                    vu4Var3.f37589i = false;
                    vu4Var3.f37590j = 9223372034707292159L;
                    return;
                }
                return;
            }
            this.f40901p = null;
            this.f40902q = null;
            boolean z2 = this.f40900o != y73VarMo280g;
            if (!z2 && m12319I0().f37589i) {
                be4 be4VarMo5190x0 = mo5190x0();
                jM2649d0 = dz0.m2649d0(be4VarMo5190x0.mo643r(0L));
                jMo642k = be4VarMo5190x0.mo642k();
                z2 = (p04.m8246b(jM2649d0, m12319I0().f37590j) && x04.m11749a(jMo642k, m12319I0().f37591k)) ? false : true;
            }
            if (z2) {
                n36 n36Var = this.f40903r;
                if (n36Var != null) {
                    n36Var.f23178i = t15Var;
                } else {
                    n36Var = new n36(t15Var, this, null);
                    this.f40903r = n36Var;
                }
                m12323t0(n36Var, jM2649d0, jMo642k);
                this.f40900o = t15Var.mo280g();
                return;
            }
            return;
        }
        if (m83VarMo1699f != this.f40901p || y73VarMo1698e != this.f40902q) {
            this.f40901p = m83VarMo1699f;
            this.f40902q = y73VarMo1698e;
            m12321T0();
            return;
        }
        xe5 xe5Var3 = this.f40906u;
        long j5 = -9187201950435737472L;
        int i3 = 8;
        if (xe5Var3 != null) {
            Object[] objArr3 = xe5Var3.f40202c;
            long[] jArr3 = xe5Var3.f40200a;
            j2 = 128;
            int length = jArr3.length - 2;
            if (length >= 0) {
                c = 7;
                int i4 = 0;
                vu4Var2 = null;
                while (true) {
                    long j6 = jArr3[i4];
                    j3 = 255;
                    if ((((~j6) << 7) & j6 & j5) != j5) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j6 & 255) < 128) {
                                j4 = j5;
                                vu4 vu4Var4 = (vu4) objArr3[(i4 << 3) + i6];
                                if (vu4Var4.f37589i) {
                                    vu4Var2 = vu4Var4;
                                }
                            } else {
                                j4 = j5;
                            }
                            j6 >>= 8;
                            i6++;
                            j5 = j4;
                        }
                        j = j5;
                        if (i5 != 8) {
                            break;
                        }
                    } else {
                        j = j5;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    j5 = j;
                }
            } else {
                j = -9187201950435737472L;
                c = 7;
                j3 = 255;
                vu4Var2 = null;
            }
            vu4Var = vu4Var2;
        } else {
            j = -9187201950435737472L;
            c = 7;
            j2 = 128;
            j3 = 255;
            vu4Var = null;
        }
        if (vu4Var == null) {
            return;
        }
        be4 be4VarMo5190x1 = mo5190x0();
        long jM2649d1 = dz0.m2649d0(be4VarMo5190x1.mo643r(0L));
        long jMo642k2 = be4VarMo5190x1.mo642k();
        if ((p04.m8246b(jM2649d1, vu4Var.f37590j) && x04.m11749a(jMo642k2, vu4Var.f37591k)) || (xe5Var = this.f40906u) == null) {
            return;
        }
        Object[] objArr4 = xe5Var.f40201b;
        Object[] objArr5 = xe5Var.f40202c;
        long[] jArr4 = xe5Var.f40200a;
        int length2 = jArr4.length - 2;
        if (length2 < 0) {
            return;
        }
        int i7 = 0;
        while (true) {
            long j7 = jArr4[i7];
            int i8 = length2;
            if ((((~j7) << c) & j7 & j) != j) {
                int i9 = 8 - ((~(i7 - i8)) >>> 31);
                int i10 = 0;
                while (i10 < i9) {
                    if ((j7 & j3) < j2) {
                        int i11 = (i7 << 3) + i10;
                        Object obj = objArr4[i11];
                        vu4 vu4Var5 = (vu4) objArr5[i11];
                        i2 = i3;
                        lk3 lk3Var = (lk3) obj;
                        jArr2 = jArr4;
                        if (vu4Var5.f37589i) {
                            objArr2 = objArr4;
                            z = (x04.m11749a(vu4Var5.f37591k, jMo642k2) && p04.m8246b(vu4Var5.f37590j, jM2649d1)) ? false : true;
                            vu4Var5.f37591k = jMo642k2;
                            vu4Var5.f37590j = jM2649d1;
                            vu4Var5.f37589i = false;
                            if (!z) {
                                c0628qx = this.f40910y;
                                if (c0628qx != null) {
                                    c0628qx.m9012e(lk3Var);
                                }
                                xe5Var2 = this.f40911z;
                                if (xe5Var2 != null) {
                                    ye5Var = (ye5) xe5Var2.m12116g(lk3Var);
                                } else {
                                    ye5Var = null;
                                }
                                if (ye5Var != null) {
                                    m12320M0(ye5Var);
                                    ye5Var.m12611b();
                                }
                            }
                        } else {
                            objArr2 = objArr4;
                        }
                        vu4Var5.f37591k = jMo642k2;
                        vu4Var5.f37590j = jM2649d1;
                        vu4Var5.f37589i = false;
                        if (!z) {
                            c0628qx = this.f40910y;
                            if (c0628qx != null) {
                                c0628qx.m9012e(lk3Var);
                            }
                            xe5Var2 = this.f40911z;
                            if (xe5Var2 != null) {
                                ye5Var = (ye5) xe5Var2.m12116g(lk3Var);
                            } else {
                                ye5Var = null;
                            }
                            if (ye5Var != null) {
                                m12320M0(ye5Var);
                                ye5Var.m12611b();
                            }
                        }
                    } else {
                        jArr2 = jArr4;
                        objArr2 = objArr4;
                        i2 = i3;
                    }
                    j7 >>= i2;
                    i10++;
                    objArr4 = objArr2;
                    i3 = i2;
                    jArr4 = jArr2;
                }
                jArr = jArr4;
                objArr = objArr4;
                i = i3;
                if (i9 != i) {
                    return;
                }
            } else {
                jArr = jArr4;
                objArr = objArr4;
                i = i3;
            }
            length2 = i8;
            if (i7 == length2) {
                return;
            }
            i7++;
            i3 = i;
            objArr4 = objArr;
            jArr4 = jArr;
        }
    }

    /* JADX INFO: renamed from: w0 */
    public abstract xu4 mo5188w0();

    /* JADX INFO: renamed from: x0 */
    public abstract be4 mo5190x0();

    /* JADX INFO: renamed from: z */
    public boolean mo669z() {
        return mo5149B0().m10213K();
    }
}
