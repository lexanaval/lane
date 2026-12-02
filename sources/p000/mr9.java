package p000;

import android.content.Context;
import android.view.View;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mr9 {

    /* JADX INFO: renamed from: a */
    public static final bb1 f22676a = new bb1(null);

    /* JADX INFO: renamed from: b */
    public static final bh1 f22677b = new bh1(636288403, false, new hh1((byte) 0));

    /* JADX INFO: renamed from: c */
    public static final bh1 f22678c = new bh1(-1357803046, false, new hh1((byte) 1));

    /* JADX INFO: renamed from: d */
    public static final bh1 f22679d = new bh1(1674595660, false, new mh1((byte) 6));

    /* JADX INFO: renamed from: e */
    public static final bh1 f22680e = new bh1(-596412346, false, new mh1((byte) 7));

    /* JADX INFO: renamed from: f */
    public static final bh1 f22681f = new bh1(1511323049, false, new ph1((byte) 6));

    /* JADX INFO: renamed from: g */
    public static final d65 f22682g = new d65(new rw7((byte) 28), new sw7((byte) 4), (byte) 25);

    /* JADX INFO: renamed from: h */
    public static final d65 f22683h = new d65(new rw7((byte) 29), new sw7((byte) 5), (byte) 25);

    /* JADX INFO: renamed from: i */
    public static final d65 f22684i = new d65(new ww7((byte) 0), new sw7((byte) 6), (byte) 25);

    /* JADX INFO: renamed from: j */
    public static final d65 f22685j = new d65(new ww7((byte) 1), new sw7((byte) 7), (byte) 25);

    /* JADX INFO: renamed from: k */
    public static final d65 f22686k = new d65(new ww7((byte) 2), new sw7((byte) 8), (byte) 25);

    /* JADX INFO: renamed from: l */
    public static pr3 f22687l;

    /* JADX INFO: renamed from: m */
    public static pr3 f22688m;

    /* JADX INFO: renamed from: n */
    public static pr3 f22689n;

    /* JADX INFO: renamed from: o */
    public static pr3 f22690o;

    /* JADX INFO: renamed from: A */
    public static final Object m7290A(Context context, List list, boolean z, zo8 zo8Var) {
        db2 db2Var;
        Object objM2782O;
        ff7 ff7VarM217a = ab8.m217a(context);
        Iterator it = ((List) ff7VarM217a.f9314c.f35634f.getValue()).iterator();
        do {
            db2Var = null;
            if (!it.hasNext()) {
                break;
            }
            nt2 nt2Var = (nt2) ((ox5) it.next()).f26456i;
            if (nt2Var instanceof db2) {
                db2Var = (db2) nt2Var;
            }
        } while (db2Var == null);
        return (db2Var == null || (objM2782O = e65.m2782O(db2Var.f5793i, new cb2(ff7VarM217a, list, db2Var, context, z, null), zo8Var)) != ap1.f1423i) ? dc9.f5870a : objM2782O;
    }

    /* JADX INFO: renamed from: B */
    public static final ob5 m7291B(m83 m83Var) {
        return new xr8(m83Var);
    }

    /* JADX INFO: renamed from: C */
    public static final ob5 m7292C(ob5 ob5Var) {
        return ob5Var.mo6714D(new w14());
    }

    /* JADX INFO: renamed from: a */
    public static bf8 m7293a(byte[] bArr) {
        int length = bArr.length;
        bArr.getClass();
        t01 t01Var = new t01();
        t01Var.m9983y(length, bArr);
        return new bf8(t01Var);
    }

    /* JADX INFO: renamed from: b */
    public static final oy3 m7294b(a74 a74Var, String str) {
        return new oy3(str, new py3(a74Var));
    }

    /* JADX INFO: renamed from: c */
    public static final long m7295c(int i) {
        long j = ((long) i) << 32;
        int i2 = i74.f13968O;
        return j;
    }

    /* JADX INFO: renamed from: d */
    public static final void m7296d(ob5 ob5Var, we2 we2Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-714464401);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(we2Var) ? 32 : 16;
        }
        int i3 = i & 384;
        bh1 bh1Var2 = f22677b;
        if (i3 == 0) {
            i2 |= k93Var.m6074h(bh1Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                Object ky5Var = new ky5(null, ko3.f18341A);
                k93Var.m6083l0(ky5Var);
                objM6051Q = ky5Var;
            }
            sv0 sv0VarM7302j = m7302j(bh1Var2, k93Var, (i2 >> 6) & 14);
            yb4.m12572b(we2Var.mo1659a(sv0VarM7302j), e72.m2831y(274270255, new d20(ob5Var, (ef5) objM6051Q, bh1Var, sv0VarM7302j, (byte) 6), k93Var), k93Var, 56);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((byte) 7, i, ob5Var, we2Var, bh1Var);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m7297e(ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(2064964257);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            m7298f(ob5Var, bh1Var, k93Var, (i2 & 14) | 48 | ((i2 << 3) & 896));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0215fq(ob5Var, bh1Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m7298f(ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(771959668);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(null) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                ky5 ky5Var = new ky5(null, ko3.f18341A);
                k93Var.m6083l0(ky5Var);
                objM6051Q = ky5Var;
            }
            ef5 ef5Var = (ef5) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new C0126da(ef5Var, (byte) 9);
                k93Var.m6083l0(objM6051Q2);
            }
            yb4.m12572b(gs8.f11758b.mo1659a(m7314x(0, (w73) objM6051Q2, k93Var)), e72.m2831y(-291176396, new C0618qn(ob5Var, ef5Var, bh1Var, (byte) 1), k93Var), k93Var, 56);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0215fq(ob5Var, bh1Var, i, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0011, code lost:
    
        if (r3 <= r2) goto L13;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int m7299g(int r2, int r3, int r4, boolean r5) {
        /*
            r0 = 0
            if (r3 < r4) goto L6
            if (r5 == 0) goto L15
            return r0
        L6:
            if (r5 != 0) goto Lb
            if (r3 > r2) goto Lf
            goto L13
        Lb:
            int r1 = r4 - r3
            if (r1 > r2) goto L1a
        Lf:
            if (r5 == 0) goto L17
            if (r3 > r2) goto L15
        L13:
            int r2 = r2 - r3
            return r2
        L15:
            int r4 = r4 - r3
            return r4
        L17:
            int r4 = r4 - r3
            if (r4 <= r2) goto L1b
        L1a:
            return r2
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mr9.m7299g(int, int, int, boolean):int");
    }

    /* JADX INFO: renamed from: h */
    public static final void m7300h(iy1 iy1Var, y73[] y73VarArr, y73 y73Var) {
        if (!(iy1Var instanceof InterfaceC0226g0)) {
            fr2.m3619r("impossible");
            return;
        }
        InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) iy1Var;
        y73[] y73VarArr2 = (y73[]) Arrays.copyOf(y73VarArr, y73VarArr.length);
        o99.m7877w(1, y73Var);
        ArrayList arrayList = new ArrayList(y73VarArr2.length);
        for (y73 y73Var2 : y73VarArr2) {
            InterfaceC0226g0 interfaceC0226g0Mo2100h = interfaceC0226g0.mo2100h();
            y73Var2.mo37c(interfaceC0226g0Mo2100h);
            arrayList.add(new rj1(interfaceC0226g0Mo2100h.mo2099b().f15387a));
        }
        InterfaceC0226g0 interfaceC0226g0Mo2100h2 = interfaceC0226g0.mo2100h();
        y73Var.mo37c(interfaceC0226g0Mo2100h2);
        interfaceC0226g0.mo2099b().m5331a(new C0944zf(new rj1(interfaceC0226g0Mo2100h2.mo2099b().f15387a), arrayList));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r5.equals("minialbum") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
    
        if (r5.equals("extendedplay") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        if (r5.equals("ep") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        return p000.v30.Ep;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final p000.v30 m7301i(p000.wa4 r5) throws java.io.IOException {
        /*
            java.lang.String r5 = r5.f38440d
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r5 = r5.toLowerCase(r0)
            r5.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r5.length()
            r2 = 0
        L15:
            if (r2 >= r1) goto L27
            char r3 = r5.charAt(r2)
            boolean r4 = java.lang.Character.isLetterOrDigit(r3)
            if (r4 == 0) goto L24
            r0.append(r3)
        L24:
            int r2 = r2 + 1
            goto L15
        L27:
            java.lang.String r5 = r0.toString()
            int r0 = r5.hashCode()
            switch(r0) {
                case -2076770877: goto L7c;
                case -902265784: goto L71;
                case 3243: goto L66;
                case 55620589: goto L5d;
                case 92896879: goto L52;
                case 807565432: goto L49;
                case 1074089342: goto L3e;
                case 1600590861: goto L33;
                default: goto L32;
            }
        L32:
            goto L84
        L33:
            java.lang.String r0 = "maxisingle"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L84
            v30 r5 = p000.v30.MaxiSingle
            return r5
        L3e:
            java.lang.String r0 = "mixtape"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L84
            v30 r5 = p000.v30.Mixtape
            return r5
        L49:
            java.lang.String r0 = "minialbum"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L6e
            goto L84
        L52:
            java.lang.String r0 = "album"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L84
            v30 r5 = p000.v30.Album
            return r5
        L5d:
            java.lang.String r0 = "extendedplay"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L6e
            goto L84
        L66:
            java.lang.String r0 = "ep"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L84
        L6e:
            v30 r5 = p000.v30.Ep
            return r5
        L71:
            java.lang.String r0 = "single"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L84
            v30 r5 = p000.v30.Single
            return r5
        L7c:
            java.lang.String r0 = "compilation"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L87
        L84:
            v30 r5 = p000.v30.Other
            return r5
        L87:
            v30 r5 = p000.v30.Compilation
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mr9.m7301i(wa4):v30");
    }

    /* JADX INFO: renamed from: j */
    public static final sv0 m7302j(bh1 bh1Var, k93 k93Var, int i) {
        boolean z = (((i & 14) ^ 6) > 4 && k93Var.m6070f(bh1Var)) || (i & 6) == 4;
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (z || objM6051Q == obj) {
            objM6051Q = new sv0(bh1Var);
            k93Var.m6083l0(objM6051Q);
        }
        sv0 sv0Var = (sv0) objM6051Q;
        boolean zM6070f = k93Var.m6070f(sv0Var);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6070f || objM6051Q2 == obj) {
            objM6051Q2 = new m41(sv0Var, (byte) 26);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7542b(sv0Var, (y73) objM6051Q2, k93Var);
        return sv0Var;
    }

    /* JADX INFO: renamed from: k */
    public static final be5 m7303k(jh4 jh4Var, uh4 uh4Var, rg2 rg2Var) {
        int iMin;
        AbstractC0336j1 abstractC0336j1 = C0863x8.m11937L(uh4Var.f35670i).f27264c;
        kf5 kf5Var = (kf5) rg2Var.f30433j;
        int i = 1;
        if (!(kf5Var.f17778k != 0) && abstractC0336j1.isEmpty()) {
            return m04.f20637a;
        }
        be5 be5Var = new be5();
        if (((kf5) rg2Var.f30433j).f17778k != 0) {
            int i2 = kf5Var.f17778k;
            if (i2 == 0) {
                px7.m8571h("MutableVector is empty.");
                return null;
            }
            Object[] objArr = kf5Var.f17776i;
            int i3 = ((sg4) objArr[0]).f32240a;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = ((sg4) objArr[i4]).f32240a;
                if (i5 < i3) {
                    i3 = i5;
                }
            }
            if (i3 < 0) {
                vy3.m11157a("negative minIndex");
            }
            int i6 = kf5Var.f17778k;
            if (i6 == 0) {
                px7.m8571h("MutableVector is empty.");
                return null;
            }
            Object[] objArr2 = kf5Var.f17776i;
            int i7 = ((sg4) objArr2[0]).f32241b;
            for (int i8 = 0; i8 < i6; i8++) {
                int i9 = ((sg4) objArr2[i8]).f32241b;
                if (i9 > i7) {
                    i7 = i9;
                }
            }
            iMin = Math.min(i7, jh4Var.mo5698a() - 1);
            i = i3;
        } else {
            iMin = 0;
        }
        int iMo34a = abstractC0336j1.mo34a();
        for (int i10 = 0; i10 < iMo34a; i10++) {
            th4 th4Var = (th4) abstractC0336j1.get(i10);
            int iM2640U = dz0.m2640U(th4Var.f33951c, jh4Var, th4Var.f33949a);
            if ((i > iM2640U || iM2640U > iMin) && iM2640U >= 0 && iM2640U < jh4Var.mo5698a()) {
                be5Var.m1122a(iM2640U);
            }
        }
        if (i <= iMin) {
            while (true) {
                be5Var.m1122a(i);
                if (i == iMin) {
                    break;
                }
                i++;
            }
        }
        int i11 = be5Var.f2555b;
        if (i11 == 0) {
            return be5Var;
        }
        int[] iArr = be5Var.f2554a;
        iArr.getClass();
        Arrays.sort(iArr, 0, i11);
        return be5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public static final Serializable m7304l(ex2 ex2Var, fx2 fx2Var, pn1 pn1Var) throws Throwable {
        rx2 rx2Var;
        ck7 ck7Var;
        CancellationException cancellationExceptionMo907w;
        if (pn1Var instanceof rx2) {
            rx2Var = (rx2) pn1Var;
            int i = rx2Var.f31273n;
            if ((i & Integer.MIN_VALUE) != 0) {
                rx2Var.f31273n = i - Integer.MIN_VALUE;
            } else {
                rx2Var = new rx2(pn1Var);
            }
        } else {
            rx2Var = new rx2(pn1Var);
        }
        Object obj = rx2Var.f31272m;
        int i2 = rx2Var.f31273n;
        if (i2 == 0) {
            ck7 ck7VarM7217e = ml1.m7217e(obj);
            try {
                fx2 ko2Var = new ko2(fx2Var, ck7VarM7217e);
                rx2Var.f31271l = ck7VarM7217e;
                rx2Var.f31273n = 1;
                Object objMo418a = ex2Var.mo418a(ko2Var, rx2Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo418a == ap1Var) {
                    return ap1Var;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                ck7Var = ck7VarM7217e;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ck7Var = rx2Var.f31271l;
            try {
                yy4.m12769w(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) ck7Var.f4584i;
        if (th3 == null || !th3.equals(th)) {
            qo1 qo1Var = rx2Var.f27540j;
            qo1Var.getClass();
            p34 p34Var = (p34) qo1Var.mo89O(ko3.f18367w);
            if (p34Var == null || !p34Var.isCancelled() || (cancellationExceptionMo907w = p34Var.mo907w()) == null || !cancellationExceptionMo907w.equals(th)) {
                if (th3 == null) {
                    return th;
                }
                if (th instanceof CancellationException) {
                    kf2.m6228h(th3, th);
                    throw th3;
                }
                kf2.m6228h(th, th3);
                throw th;
            }
        }
        throw th;
    }

    /* JADX INFO: renamed from: m */
    public static final void m7305m(iy1 iy1Var, char c) {
        iy1Var.getClass();
        String strValueOf = String.valueOf(c);
        strValueOf.getClass();
        ((InterfaceC0226g0) iy1Var).mo2099b().m5331a(new jl1(strValueOf));
    }

    /* JADX INFO: renamed from: n */
    public static void m7306n(int i, int i2, int i3, float[] fArr) {
        float f;
        float fAbs;
        float f2 = i / 255.0f;
        float f3 = i2 / 255.0f;
        float f4 = i3 / 255.0f;
        float fMax = Math.max(f2, Math.max(f3, f4));
        float fMin = Math.min(f2, Math.min(f3, f4));
        float f5 = fMax - fMin;
        float f6 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f = 0.0f;
            fAbs = 0.0f;
        } else {
            if (fMax == f2) {
                f = ((f3 - f4) / f5) % 6.0f;
            } else {
                f = fMax == f3 ? ((f4 - f2) / f5) + 2.0f : 4.0f + ((f2 - f3) / f5);
            }
            fAbs = f5 / (1.0f - Math.abs((2.0f * f6) - 1.0f));
        }
        float f7 = (f * 60.0f) % 360.0f;
        if (f7 < 0.0f) {
            f7 += 360.0f;
        }
        fArr[0] = nv4.m7751j(f7, 0.0f, 360.0f);
        fArr[1] = nv4.m7751j(fAbs, 0.0f, 1.0f);
        fArr[2] = nv4.m7751j(f6, 0.0f, 1.0f);
    }

    /* JADX INFO: renamed from: o */
    public static final int m7307o(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    /* JADX INFO: renamed from: p */
    public static final ArrayList m7308p(j39 j39Var) {
        j39Var.getClass();
        return r00.m9055G(new String[]{j39Var.f15655e, j39Var.f15663m});
    }

    /* JADX INFO: renamed from: q */
    public static final ob5 m7309q(ob5 ob5Var, C0723tg c0723tg, m83 m83Var) {
        return ob5Var.mo6714D(new zc2(c0723tg, m83Var));
    }

    /* JADX INFO: renamed from: r */
    public static final ox5 m7310r(j39 j39Var) {
        String str = j39Var.f15651a;
        String lowerCase = nl8.m7639L0(j39Var.f15652b).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return new ox5(str, lowerCase);
    }

    /* JADX INFO: renamed from: u */
    public static final ob5 m7311u(ob5 ob5Var, y73 y73Var) {
        return ob5Var.mo6714D(new es5(y73Var));
    }

    /* JADX INFO: renamed from: v */
    public static final void m7312v(iy1 iy1Var, String str, y73 y73Var) {
        if (!(iy1Var instanceof InterfaceC0226g0)) {
            fr2.m3619r("impossible");
            return;
        }
        InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) iy1Var;
        o99.m7877w(1, y73Var);
        C0333iz c0333izMo2099b = interfaceC0226g0.mo2099b();
        InterfaceC0226g0 interfaceC0226g0Mo2100h = interfaceC0226g0.mo2100h();
        y73Var.mo37c(interfaceC0226g0Mo2100h);
        c0333izMo2099b.m5331a(new wu5(str, new rj1(interfaceC0226g0Mo2100h.mo2099b().f15387a)));
    }

    /* JADX INFO: renamed from: w */
    public static final wl7 m7313w(String str) {
        int i;
        boolean z = false;
        List listM7664z0 = nl8.m7664z0(nl8.m7634G0(nl8.m7639L0(str).toString(), 'T'), new char[]{'-'});
        Integer numM10762Z = ul8.m10762Z((String) xb1.m12058i0(listM7664z0));
        if (numM10762Z != null) {
            int iIntValue = numM10762Z.intValue();
            if (1 > iIntValue || iIntValue >= 10000) {
                numM10762Z = null;
            }
            if (numM10762Z != null) {
                int iIntValue2 = numM10762Z.intValue();
                int size = listM7664z0.size();
                if (2 > size || size >= 4) {
                    return new wl7(iIntValue2, (Integer) null, 6);
                }
                Integer numM10762Z2 = ul8.m10762Z((String) listM7664z0.get(1));
                if (numM10762Z2 != null) {
                    int iIntValue3 = numM10762Z2.intValue();
                    if (1 > iIntValue3 || iIntValue3 >= 13) {
                        numM10762Z2 = null;
                    }
                    if (numM10762Z2 != null) {
                        int iIntValue4 = numM10762Z2.intValue();
                        if (listM7664z0.size() == 2) {
                            return new wl7(iIntValue2, numM10762Z2, 4);
                        }
                        if (iIntValue2 % 4 == 0 && (iIntValue2 % 100 != 0 || iIntValue2 % 400 == 0)) {
                            z = true;
                        }
                        if (iIntValue4 != 2) {
                            i = (iIntValue4 == 4 || iIntValue4 == 6 || iIntValue4 == 9 || iIntValue4 == 11) ? 30 : 31;
                        } else {
                            i = z ? 29 : 28;
                        }
                        Integer numM10762Z3 = ul8.m10762Z((String) listM7664z0.get(2));
                        if (numM10762Z3 != null) {
                            int iIntValue5 = numM10762Z3.intValue();
                            if (1 > iIntValue5 || iIntValue5 > i) {
                                numM10762Z3 = null;
                            }
                            if (numM10762Z3 != null) {
                                return new wl7(iIntValue2, numM10762Z2, numM10762Z3);
                            }
                        }
                        return new wl7(iIntValue2, (Integer) null, 6);
                    }
                }
                return new wl7(iIntValue2, (Integer) null, 6);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static final C0178eq m7314x(int i, w73 w73Var, k93 k93Var) {
        View view = (View) k93Var.m6078j(AbstractC0097ck.f4517f);
        boolean zM6070f = k93Var.m6070f(view);
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (zM6070f || objM6051Q == obj) {
            objM6051Q = new C0178eq(view, null, w73Var);
            k93Var.m6083l0(objM6051Q);
        }
        C0178eq c0178eq = (C0178eq) objM6051Q;
        boolean zM6074h = k93Var.m6074h(c0178eq);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6074h || objM6051Q2 == obj) {
            objM6051Q2 = new C0954zp(c0178eq, (byte) 3);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7542b(c0178eq, (y73) objM6051Q2, k93Var);
        return c0178eq;
    }

    /* JADX INFO: renamed from: y */
    public static final String m7315y(uk5 uk5Var, String str) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21272E8, new Object[0]);
        }
        return z14.m12812k(uk5Var, sk5.f32500i) ? jd4.m5641b(mc4.f21899tc, new Object[0]) : str;
    }

    /* JADX INFO: renamed from: z */
    public static final String m7316z(wa4 wa4Var, String str, k93 k93Var) throws IOException {
        String strM2880a;
        wa4Var.getClass();
        str.getClass();
        boolean zM6070f = k93Var.m6070f(wa4Var.f38440d);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = m7301i(wa4Var);
            k93Var.m6083l0(objM6051Q);
        }
        dl8 dl8Var = ((v30) objM6051Q).f36489j;
        if (dl8Var == null) {
            k93Var.m6065c0(-10991213);
            k93Var.m6090p(false);
            strM2880a = null;
        } else {
            k93Var.m6065c0(-10991212);
            strM2880a = ec4.m2880a(dl8Var, new Object[0], k93Var);
            k93Var.m6090p(false);
        }
        if (nl8.m7654p0(str)) {
            str = null;
        }
        return xb1.m12066q0(r00.m9055G(new String[]{strM2880a, str}), " · ", null, null, null, 62);
    }

    /* JADX INFO: renamed from: s */
    public abstract void mo7317s(Throwable th);

    /* JADX INFO: renamed from: t */
    public abstract void mo7318t(s58 s58Var);
}
