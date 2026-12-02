package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ao7 implements e42, ij1 {

    /* JADX INFO: renamed from: i */
    public float f1410i;

    /* JADX INFO: renamed from: j */
    public hm8 f1411j;

    /* JADX INFO: renamed from: k */
    public im8 f1412k;

    /* JADX INFO: renamed from: l */
    public im8 f1413l;

    /* JADX INFO: renamed from: m */
    public im8 f1414m;

    /* JADX INFO: renamed from: n */
    public im8 f1415n;

    /* JADX INFO: renamed from: o */
    public ep3 f1416o;

    /* JADX WARN: Code duplicated, block: B:116:0x00dd A[EDGE_INSN: B:116:0x00dd->B:50:0x00dd BREAK  A[LOOP:0: B:28:0x0078->B:48:0x00d4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d4 A[Catch: all -> 0x017c, LOOP:0: B:28:0x0078->B:48:0x00d4, LOOP_END, TryCatch #2 {all -> 0x017c, blocks: (B:36:0x00a9, B:44:0x00c9, B:42:0x00c2, B:55:0x00e7, B:60:0x00fc, B:63:0x010a, B:65:0x0112, B:70:0x0129, B:66:0x0117, B:69:0x0128, B:68:0x0120, B:73:0x0133, B:48:0x00d4), top: B:111:0x00a9 }] */
    /* JADX INFO: renamed from: a */
    public final void m521a() throws Throwable {
        boolean z;
        im8 im8Var;
        im8 im8Var2;
        Object obj;
        char c;
        long j;
        boolean z2;
        long j2;
        hm8 hm8Var = this.f1411j;
        hm8Var.getClass();
        this.f1411j = null;
        ep3 ep3Var = this.f1416o;
        if (ep3Var == null) {
            return;
        }
        synchronized (ep3Var.f8166j) {
            z = ((ce5) ep3Var.f8167k).f23085e == 0;
        }
        if (z || (im8Var = this.f1412k) == null || (im8Var2 = this.f1413l) == null) {
            return;
        }
        int iM5764h = jm8.m5764h(0, 0L);
        long jM5765i = jm8.m5765i(0, 0L);
        int iM5199f = im8Var2.m5199f(iM5764h, im8Var);
        long jM5200g = im8Var2.m5200g(im8Var, jM5765i);
        if (jM5200g == 0 && iM5199f == 0) {
            return;
        }
        ep3 ep3Var2 = this.f1416o;
        if (ep3Var2 == null) {
            ep3Var2 = new ep3((byte) 28);
            this.f1416o = ep3Var2;
        }
        long jM5764h = ((-257698037761L) & jM5200g) | (((long) jm8.m5764h(iM5199f, jM5200g)) << 50);
        long j3 = jM5765i | (((long) iM5764h) << 50);
        Object obj2 = ep3Var2.f8166j;
        synchronized (obj2) {
            try {
                ce5 ce5Var = (ce5) ep3Var2.f8167k;
                int[] iArr = ce5Var.f23082b;
                Object[] objArr = ce5Var.f23083c;
                long[] jArr = ce5Var.f23081a;
                int length = jArr.length - 2;
                ep3 ep3Var3 = ep3Var2;
                if (length >= 0) {
                    c = '2';
                    int i = 0;
                    while (true) {
                        long j4 = jArr[i];
                        obj = obj2;
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((j4 & 255) < 128) {
                                    int i4 = (i << 3) + i3;
                                    try {
                                        int i5 = iArr[i4];
                                        am8 am8Var = (am8) objArr[i4];
                                        j2 = j4;
                                        int iOrdinal = am8Var.f1079c.ordinal();
                                        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                                            am8Var.f1079c = bm8.f2947i;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        throw th;
                                    }
                                } else {
                                    j2 = j4;
                                }
                                j4 = j2 >> 8;
                            }
                            if (i2 != 8) {
                                break;
                            }
                            if (i != length) {
                                break;
                            }
                            i++;
                            obj2 = obj;
                        } else if (i != length) {
                            break;
                            break;
                        } else {
                            i++;
                            obj2 = obj;
                        }
                    }
                } else {
                    obj = obj2;
                    c = '2';
                }
                if (j3 != 0) {
                    j = 0;
                    while (j3 != 0) {
                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                        tf8 tf8Var = bo7.f3045a;
                        long j5 = 1 << iNumberOfTrailingZeros;
                        boolean z3 = (jM5764h & j5) != 0;
                        ep3 ep3Var4 = ep3Var3;
                        ce5 ce5Var2 = (ce5) ep3Var4.f8167k;
                        am8 am8Var2 = (am8) ce5Var2.m7396b(iNumberOfTrailingZeros);
                        if (am8Var2 != null) {
                            if (z3 || !z14.m12812k(am8Var2.f1077a, tf8Var)) {
                                am8Var2.f1077a = tf8Var;
                                am8Var2.f1079c = bm8.f2949k;
                            } else {
                                am8Var2.f1079c = bm8.f2948j;
                            }
                            j3 ^= j5;
                            ep3Var3 = ep3Var4;
                        } else if (z3) {
                            ce5Var2.m1685i(iNumberOfTrailingZeros, new am8(ep3Var4, tf8Var));
                        }
                        j |= j5;
                        j3 ^= j5;
                        ep3Var3 = ep3Var4;
                    }
                } else {
                    j = 0;
                }
                ep3 ep3Var5 = ep3Var3;
                ep3Var5.m3107U(hm8Var);
                if (j != 0) {
                    im8 im8Var3 = this.f1415n;
                    if (im8Var3 == null) {
                        im8Var3 = new im8();
                        this.f1415n = im8Var3;
                    }
                    long j6 = 2251799813685247L & j;
                    int i6 = (int) (j >> c);
                    long jM5765i2 = jm8.m5765i(i6, j6);
                    int iM5764h2 = jm8.m5764h(i6, j6);
                    im8Var2.m5198e(im8Var3, jM5765i2, iM5764h2);
                    im8 im8Var4 = this.f1414m;
                    if (im8Var4 != null) {
                        im8Var4.m5198e(im8Var3, jM5765i2, iM5764h2);
                    }
                    this.f1414m = null;
                }
                synchronized (ep3Var5.f8166j) {
                    z2 = ((ce5) ep3Var5.f8167k).f23085e == 0;
                }
                if (z2) {
                    this.f1416o = null;
                }
            } catch (Throwable th2) {
                th = th2;
                obj = obj2;
            }
        }
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f1410i;
    }

    /* JADX INFO: renamed from: c */
    public final int m522c() {
        int i;
        ep3 ep3Var = this.f1416o;
        int i2 = 0;
        if (ep3Var == null) {
            return 0;
        }
        ce5 ce5Var = (ce5) ep3Var.f8167k;
        int[] iArr = ce5Var.f23082b;
        Object[] objArr = ce5Var.f23083c;
        long[] jArr = ce5Var.f23081a;
        int length = jArr.length - 2;
        long j = 0;
        if (length < 0) {
            i = i2;
            break;
        }
        int i3 = 0;
        i = 0;
        while (true) {
            long j2 = jArr[i3];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j2) < 128) {
                        int i6 = (i3 << 3) + i5;
                        int i7 = iArr[i6];
                        if (i7 < 50) {
                            j |= 1 << ((byte) i7);
                        } else {
                            i |= 1 << (i7 - 50);
                        }
                    }
                    j2 >>= 8;
                }
                if (i4 != 8) {
                    break;
                }
            }
            if (i3 == length) {
                i2 = i;
                i = i2;
                break;
            }
            i3++;
        }
        return jm8.m5761e(i) | jm8.m5763g(j);
    }

    /* JADX INFO: renamed from: d */
    public final void m523d(int i, im8 im8Var) {
        boolean z;
        im8 im8Var2 = this.f1412k;
        if (im8Var2 == null) {
            im8Var2 = jm8.f16456n;
        }
        im8 im8Var3 = im8Var2;
        im8Var3.m5197d(im8Var);
        ep3 ep3Var = this.f1416o;
        if (ep3Var != null) {
            im8 im8Var4 = this.f1415n;
            if (im8Var4 == null && (im8Var4 = this.f1413l) == null) {
                return;
            }
            im8 im8Var5 = im8Var4;
            synchronized (ep3Var.f8166j) {
                z = ((ce5) ep3Var.f8167k).f23085e == 0;
            }
            if (z) {
                this.f1415n = null;
                this.f1416o = null;
                return;
            }
            int i2 = i & 1;
            int i3 = i & 8;
            int i4 = i & 2;
            int i5 = i & 4;
            int i6 = i & 32;
            int i7 = i & 16;
            long j = (i2 != 0 ? jm8.f16444b : 0L) | (i3 != 0 ? jm8.f16445c : 0L) | (i4 != 0 ? jm8.f16446d : 0L) | (i5 != 0 ? jm8.f16447e : 0L) | (i6 != 0 ? jm8.f16448f : 0L) | (i7 != 0 ? jm8.f16449g : 0L);
            int i8 = (i2 != 0 ? jm8.f16450h : 0) | (i3 != 0 ? jm8.f16451i : 0) | (i4 != 0 ? jm8.f16452j : 0) | (i5 != 0 ? jm8.f16453k : 0) | (i6 != 0 ? jm8.f16454l : 0);
            int i9 = i7 != 0 ? jm8.f16455m : 0;
            long jM3101O = ep3Var.m3101O();
            int i10 = (int) (jM3101O >> 50);
            long jM5765i = jm8.m5765i(i10, 2251799813685247L & jM3101O) & j;
            int iM5764h = jm8.m5764h(i10, jM5765i) & (i8 | i9);
            if (jM5765i == 0 && iM5764h == 0) {
                return;
            }
            jm8.m5757a(im8Var5, im8Var3, ep3Var, jM5765i, iM5764h, im8Var);
        }
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return 1.0f;
    }

    @Override // p000.ij1
    /* JADX INFO: renamed from: v0 */
    public final Object mo524v0(cb7 cb7Var) {
        hm8 hm8Var = this.f1411j;
        hm8Var.getClass();
        return z14.m12822v(hm8Var, cb7Var);
    }
}
