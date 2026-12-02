package p000;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hj1 implements bj1 {

    /* JADX INFO: renamed from: A */
    public int f12868A;

    /* JADX INFO: renamed from: B */
    public final jl9 f12869B;

    /* JADX INFO: renamed from: C */
    public final xl7 f12870C;

    /* JADX INFO: renamed from: D */
    public final k93 f12871D;

    /* JADX INFO: renamed from: E */
    public byte f12872E;

    /* JADX INFO: renamed from: i */
    public final cj1 f12873i;

    /* JADX INFO: renamed from: j */
    public final lb9 f12874j;

    /* JADX INFO: renamed from: k */
    public final AtomicReference f12875k = new AtomicReference(null);

    /* JADX INFO: renamed from: l */
    public final Object f12876l = new Object();

    /* JADX INFO: renamed from: m */
    public final af5 f12877m;

    /* JADX INFO: renamed from: n */
    public final gc8 f12878n;

    /* JADX INFO: renamed from: o */
    public final xe5 f12879o;

    /* JADX INFO: renamed from: p */
    public final ye5 f12880p;

    /* JADX INFO: renamed from: q */
    public final ye5 f12881q;

    /* JADX INFO: renamed from: r */
    public final xe5 f12882r;

    /* JADX INFO: renamed from: s */
    public final q71 f12883s;

    /* JADX INFO: renamed from: t */
    public final q71 f12884t;

    /* JADX INFO: renamed from: u */
    public final xe5 f12885u;

    /* JADX INFO: renamed from: v */
    public xe5 f12886v;

    /* JADX INFO: renamed from: w */
    public boolean f12887w;

    /* JADX INFO: renamed from: x */
    public t98 f12888x;

    /* JADX INFO: renamed from: y */
    public e06 f12889y;

    /* JADX INFO: renamed from: z */
    public hj1 f12890z;

    public hj1(cj1 cj1Var, lb9 lb9Var) {
        this.f12873i = cj1Var;
        this.f12874j = lb9Var;
        af5 af5Var = new af5(new ye5());
        this.f12877m = af5Var;
        gc8 gc8Var = new gc8();
        if (cj1Var.mo1751d()) {
            gc8Var.f10872s = new ce5();
        }
        if (cj1Var.mo1753f()) {
            gc8Var.m4013c();
        }
        this.f12878n = gc8Var;
        this.f12879o = i15.m4839i();
        this.f12880p = new ye5();
        this.f12881q = new ye5();
        this.f12882r = i15.m4839i();
        q71 q71Var = new q71();
        this.f12883s = q71Var;
        q71 q71Var2 = new q71();
        this.f12884t = q71Var2;
        this.f12885u = i15.m4839i();
        this.f12886v = i15.m4839i();
        jl9 jl9Var = new jl9(cj1Var, (byte) 5);
        this.f12869B = jl9Var;
        this.f12870C = new xl7();
        k93 k93Var = new k93(lb9Var, cj1Var, ic8.m4969a(gc8Var), af5Var, q71Var, q71Var2, jl9Var, this);
        cj1Var.mo1763p(k93Var);
        this.f12871D = k93Var;
    }

    /* JADX INFO: renamed from: A */
    public final void m4540A(m83 m83Var) {
        boolean zM4549i = m4549i();
        m4557q();
        cj1 cj1Var = this.f12873i;
        if (!zM4549i) {
            cj1Var.mo1748a(this, m83Var);
            return;
        }
        k93 k93Var = this.f12871D;
        k93Var.f17497z = 0;
        k93Var.f17496y = true;
        cj1Var.mo1748a(this, m83Var);
        if (k93Var.f17456F || k93Var.f17497z != 0) {
            yu6.m12719a("Cannot disable reuse from root if it was caused by other groups");
        }
        k93Var.f17497z = -1;
        k93Var.f17496y = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m4541a() {
        this.f12875k.set(null);
        this.f12883s.f28453G.m10806K();
        this.f12884t.f28453G.m10806K();
        af5 af5Var = this.f12877m;
        if (af5Var.f700i.m12616g()) {
            return;
        }
        xl7 xl7Var = this.f12870C;
        try {
            xl7Var.m12238g(af5Var, this.f12871D.m6037C());
            xl7Var.m12234b();
        } finally {
            xl7Var.m12233a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4542b(Object obj, boolean z) {
        Object objM12116g = this.f12879o.m12116g(obj);
        if (objM12116g == null) {
            return;
        }
        boolean z2 = objM12116g instanceof ye5;
        o24 o24Var = o24.f24728i;
        ye5 ye5Var = this.f12880p;
        ye5 ye5Var2 = this.f12881q;
        xe5 xe5Var = this.f12885u;
        if (!z2) {
            hj7 hj7Var = (hj7) objM12116g;
            if (i15.m4852v(xe5Var, obj, hj7Var) || hj7Var.m4575b(obj) == o24Var) {
                return;
            }
            if (hj7Var.f12923g == null || z) {
                ye5Var.m12610a(hj7Var);
                return;
            } else {
                ye5Var2.m12610a(hj7Var);
                return;
            }
        }
        ye5 ye5Var3 = (ye5) objM12116g;
        Object[] objArr = ye5Var3.f41744b;
        long[] jArr = ye5Var3.f41743a;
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
                    if ((255 & j) < 128) {
                        hj7 hj7Var2 = (hj7) objArr[(i << 3) + i3];
                        if (!i15.m4852v(xe5Var, obj, hj7Var2) && hj7Var2.m4575b(obj) != o24Var) {
                            if (hj7Var2.f12923g == null || z) {
                                ye5Var.m12610a(hj7Var2);
                            } else {
                                ye5Var2.m12610a(hj7Var2);
                            }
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

    /* JADX WARN: Code duplicated, block: B:219:0x0122 A[EDGE_INSN: B:219:0x0122->B:214:0x0122 BREAK  A[LOOP:13: B:63:0x0150->B:74:0x0184], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0184 A[LOOP:13: B:63:0x0150->B:74:0x0184, LOOP_END] */
    /* JADX INFO: renamed from: c */
    public final void m4543c(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean zM12612c;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean zM12616g;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c2;
        long j8;
        int i;
        int i2;
        boolean z2 = set instanceof ix7;
        xe5 xe5Var = this.f12882r;
        Object obj = null;
        int i3 = 8;
        if (z2) {
            ye5 ye5Var = ((ix7) set).f15347i;
            Object[] objArr = ye5Var.f41744b;
            long[] jArr9 = ye5Var.f41743a;
            int length = jArr9.length - 2;
            if (length >= 0) {
                int i4 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr9[i4];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i4 << 3) + i6];
                                c2 = c3;
                                if (obj2 instanceof hj7) {
                                    ((hj7) obj2).m4575b(obj);
                                } else {
                                    m4542b(obj2, z);
                                    Object objM12116g = xe5Var.m12116g(obj2);
                                    if (objM12116g != null) {
                                        if (objM12116g instanceof ye5) {
                                            ye5 ye5Var2 = (ye5) objM12116g;
                                            Object[] objArr2 = ye5Var2.f41744b;
                                            long[] jArr10 = ye5Var2.f41743a;
                                            int length2 = jArr10.length - 2;
                                            if (length2 >= 0) {
                                                int i7 = i3;
                                                i = length;
                                                int i8 = 0;
                                                while (true) {
                                                    long j10 = jArr10[i8];
                                                    j8 = j9;
                                                    long[] jArr11 = jArr10;
                                                    if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                                        int i10 = 0;
                                                        while (i10 < i9) {
                                                            if ((j10 & 255) < 128) {
                                                                m4542b((q42) objArr2[(i8 << 3) + i10], z);
                                                            }
                                                            j10 >>= i7;
                                                            i10++;
                                                            jArr9 = jArr9;
                                                        }
                                                        jArr8 = jArr9;
                                                        if (i9 != i7) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr8 = jArr9;
                                                    }
                                                    if (i8 == length2) {
                                                        break;
                                                    }
                                                    i8++;
                                                    jArr10 = jArr11;
                                                    j9 = j8;
                                                    jArr9 = jArr8;
                                                    i7 = 8;
                                                }
                                            }
                                        } else {
                                            jArr8 = jArr9;
                                            j8 = j9;
                                            i = length;
                                            m4542b((q42) objM12116g, z);
                                        }
                                    }
                                    i2 = 8;
                                }
                                jArr8 = jArr9;
                                j8 = j9;
                                i = length;
                                i2 = 8;
                            } else {
                                jArr8 = jArr9;
                                c2 = c3;
                                j8 = j9;
                                i = length;
                                i2 = i3;
                            }
                            j9 = j8 >> i2;
                            i6++;
                            length = i;
                            i3 = i2;
                            c3 = c2;
                            jArr9 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr9;
                        c = c3;
                        int i11 = length;
                        if (i5 != i3) {
                            break;
                        } else {
                            length = i11;
                        }
                    } else {
                        jArr7 = jArr9;
                        c = 7;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr9 = jArr7;
                    obj = null;
                    i3 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof hj7) {
                    ((hj7) obj3).m4575b(null);
                } else {
                    m4542b(obj3, z);
                    Object objM12116g2 = xe5Var.m12116g(obj3);
                    if (objM12116g2 != null) {
                        if (objM12116g2 instanceof ye5) {
                            ye5 ye5Var3 = (ye5) objM12116g2;
                            Object[] objArr3 = ye5Var3.f41744b;
                            long[] jArr12 = ye5Var3.f41743a;
                            int length3 = jArr12.length - 2;
                            if (length3 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j11 = jArr12[i12];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length3) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length3)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j11 & 255) < 128) {
                                                m4542b((q42) objArr3[(i12 << 3) + i14], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        } else if (i12 != length3) {
                                            break;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            }
                        } else {
                            m4542b((q42) objM12116g2, z);
                        }
                    }
                }
            }
        }
        xe5 xe5Var2 = this.f12879o;
        ye5 ye5Var4 = this.f12880p;
        if (z) {
            ye5 ye5Var5 = this.f12881q;
            if (ye5Var5.m12617h()) {
                long[] jArr13 = xe5Var2.f40200a;
                int length4 = jArr13.length - 2;
                if (length4 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr13[i15];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i16 = 8 - ((~(i15 - length4)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & j2) < j) {
                                    int i18 = (i15 << 3) + i17;
                                    Object obj4 = xe5Var2.f40201b[i18];
                                    Object obj5 = xe5Var2.f40202c[i18];
                                    if (obj5 instanceof ye5) {
                                        ye5 ye5Var6 = (ye5) obj5;
                                        Object[] objArr4 = ye5Var6.f41744b;
                                        long[] jArr14 = ye5Var6.f41743a;
                                        int length5 = jArr14.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i19 = 0;
                                            while (true) {
                                                long j13 = jArr14[i19];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr15 = jArr14;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                    int i21 = 0;
                                                    while (i21 < i20) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr13;
                                                            int i22 = (i19 << 3) + i21;
                                                            j7 = j13;
                                                            hj7 hj7Var = (hj7) objArr5[i22];
                                                            if (ye5Var5.m12612c(hj7Var) || ye5Var4.m12612c(hj7Var)) {
                                                                ye5Var6.m12622m(i22);
                                                            }
                                                        } else {
                                                            jArr6 = jArr13;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        i21++;
                                                        jArr13 = jArr6;
                                                    }
                                                    jArr5 = jArr13;
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr13;
                                                }
                                                if (i19 == length5) {
                                                    break;
                                                }
                                                i19++;
                                                objArr4 = objArr5;
                                                jArr14 = jArr15;
                                                jArr13 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr13;
                                            j6 = j12;
                                        }
                                        zM12616g = ye5Var6.m12616g();
                                    } else {
                                        jArr5 = jArr13;
                                        j6 = j12;
                                        obj5.getClass();
                                        hj7 hj7Var2 = (hj7) obj5;
                                        zM12616g = ye5Var5.m12612c(hj7Var2) || ye5Var4.m12612c(hj7Var2);
                                    }
                                    if (zM12616g) {
                                        xe5Var2.m12121l(i18);
                                    }
                                } else {
                                    jArr5 = jArr13;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i17++;
                                jArr13 = jArr5;
                            }
                            jArr4 = jArr13;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr13;
                        }
                        if (i15 == length4) {
                            break;
                        }
                        i15++;
                        jArr13 = jArr4;
                    }
                }
                ye5Var5.m12611b();
                m4548h();
                return;
            }
        }
        if (ye5Var4.m12617h()) {
            long[] jArr16 = xe5Var2.f40200a;
            int length6 = jArr16.length - 2;
            if (length6 >= 0) {
                int i23 = 0;
                while (true) {
                    long j14 = jArr16[i23];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i24 = 8 - ((~(i23 - length6)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & j2) < j) {
                                int i26 = (i23 << 3) + i25;
                                Object obj6 = xe5Var2.f40201b[i26];
                                Object obj7 = xe5Var2.f40202c[i26];
                                if (obj7 instanceof ye5) {
                                    ye5 ye5Var7 = (ye5) obj7;
                                    Object[] objArr6 = ye5Var7.f41744b;
                                    long[] jArr17 = ye5Var7.f41743a;
                                    int length7 = jArr17.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i27 = 0;
                                        while (true) {
                                            long j15 = jArr17[i27];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr18 = jArr17;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i28 = 8 - ((~(i27 - length7)) >>> 31);
                                                int i29 = 0;
                                                while (i29 < i28) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr16;
                                                        int i30 = (i27 << 3) + i29;
                                                        j5 = j15;
                                                        if (ye5Var4.m12612c((hj7) objArr7[i30])) {
                                                            ye5Var7.m12622m(i30);
                                                        }
                                                    } else {
                                                        jArr3 = jArr16;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i29++;
                                                    jArr16 = jArr3;
                                                }
                                                jArr2 = jArr16;
                                                if (i28 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr16;
                                            }
                                            if (i27 == length7) {
                                                break;
                                            }
                                            i27++;
                                            objArr6 = objArr7;
                                            jArr17 = jArr18;
                                            jArr16 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr16;
                                        j4 = j14;
                                    }
                                    zM12612c = ye5Var7.m12616g();
                                } else {
                                    jArr2 = jArr16;
                                    j4 = j14;
                                    obj7.getClass();
                                    zM12612c = ye5Var4.m12612c((hj7) obj7);
                                }
                                if (zM12612c) {
                                    xe5Var2.m12121l(i26);
                                }
                            } else {
                                jArr2 = jArr16;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i25++;
                            jArr16 = jArr2;
                        }
                        jArr = jArr16;
                        if (i24 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr16;
                    }
                    if (i23 == length6) {
                        break;
                    }
                    i23++;
                    jArr16 = jArr;
                }
            }
            m4548h();
            ye5Var4.m12611b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4544d() {
        synchronized (this.f12876l) {
            try {
                m4545e(this.f12883s);
                m4555o();
            } catch (Throwable th) {
                try {
                    if (!this.f12877m.f700i.m12616g()) {
                        xl7 xl7Var = this.f12870C;
                        try {
                            xl7Var.m12238g(this.f12877m, this.f12871D.m6037C());
                            xl7Var.m12234b();
                        } finally {
                            xl7Var.m12233a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    m4541a();
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0127 A[EDGE_INSN: B:148:0x0127->B:70:0x0127 BREAK  A[LOOP:2: B:129:0x00dd->B:68:0x011d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x011d A[Catch: all -> 0x0186, LOOP:2: B:129:0x00dd->B:68:0x011d, LOOP_END, TryCatch #2 {all -> 0x0186, blocks: (B:54:0x00dd, B:56:0x00ec, B:58:0x00f6, B:60:0x00fc, B:62:0x010c, B:64:0x0112, B:70:0x0127, B:76:0x0144, B:79:0x0157, B:68:0x011d, B:71:0x012c, B:85:0x0174, B:87:0x017f), top: B:129:0x00dd }] */
    /* JADX INFO: renamed from: e */
    public final void m4545e(q71 q71Var) throws Throwable {
        xl7 xl7Var;
        long[] jArr;
        int i;
        long[] jArr2;
        xl7 xl7Var2;
        long j;
        char c;
        long j2;
        int i2;
        boolean zM12616g;
        long j3;
        q71 q71Var2 = this.f12884t;
        k93 k93Var = this.f12871D;
        fj1 fj1VarM6037C = k93Var.m6037C();
        xl7 xl7Var3 = this.f12870C;
        xl7Var3.m12238g(this.f12877m, fj1VarM6037C);
        try {
            try {
                if (q71Var.f28453G.m10808M()) {
                    try {
                        if (q71Var2.f28453G.m10808M() && this.f12889y == null) {
                            xl7Var3.m12234b();
                        }
                        return;
                    } finally {
                        xl7Var3.m12233a();
                    }
                }
                e06 e06Var = this.f12889y;
                InterfaceC0445lz interfaceC0445lz = e06Var != null ? e06Var.f6983l : this.f12874j;
                try {
                    Trace.beginSection(interfaceC0445lz.equals(e06Var != null ? e06Var.f6983l : null) ? "Compose:recordChanges" : "Compose:applyChanges");
                    try {
                        e06 e06Var2 = this.f12889y;
                        xl7 xl7Var4 = e06Var2 != null ? e06Var2.f6982k : xl7Var3;
                        gc8 gc8Var = this.f12878n;
                        fj1 fj1VarM6037C2 = k93Var.m6037C();
                        jc8 jc8VarM4015g = ic8.m4969a(gc8Var).m4015g();
                        int i3 = 0;
                        try {
                            q71Var.m8665r0(interfaceC0445lz, jc8VarM4015g, xl7Var4, fj1VarM6037C2);
                            jc8VarM4015g.m5587e(true);
                            interfaceC0445lz.mo6724q();
                            Trace.endSection();
                            xl7Var3.m12235c();
                            xl7Var3.m12236d();
                            if (this.f12887w) {
                                Trace.beginSection("Compose:unobserve");
                                try {
                                    this.f12887w = false;
                                    xe5 xe5Var = this.f12879o;
                                    long[] jArr3 = xe5Var.f40200a;
                                    int length = jArr3.length - 2;
                                    if (length >= 0) {
                                        int i4 = 0;
                                        while (true) {
                                            long j4 = jArr3[i4];
                                            char c2 = 7;
                                            long j5 = -9187201950435737472L;
                                            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i5 = 8;
                                                int i6 = 8 - ((~(i4 - length)) >>> 31);
                                                int i7 = i3;
                                                while (i7 < i6) {
                                                    if ((j4 & 255) < 128) {
                                                        c = c2;
                                                        int i8 = (i4 << 3) + i7;
                                                        j2 = j5;
                                                        Object obj = xe5Var.f40201b[i8];
                                                        Object obj2 = xe5Var.f40202c[i8];
                                                        if (obj2 instanceof ye5) {
                                                            ye5 ye5Var = (ye5) obj2;
                                                            Object[] objArr = ye5Var.f41744b;
                                                            long[] jArr4 = ye5Var.f41743a;
                                                            int i9 = i5;
                                                            int length2 = jArr4.length - 2;
                                                            i = i7;
                                                            jArr2 = jArr3;
                                                            xl7Var2 = xl7Var3;
                                                            if (length2 >= 0) {
                                                                int i10 = 0;
                                                                while (true) {
                                                                    try {
                                                                        long j6 = jArr4[i10];
                                                                        j = j4;
                                                                        long[] jArr5 = jArr4;
                                                                        if ((((~j6) << c) & j6 & j2) == j2) {
                                                                            if (i10 != length2) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            i10++;
                                                                            jArr4 = jArr5;
                                                                            j4 = j;
                                                                            i9 = 8;
                                                                        } else {
                                                                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                                            for (int i12 = 0; i12 < i11; i12++) {
                                                                                if ((j6 & 255) < 128) {
                                                                                    j3 = j6;
                                                                                    int i13 = (i10 << 3) + i12;
                                                                                    if (!((hj7) objArr[i13]).m4574a()) {
                                                                                        ye5Var.m12622m(i13);
                                                                                    }
                                                                                } else {
                                                                                    j3 = j6;
                                                                                }
                                                                                j6 = j3 >> i9;
                                                                            }
                                                                            if (i11 != i9) {
                                                                                break;
                                                                            }
                                                                            if (i10 != length2) {
                                                                                break;
                                                                            }
                                                                            i10++;
                                                                            jArr4 = jArr5;
                                                                            j4 = j;
                                                                            i9 = 8;
                                                                        }
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        Trace.endSection();
                                                                        throw th;
                                                                    }
                                                                }
                                                            } else {
                                                                j = j4;
                                                            }
                                                            zM12616g = ye5Var.m12616g();
                                                        } else {
                                                            i = i7;
                                                            jArr2 = jArr3;
                                                            xl7Var2 = xl7Var3;
                                                            j = j4;
                                                            obj2.getClass();
                                                            zM12616g = !((hj7) obj2).m4574a();
                                                        }
                                                        if (zM12616g) {
                                                            xe5Var.m12121l(i8);
                                                        }
                                                        i2 = 8;
                                                    } else {
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        xl7Var2 = xl7Var3;
                                                        j = j4;
                                                        c = c2;
                                                        j2 = j5;
                                                        i2 = i5;
                                                    }
                                                    j4 = j >> i2;
                                                    i7 = i + 1;
                                                    i5 = i2;
                                                    c2 = c;
                                                    j5 = j2;
                                                    xl7Var3 = xl7Var2;
                                                    jArr3 = jArr2;
                                                }
                                                jArr = jArr3;
                                                xl7Var = xl7Var3;
                                                if (i6 != i5) {
                                                    break;
                                                }
                                            } else {
                                                jArr = jArr3;
                                                xl7Var = xl7Var3;
                                            }
                                            if (i4 == length) {
                                                break;
                                            }
                                            i4++;
                                            xl7Var3 = xl7Var;
                                            jArr3 = jArr;
                                            i3 = 0;
                                        }
                                    } else {
                                        xl7Var = xl7Var3;
                                    }
                                    m4548h();
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } else {
                                xl7Var = xl7Var3;
                            }
                            if (q71Var2.f28453G.m10808M() && this.f12889y == null) {
                                xl7Var.m12234b();
                            }
                            xl7Var.m12233a();
                            return;
                        } catch (Throwable th3) {
                            try {
                                jc8VarM4015g.m5587e(false);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                Trace.endSection();
                                throw th;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
            }
            if (q71Var2.f28453G.m10808M() && this.f12889y == null) {
                xl7Var3.m12234b();
            }
        } catch (Throwable th8) {
            th = th8;
        }
        xl7Var3.m12233a();
        throw th;
    }

    /* JADX INFO: renamed from: f */
    public final void m4546f() {
        synchronized (this.f12876l) {
            try {
                q71 q71Var = this.f12884t;
                q71Var.getClass();
                if (!q71Var.f28453G.m10808M()) {
                    m4545e(this.f12884t);
                }
            } catch (Throwable th) {
                try {
                    if (!this.f12877m.f700i.m12616g()) {
                        xl7 xl7Var = this.f12870C;
                        try {
                            xl7Var.m12238g(this.f12877m, this.f12871D.m6037C());
                            xl7Var.m12234b();
                        } finally {
                            xl7Var.m12233a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    m4541a();
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4547g() {
        synchronized (this.f12876l) {
            try {
                this.f12871D.f17493v = null;
                if (!this.f12877m.f700i.m12616g()) {
                    xl7 xl7Var = this.f12870C;
                    try {
                        xl7Var.m12238g(this.f12877m, this.f12871D.m6037C());
                        xl7Var.m12234b();
                        xl7Var.m12233a();
                    } catch (Throwable th) {
                        xl7Var.m12233a();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    if (!this.f12877m.f700i.m12616g()) {
                        xl7 xl7Var2 = this.f12870C;
                        try {
                            xl7Var2.m12238g(this.f12877m, this.f12871D.m6037C());
                            xl7Var2.m12234b();
                        } finally {
                            xl7Var2.m12233a();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    m4541a();
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m4548h() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        long j4;
        char c2;
        long j5;
        long j6;
        int i3;
        boolean zM12616g;
        int i4;
        int i5;
        xe5 xe5Var = this.f12882r;
        long[] jArr3 = xe5Var.f40200a;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j9 = jArr3[i7];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i10 = (i7 << 3) + i9;
                            Object obj = xe5Var.f40201b[i10];
                            Object obj2 = xe5Var.f40202c[i10];
                            c2 = c3;
                            boolean z = obj2 instanceof ye5;
                            j5 = j8;
                            xe5 xe5Var2 = this.f12879o;
                            if (z) {
                                ye5 ye5Var = (ye5) obj2;
                                Object[] objArr = ye5Var.f41744b;
                                long[] jArr4 = ye5Var.f41743a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i11 = i6;
                                    j6 = j9;
                                    int i12 = 0;
                                    while (true) {
                                        long j10 = jArr4[i12];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j10 & j4) < 128) {
                                                    i4 = i14;
                                                    int i15 = (i12 << 3) + i4;
                                                    i5 = i9;
                                                    if (!xe5Var2.m12112c((q42) objArr[i15])) {
                                                        ye5Var.m12622m(i15);
                                                    }
                                                } else {
                                                    i4 = i14;
                                                    i5 = i9;
                                                }
                                                j10 >>= i11;
                                                i14 = i4 + 1;
                                                i9 = i5;
                                            }
                                            i2 = i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = i9;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        jArr3 = jArr2;
                                        length = i;
                                        i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    i2 = i9;
                                    j6 = j9;
                                }
                                zM12616g = ye5Var.m12616g();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j6 = j9;
                                obj2.getClass();
                                zM12616g = !xe5Var2.m12112c((q42) obj2);
                            }
                            if (zM12616g) {
                                xe5Var.m12121l(i10);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            i2 = i9;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i3 = i6;
                        }
                        j9 = j6 >> i3;
                        i9 = i2 + 1;
                        i6 = i3;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i16 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i6 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        ye5 ye5Var2 = this.f12881q;
        if (!ye5Var2.m12617h()) {
            return;
        }
        Object[] objArr2 = ye5Var2.f41744b;
        long[] jArr5 = ye5Var2.f41743a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j11 = jArr5[i17];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j11 & j) < j3) {
                        int i20 = (i17 << 3) + i19;
                        if (((hj7) objArr2[i20]).f12923g == null) {
                            ye5Var2.m12622m(i20);
                        }
                    }
                    j11 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m4549i() {
        boolean z;
        synchronized (this.f12876l) {
            z = this.f12872E == 1;
            if (z) {
                this.f12872E = (byte) 0;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: j */
    public final void m4550j(m83 m83Var) {
        try {
            synchronized (this.f12876l) {
                m4554n();
                xe5 xe5Var = this.f12886v;
                this.f12886v = i15.m4839i();
                try {
                    k93 k93Var = this.f12871D;
                    t98 t98Var = this.f12888x;
                    if (!k93Var.f17476e.f28453G.m10808M()) {
                        xi1.m12177a("Expected applyChanges() to have been called");
                    }
                    k93Var.f17466P = t98Var;
                    try {
                        k93Var.m6086n(xe5Var, m83Var);
                        k93Var.f17466P = null;
                    } catch (Throwable th) {
                        k93Var.f17466P = null;
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.f12886v = xe5Var;
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                if (!this.f12877m.f700i.m12616g()) {
                    xl7 xl7Var = this.f12870C;
                    try {
                        xl7Var.m12238g(this.f12877m, this.f12871D.m6037C());
                        xl7Var.m12234b();
                    } finally {
                        xl7Var.m12233a();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                m4541a();
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final e06 m4551k(boolean z, m83 m83Var) {
        if (this.f12889y != null) {
            yu6.m12720b("A pausable composition is in progress");
        }
        e06 e06Var = new e06(this, this.f12873i, this.f12871D, this.f12877m, m83Var, z, this.f12874j, this.f12876l);
        this.f12889y = e06Var;
        return e06Var;
    }

    /* JADX INFO: renamed from: l */
    public final void m4552l() {
        synchronized (this.f12876l) {
            if (this.f12889y != null) {
                yu6.m12720b("Deactivate is not supported while pausable composition is in progress");
            }
            boolean z = this.f12878n.f10863j == 0;
            if (!z || !this.f12877m.f700i.m12616g()) {
                Trace.beginSection("Compose:deactivate");
                try {
                    xl7 xl7Var = this.f12870C;
                    try {
                        xl7Var.m12238g(this.f12877m, this.f12871D.m6037C());
                        if (!z) {
                            gc8 gc8Var = this.f12878n;
                            xl7 xl7Var2 = this.f12870C;
                            jc8 jc8VarM4015g = gc8Var.m4015g();
                            try {
                                jc8VarM4015g.m5594m(jc8VarM4015g.f16049t, new C0090cd(xl7Var2, jc8VarM4015g, (byte) 27));
                                jc8VarM4015g.m5587e(true);
                                this.f12874j.mo6724q();
                                xl7Var.m12235c();
                            } catch (Throwable th) {
                                jc8VarM4015g.m5587e(false);
                                throw th;
                            }
                        }
                        xl7Var.m12234b();
                        xl7Var.m12233a();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        xl7Var.m12233a();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            }
            this.f12879o.m12110a();
            this.f12882r.m12110a();
            this.f12886v.m12110a();
            this.f12883s.f28453G.m10806K();
            this.f12884t.f28453G.m10806K();
            k93 k93Var = this.f12871D;
            k93Var.f17455E.clear();
            k93Var.f17490s.clear();
            k93Var.f17476e.f28453G.m10806K();
            k93Var.f17493v = null;
            this.f12872E = (byte) 1;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m4553m() {
        synchronized (this.f12876l) {
            if (this.f12871D.f17456F) {
                yu6.m12720b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
            }
            if (this.f12872E != 3) {
                this.f12872E = (byte) 3;
                q71 q71Var = this.f12871D.f17462L;
                if (q71Var != null) {
                    m4545e(q71Var);
                }
                boolean z = this.f12878n.f10863j == 0;
                if (!z || !this.f12877m.f700i.m12616g()) {
                    xl7 xl7Var = this.f12870C;
                    try {
                        xl7Var.m12238g(this.f12877m, this.f12871D.m6037C());
                        if (!z) {
                            gc8 gc8Var = this.f12878n;
                            xl7 xl7Var2 = this.f12870C;
                            jc8 jc8VarM4015g = gc8Var.m4015g();
                            try {
                                jc8VarM4015g.m5594m(jc8VarM4015g.f16049t, new C0928z(xl7Var2, (byte) 14));
                                jc8VarM4015g.m5569G();
                                jc8VarM4015g.m5587e(true);
                                this.f12874j.m6715a();
                                this.f12874j.mo6724q();
                                xl7Var.m12235c();
                            } catch (Throwable th) {
                                jc8VarM4015g.m5587e(false);
                                throw th;
                            }
                        }
                        xl7Var.m12234b();
                        xl7Var.m12233a();
                    } catch (Throwable th2) {
                        xl7Var.m12233a();
                        throw th2;
                    }
                }
                this.f12885u.m12110a();
                k93 k93Var = this.f12871D;
                k93Var.getClass();
                Trace.beginSection("Compose:Composer.dispose");
                try {
                    k93Var.f17473b.mo1768u(k93Var);
                    k93Var.f17455E.clear();
                    k93Var.f17490s.clear();
                    k93Var.f17476e.f28453G.m10806K();
                    k93Var.f17493v = null;
                    k93Var.f17472a.m6715a();
                    Trace.endSection();
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            }
        }
        this.f12873i.mo1769v(this);
    }

    /* JADX INFO: renamed from: n */
    public final void m4554n() {
        Object obj = z14.f42696f;
        AtomicReference atomicReference = this.f12875k;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                xi1.m12178b("pending composition has not been applied");
                fr2.m3617p();
                return;
            }
            if (andSet instanceof Set) {
                m4543c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                xi1.m12178b("corrupt pendingModifications drain: " + atomicReference);
                fr2.m3617p();
                return;
            }
            for (Set set : (Set[]) andSet) {
                m4543c(set, true);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m4555o() {
        AtomicReference atomicReference = this.f12875k;
        Object andSet = atomicReference.getAndSet(null);
        if (z14.m12812k(andSet, z14.f42696f)) {
            return;
        }
        if (andSet instanceof Set) {
            m4543c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                m4543c(set, false);
            }
            return;
        }
        if (andSet == null) {
            if (this.f12889y == null) {
                xi1.m12177a("calling recordModificationsOf and applyChanges concurrently is not supported");
            }
        } else {
            xi1.m12178b("corrupt pendingModifications drain: " + atomicReference);
            fr2.m3617p();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m4556p() {
        co2 co2Var = co2.f4694i;
        AtomicReference atomicReference = this.f12875k;
        Object andSet = atomicReference.getAndSet(co2Var);
        if (z14.m12812k(andSet, z14.f42696f) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            m4543c((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            xi1.m12178b("corrupt pendingModifications drain: " + atomicReference);
            fr2.m3617p();
            return;
        }
        for (Set set : (Set[]) andSet) {
            m4543c(set, false);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m4557q() {
        String str;
        byte b = this.f12872E;
        if (b != 0) {
            if (b == 1) {
                str = "The composition should be activated before setting content.";
            } else if (b != 2) {
                str = b != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            yu6.m12720b(str);
        }
        if (this.f12889y == null) {
            return;
        }
        yu6.m12720b("A pausable composition is in progress");
    }

    /* JADX INFO: renamed from: r */
    public final void m4558r(ArrayList arrayList) {
        af5 af5Var = this.f12877m;
        k93 k93Var = this.f12871D;
        if (arrayList.size() > 0) {
            ((ad5) ((ox5) arrayList.get(0)).f26456i).getClass();
            xi1.m12177a("Check failed");
        }
        try {
            k93Var.getClass();
            Trace.beginSection("Compose:insertMovableContent");
            try {
                try {
                    k93Var.m6040F(arrayList);
                    k93Var.m6076i();
                    Trace.endSection();
                } catch (Throwable th) {
                    k93Var.m6060a();
                    throw th;
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (!af5Var.f700i.m12616g()) {
                    xl7 xl7Var = this.f12870C;
                    try {
                        xl7Var.m12238g(af5Var, k93Var.m6037C());
                        xl7Var.m12234b();
                    } finally {
                        xl7Var.m12233a();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                m4541a();
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final o24 m4559s(hj7 hj7Var, Object obj) {
        hj1 hj1Var;
        int i = hj7Var.f12918b;
        if ((i & 2) != 0) {
            hj7Var.f12918b = i | 4;
        }
        e93 e93Var = hj7Var.f12919c;
        if (e93Var == null || !e93Var.m2867a()) {
            return o24.f24728i;
        }
        gc8 gc8Var = this.f12878n;
        gc8Var.getClass();
        e93 e93Var2 = hj7Var.f12919c;
        if (e93Var2 != null && gc8Var.m4016h(ld0.m6758k(e93Var2))) {
            if (hj7Var.f12920d == null) {
                return o24.f24728i;
            }
            o24 o24VarM4560t = m4560t(hj7Var, e93Var, obj);
            if (o24VarM4560t != o24.f24728i) {
                this.f12869B.m5735a();
            }
            return o24VarM4560t;
        }
        synchronized (this.f12876l) {
            hj1Var = this.f12890z;
        }
        if (hj1Var != null) {
            k93 k93Var = hj1Var.f12871D;
            if (k93Var.f17456F && k93Var.m6075h0(hj7Var, obj)) {
                return o24.f24731l;
            }
        }
        return o24.f24728i;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ba A[Catch: all -> 0x00e1, LOOP:0: B:43:0x0084->B:54:0x00ba, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:13:0x0026, B:15:0x0030, B:12:0x0021, B:21:0x0043, B:23:0x0049, B:28:0x0054, B:32:0x005a, B:33:0x0062, B:35:0x0068, B:36:0x006e, B:38:0x0074, B:40:0x0078, B:43:0x0084, B:45:0x0094, B:47:0x00a0, B:49:0x00a9, B:51:0x00b2, B:54:0x00ba, B:55:0x00bd, B:57:0x00c1), top: B:71:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c1 A[Catch: all -> 0x00e1, EDGE_INSN: B:57:0x00c1->B:58:0x00c6 BREAK  A[LOOP:0: B:43:0x0084->B:54:0x00ba], TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:13:0x0026, B:15:0x0030, B:12:0x0021, B:21:0x0043, B:23:0x0049, B:28:0x0054, B:32:0x005a, B:33:0x0062, B:35:0x0068, B:36:0x006e, B:38:0x0074, B:40:0x0078, B:43:0x0084, B:45:0x0094, B:47:0x00a0, B:49:0x00a9, B:51:0x00b2, B:54:0x00ba, B:55:0x00bd, B:57:0x00c1), top: B:71:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c1 A[SYNTHETIC] */
    /* JADX INFO: renamed from: t */
    public final o24 m4560t(hj7 hj7Var, e93 e93Var, Object obj) {
        synchronized (this.f12876l) {
            hj1 hj1Var = this.f12890z;
            hj1 hj1Var2 = null;
            if (hj1Var != null) {
                gc8 gc8Var = this.f12878n;
                int i = this.f12868A;
                if (gc8Var.f10868o) {
                    xi1.m12177a("Writer is active");
                }
                if (i < 0 || i >= gc8Var.f10863j) {
                    xi1.m12177a("Invalid group index");
                }
                e93 e93VarM6758k = ld0.m6758k(e93Var);
                if (gc8Var.m4016h(e93VarM6758k)) {
                    int i2 = gc8Var.f10862i[(i * 5) + 3] + i;
                    int i3 = e93VarM6758k.f7356a;
                    if (i > i3 || i3 >= i2) {
                        hj1Var = null;
                    }
                } else {
                    hj1Var = null;
                }
                hj1Var2 = hj1Var;
            }
            if (hj1Var2 == null) {
                k93 k93Var = this.f12871D;
                if (k93Var.f17456F && k93Var.m6075h0(hj7Var, obj)) {
                    return o24.f24731l;
                }
                if (obj != null) {
                    boolean z = obj instanceof q42;
                    xe5 xe5Var = this.f12886v;
                    if (z) {
                        Object objM12116g = xe5Var.m12116g(hj7Var);
                        if (objM12116g == null) {
                            i15.m4835e(this.f12886v, hj7Var, obj);
                            break;
                        }
                        if (objM12116g instanceof ye5) {
                            ye5 ye5Var = (ye5) objM12116g;
                            Object[] objArr = ye5Var.f41744b;
                            long[] jArr = ye5Var.f41743a;
                            int length = jArr.length - 2;
                            if (length < 0) {
                                i15.m4835e(this.f12886v, hj7Var, obj);
                                break;
                            }
                            int i4 = 0;
                            loop0: while (true) {
                                long j = jArr[i4];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                                    for (int i6 = 0; i6 < i5; i6++) {
                                        if ((255 & j) < 128 && objArr[(i4 << 3) + i6] == fv7.f10093X) {
                                            break loop0;
                                        }
                                        j >>= 8;
                                    }
                                    if (i5 == 8) {
                                        if (i4 == length) {
                                            i4++;
                                        }
                                    }
                                    i15.m4835e(this.f12886v, hj7Var, obj);
                                    break;
                                }
                                if (i4 == length) {
                                    i15.m4835e(this.f12886v, hj7Var, obj);
                                    break;
                                }
                                i4++;
                            }
                        } else if (objM12116g != fv7.f10093X) {
                            i15.m4835e(this.f12886v, hj7Var, obj);
                            break;
                        }
                    } else {
                        xe5Var.m12122m(hj7Var, fv7.f10093X);
                    }
                } else {
                    this.f12886v.m12122m(hj7Var, fv7.f10093X);
                }
            }
            if (hj1Var2 != null) {
                return hj1Var2.m4560t(hj7Var, e93Var, obj);
            }
            this.f12873i.mo1759l(this);
            return this.f12871D.f17456F ? o24.f24730k : o24.f24729j;
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m4561u(Object obj) {
        Object objM12116g = this.f12879o.m12116g(obj);
        if (objM12116g == null) {
            return;
        }
        boolean z = objM12116g instanceof ye5;
        o24 o24Var = o24.f24731l;
        xe5 xe5Var = this.f12885u;
        if (!z) {
            hj7 hj7Var = (hj7) objM12116g;
            if (hj7Var.m4575b(obj) != o24Var || (obj instanceof q42)) {
                return;
            }
            i15.m4835e(xe5Var, obj, hj7Var);
            return;
        }
        ye5 ye5Var = (ye5) objM12116g;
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
                    if ((255 & j) < 128) {
                        hj7 hj7Var2 = (hj7) objArr[(i << 3) + i3];
                        if (hj7Var2.m4575b(obj) == o24Var && !(obj instanceof q42)) {
                            i15.m4835e(xe5Var, obj, hj7Var2);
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

    /* JADX WARN: Code duplicated, block: B:19:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0051 A[LOOP:0: B:7:0x0013->B:20:0x0051, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0070 A[SYNTHETIC] */
    /* JADX INFO: renamed from: v */
    public final boolean m4562v(ix7 ix7Var) {
        xe5 xe5Var = this.f12882r;
        xe5 xe5Var2 = this.f12879o;
        if (ix7Var != null) {
            ye5 ye5Var = ix7Var.f15347i;
            Object[] objArr = ye5Var.f41744b;
            long[] jArr = ye5Var.f41743a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (xe5Var2.m12112c(obj) || xe5Var.m12112c(obj)) {
                                    return true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
            }
        } else {
            for (Object obj2 : ix7Var) {
                if (xe5Var2.m12112c(obj2) || xe5Var.m12112c(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m4563w() {
        boolean z;
        synchronized (this.f12876l) {
            try {
                e06 e06Var = this.f12889y;
                z = false;
                if (e06Var == null || (e06Var.f6979h.get() == g06.f10321m && e06Var.f6980i == fy4.m3732R())) {
                    m4554n();
                    try {
                        xe5 xe5Var = this.f12886v;
                        this.f12886v = i15.m4839i();
                        try {
                            k93 k93Var = this.f12871D;
                            t98 t98Var = this.f12888x;
                            uu5 uu5Var = k93Var.f17476e.f28453G;
                            if (!uu5Var.m10808M()) {
                                xi1.m12177a("Expected applyChanges() to have been called");
                            }
                            if (xe5Var.f40204e > 0 || !k93Var.f17490s.isEmpty()) {
                                k93Var.f17466P = t98Var;
                                try {
                                    k93Var.m6086n(xe5Var, null);
                                    k93Var.f17466P = null;
                                    z = !uu5Var.m10808M();
                                } catch (Throwable th) {
                                    k93Var.f17466P = null;
                                    throw th;
                                }
                            }
                            if (!z) {
                                m4555o();
                            }
                        } catch (Throwable th2) {
                            this.f12886v = xe5Var;
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        try {
                            if (!this.f12877m.f700i.m12616g()) {
                                xl7 xl7Var = this.f12870C;
                                try {
                                    xl7Var.m12238g(this.f12877m, this.f12871D.m6037C());
                                    xl7Var.m12234b();
                                } finally {
                                    xl7Var.m12233a();
                                }
                            }
                            throw th3;
                        } catch (Throwable th4) {
                            m4541a();
                            throw th4;
                        }
                    }
                } else {
                    AtomicReference atomicReference = e06Var.f6979h;
                    g06 g06Var = g06.f10322n;
                    g06 g06Var2 = g06.f10320l;
                    while (!atomicReference.compareAndSet(g06Var, g06Var2) && atomicReference.get() == g06Var) {
                    }
                    e06Var.f6983l.f27392i.m1122a(9);
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    public final void m4564x(ix7 ix7Var) {
        Object obj;
        while (true) {
            Object obj2 = this.f12875k.get();
            if (obj2 == null || obj2.equals(z14.f42696f)) {
                obj = ix7Var;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, ix7Var};
            } else {
                if (!(obj2 instanceof Object[])) {
                    b85.m953w(this.f12875k, "corrupt pendingModifications: ");
                    return;
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = ix7Var;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.f12875k;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.f12876l) {
                            m4555o();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[LOOP:0: B:29:0x0075->B:44:0x00c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6 A[EDGE_INSN: B:51:0x00c6->B:45:0x00c6 BREAK  A[LOOP:0: B:29:0x0075->B:44:0x00c3], SYNTHETIC] */
    /* JADX INFO: renamed from: y */
    public final void m4565y(Object obj) {
        hj7 hj7VarM6035A;
        boolean z;
        int i;
        k93 k93Var = this.f12871D;
        if (k93Var.f17451A > 0 || (hj7VarM6035A = k93Var.m6035A()) == null) {
            return;
        }
        int i2 = hj7VarM6035A.f12918b | 1;
        hj7VarM6035A.f12918b = i2;
        if ((i2 & 32) != 0) {
            z = false;
        } else {
            le5 le5Var = hj7VarM6035A.f12922f;
            if (le5Var == null) {
                le5Var = new le5();
                hj7VarM6035A.f12922f = le5Var;
            }
            int i3 = hj7VarM6035A.f12921e;
            int iM6778c = le5Var.m6778c(obj);
            if (iM6778c < 0) {
                iM6778c = ~iM6778c;
                i = -1;
            } else {
                i = le5Var.f19641c[iM6778c];
            }
            le5Var.f19640b[iM6778c] = obj;
            le5Var.f19641c[iM6778c] = i3;
            if (i == hj7VarM6035A.f12921e) {
                z = true;
            } else {
                z = false;
            }
        }
        this.f12869B.m5735a();
        if (z) {
            return;
        }
        if (obj instanceof tg8) {
            ((tg8) obj).m10304g(1);
        }
        i15.m4835e(this.f12879o, obj, hj7VarM6035A);
        if (obj instanceof q42) {
            q42 q42Var = (q42) obj;
            p42 p42VarM8642i = q42Var.m8642i();
            xe5 xe5Var = this.f12882r;
            i15.m4853w(xe5Var, obj);
            le5 le5Var2 = p42VarM8642i.f26799e;
            Object[] objArr = le5Var2.f19640b;
            long[] jArr = le5Var2.f19639a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j = jArr[i4];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j & 255) < 128) {
                                sg8 sg8Var = (sg8) objArr[(i4 << 3) + i7];
                                if (sg8Var instanceof tg8) {
                                    ((tg8) sg8Var).m10304g(1);
                                }
                                i15.m4835e(xe5Var, sg8Var, obj);
                            }
                            j >>= i5;
                            i7++;
                            i5 = i5;
                        }
                        if (i6 != i5) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            Object obj2 = p42VarM8642i.f26800f;
            xe5 xe5Var2 = hj7VarM6035A.f12923g;
            if (xe5Var2 == null) {
                xe5Var2 = new xe5();
                hj7VarM6035A.f12923g = xe5Var2;
            }
            xe5Var2.m12122m(q42Var, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[Catch: all -> 0x0060, LOOP:0: B:11:0x001f->B:21:0x0056, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:18:0x004e, B:21:0x0056, B:22:0x0059), top: B:28:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x005e A[EDGE_INSN: B:30:0x005e->B:23:0x005e BREAK  A[LOOP:0: B:11:0x001f->B:21:0x0056], SYNTHETIC] */
    /* JADX INFO: renamed from: z */
    public final void m4566z(Object obj) {
        synchronized (this.f12876l) {
            m4561u(obj);
            Object objM12116g = this.f12882r.m12116g(obj);
            if (objM12116g != null) {
                if (objM12116g instanceof ye5) {
                    ye5 ye5Var = (ye5) objM12116g;
                    Object[] objArr = ye5Var.f41744b;
                    long[] jArr = ye5Var.f41743a;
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
                                        m4561u((q42) objArr[(i << 3) + i3]);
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
                } else {
                    m4561u((q42) objM12116g);
                }
            }
        }
    }
}
