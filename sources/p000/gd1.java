package p000;

import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gd1 extends AbstractC0817w {

    /* JADX INFO: renamed from: S */
    public String f10891S;

    /* JADX INFO: renamed from: T */
    public w73 f10892T;

    /* JADX INFO: renamed from: U */
    public boolean f10893U;

    /* JADX INFO: renamed from: V */
    public final he5 f10894V;

    /* JADX INFO: renamed from: W */
    public final he5 f10895W;

    /* JADX INFO: renamed from: X */
    public nt6 f10896X;

    /* JADX INFO: renamed from: Y */
    public xf8 f10897Y;

    /* JADX INFO: renamed from: Z */
    public xf8 f10898Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f10899a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f10900b0;

    /* JADX INFO: renamed from: c0 */
    public long f10901c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f10902d0;

    /* JADX INFO: renamed from: e0 */
    public px3 f10903e0;

    /* JADX INFO: renamed from: f0 */
    public xf8 f10904f0;

    /* JADX INFO: renamed from: g0 */
    public xf8 f10905g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f10906h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f10907i0;

    /* JADX INFO: renamed from: j0 */
    public long f10908j0;

    /* JADX INFO: renamed from: k0 */
    public boolean f10909k0;

    public gd1(w73 w73Var, w73 w73Var2, ee5 ee5Var, g37 g37Var, tr7 tr7Var, String str, String str2, boolean z) {
        super(ee5Var, g37Var, z, true, str2, tr7Var, w73Var);
        this.f10891S = str;
        this.f10892T = w73Var2;
        this.f10893U = true;
        int i = gu4.f11819a;
        this.f10894V = new he5(6);
        this.f10895W = new he5(6);
        this.f10901c0 = -1L;
        this.f10908j0 = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    @Override // p000.AbstractC0817w
    /* JADX INFO: renamed from: A1 */
    public final boolean mo4022A1(KeyEvent keyEvent) {
        boolean z;
        long jM2466H = ds7.m2466H(keyEvent);
        if (this.f10892T != null) {
            he5 he5Var = this.f10894V;
            if (he5Var.m4487d(jM2466H) == null) {
                he5Var.m4490g(jM2466H, e65.m2776G(m7465b1(), null, null, new fd1(this, null, (byte) 2), 3));
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z;
    }

    @Override // p000.xx3
    /* JADX INFO: renamed from: B */
    public final void mo3986B(C0950zl c0950zl, gt6 gt6Var) {
        ArrayList arrayList = (ArrayList) c0950zl.f43517k;
        m11228y1();
        if (this.f37866D && this.f37870H == null) {
            z93 z93Var = new z93(this);
            m5993n1(z93Var);
            this.f37870H = z93Var;
        }
        int i = 0;
        if (gt6Var != gt6.f11791j) {
            if (gt6Var != gt6.f11792k || this.f10903e0 == null || this.f10907i0) {
                return;
            }
            int size = arrayList.size();
            while (i < size) {
                px3 px3Var = (px3) arrayList.get(i);
                if (px3Var.f28060i && px3Var != this.f10903e0) {
                    m4024E1(true);
                    return;
                }
                i++;
            }
            return;
        }
        if (this.f10903e0 == null) {
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (vv6.m11123i((px3) arrayList.get(i2))) {
                    px3 px3Var2 = (px3) arrayList.get(0);
                    px3Var2.f28060i = true;
                    this.f10903e0 = px3Var2;
                    if (this.f37866D) {
                        xf8 xf8Var = this.f10905g0;
                        if (xf8Var != null && xf8Var.mo892g()) {
                            ((zj9) z14.m12822v(this, oj1.f25537t)).getClass();
                            if (px3Var2.f28053b - this.f10908j0 < 40) {
                                this.f10909k0 = true;
                                return;
                            }
                            this.f10906h0 = true;
                            xf8 xf8Var2 = this.f10905g0;
                            if (xf8Var2 != null) {
                                xf8Var2.mo895i(null);
                            }
                            this.f10905g0 = null;
                        }
                        this.f10907i0 = false;
                        m11226w1(px3Var2);
                        if (this.f10892T != null) {
                            this.f10904f0 = e65.m2776G(m7465b1(), null, null, new fd1(this, null, (byte) 1), 3);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (this.f10907i0) {
            int size3 = arrayList.size();
            for (int i3 = 0; i3 < size3; i3++) {
                px3 px3Var3 = (px3) arrayList.get(i3);
                if (!px3Var3.f28059h || px3Var3.f28055d) {
                    int size4 = arrayList.size();
                    while (i < size4) {
                        ((px3) arrayList.get(i)).f28060i = true;
                        i++;
                    }
                    return;
                }
            }
            px3 px3Var4 = (px3) arrayList.get(0);
            px3Var4.f28060i = true;
            long j = px3Var4.f28053b;
            px3 px3Var5 = this.f10903e0;
            px3Var5.getClass();
            m4025F1(j, px3Var5);
            return;
        }
        int size5 = arrayList.size();
        for (int i4 = 0; i4 < size5; i4++) {
            px3 px3Var6 = (px3) arrayList.get(i4);
            if (px3Var6.f28060i || !px3Var6.f28059h || px3Var6.f28055d) {
                float fMo7996f = ((zj9) z14.m12822v(this, oj1.f25537t)).mo7996f();
                int size6 = arrayList.size();
                for (int i5 = 0; i5 < size6; i5++) {
                    px3 px3Var7 = (px3) arrayList.get(i5);
                    long j2 = px3Var7.f28054c;
                    px3 px3Var8 = this.f10903e0;
                    px3Var8.getClass();
                    boolean z = Math.abs(nq5.m7692d(nq5.m7694f(j2, px3Var8.f28054c))) > fMo7996f;
                    if (px3Var7.f28060i || z) {
                        m4024E1(true);
                        return;
                    }
                }
                return;
            }
        }
        px3 px3Var9 = (px3) arrayList.get(0);
        px3Var9.f28060i = true;
        long j3 = px3Var9.f28053b;
        px3 px3Var10 = this.f10903e0;
        px3Var10.getClass();
        m4025F1(j3, px3Var10);
    }

    @Override // p000.AbstractC0817w
    /* JADX INFO: renamed from: B1 */
    public final void mo4023B1(KeyEvent keyEvent) {
        long jM2466H = ds7.m2466H(keyEvent);
        he5 he5Var = this.f10894V;
        boolean z = false;
        if (he5Var.m4487d(jM2466H) != null) {
            p34 p34Var = (p34) he5Var.m4487d(jM2466H);
            if (p34Var != null) {
                if (p34Var.mo892g()) {
                    p34Var.mo895i(null);
                } else {
                    z = true;
                }
            }
            he5Var.m4489f(jM2466H);
        }
        if (z) {
            return;
        }
        m11219C1();
    }

    /* JADX INFO: renamed from: E1 */
    public final void m4024E1(boolean z) {
        if (z) {
            this.f10903e0 = null;
            xf8 xf8Var = this.f10904f0;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            this.f10904f0 = null;
            xf8 xf8Var2 = this.f10905g0;
            if (xf8Var2 != null) {
                xf8Var2.mo895i(null);
            }
            this.f10905g0 = null;
            this.f10906h0 = false;
            this.f10907i0 = false;
            this.f10908j0 = -1L;
            this.f10909k0 = false;
        } else {
            this.f10896X = null;
            xf8 xf8Var3 = this.f10897Y;
            if (xf8Var3 != null) {
                xf8Var3.mo895i(null);
            }
            this.f10897Y = null;
            xf8 xf8Var4 = this.f10898Z;
            if (xf8Var4 != null) {
                xf8Var4.mo895i(null);
            }
            this.f10898Z = null;
            this.f10899a0 = false;
            this.f10900b0 = false;
            this.f10901c0 = -1L;
            this.f10902d0 = false;
        }
        m11224u1(z);
    }

    @Override // p000.AbstractC0817w, p000.qt6
    /* JADX INFO: renamed from: F */
    public final void mo3598F(ft6 ft6Var, gt6 gt6Var, long j) {
        super.mo3598F(ft6Var, gt6Var, j);
        if (gt6Var != gt6.f11791j) {
            if (gt6Var != gt6.f11792k || this.f10896X == null || this.f10900b0) {
                return;
            }
            List list = ft6Var.f9983a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                nt6 nt6Var = (nt6) list.get(i);
                if (nt6Var.m7709c() && nt6Var != this.f10896X) {
                    m4024E1(false);
                    return;
                }
            }
            return;
        }
        if (this.f10896X == null) {
            if (pq8.m8469e(ft6Var, true)) {
                nt6 nt6Var2 = (nt6) ft6Var.f9983a.get(0);
                nt6Var2.m7707a();
                this.f10896X = nt6Var2;
                if (this.f37866D) {
                    xf8 xf8Var = this.f10898Z;
                    if (xf8Var != null && xf8Var.mo892g()) {
                        ((zj9) z14.m12822v(this, oj1.f25537t)).getClass();
                        if (nt6Var2.f24344b - this.f10901c0 < 40) {
                            this.f10902d0 = true;
                            return;
                        }
                        this.f10899a0 = true;
                        xf8 xf8Var2 = this.f10898Z;
                        if (xf8Var2 != null) {
                            xf8Var2.mo895i(null);
                        }
                        this.f10898Z = null;
                    }
                    this.f10900b0 = false;
                    m11227x1(nt6Var2);
                    if (this.f10892T != null) {
                        this.f10897Y = e65.m2776G(m7465b1(), null, null, new fd1(this, null, (byte) 0), 3);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        boolean z = ft6Var.f9985c == 2;
        List list2 = ft6Var.f9983a;
        if (z && !this.f10900b0 && this.f37866D && this.f10892T != null) {
            xf8 xf8Var3 = this.f10897Y;
            if (xf8Var3 != null) {
                xf8Var3.mo895i(null);
            }
            this.f10897Y = null;
            w73 w73Var = this.f10892T;
            if (w73Var != null) {
                w73Var.mo240b();
            }
            if (this.f10893U) {
                ((t36) ((me3) z14.m12822v(this, oj1.f25529l))).m10055a(0);
            }
            this.f10900b0 = true;
        }
        if (this.f10900b0) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!cp4.m2039v((nt6) list2.get(i2))) {
                    int size3 = list2.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        ((nt6) list2.get(i3)).m7707a();
                    }
                    return;
                }
            }
            nt6 nt6Var3 = (nt6) list2.get(0);
            nt6Var3.m7707a();
            long j2 = nt6Var3.f24344b;
            nt6 nt6Var4 = this.f10896X;
            nt6Var4.getClass();
            m4026G1(j2, nt6Var4);
            return;
        }
        int size4 = list2.size();
        for (int i4 = 0; i4 < size4; i4++) {
            if (!cp4.m2038u((nt6) list2.get(i4))) {
                long jM11223t1 = m11223t1(j);
                int size5 = list2.size();
                for (int i5 = 0; i5 < size5; i5++) {
                    nt6 nt6Var5 = (nt6) list2.get(i5);
                    if (nt6Var5.m7709c() || cp4.m2001H(nt6Var5, j, jM11223t1)) {
                        m4024E1(false);
                        return;
                    }
                }
                return;
            }
        }
        nt6 nt6Var6 = (nt6) list2.get(0);
        nt6Var6.m7707a();
        long j3 = nt6Var6.f24344b;
        nt6 nt6Var7 = this.f10896X;
        nt6Var7.getClass();
        m4026G1(j3, nt6Var7);
    }

    /* JADX INFO: renamed from: F1 */
    public final void m4025F1(long j, px3 px3Var) {
        if (this.f37866D && !this.f10909k0) {
            m11225v1(px3Var.f28054c, true);
            this.f10908j0 = j;
            if (!this.f10907i0 && !this.f10906h0) {
                m11219C1();
            }
        }
        this.f10903e0 = null;
        this.f10909k0 = false;
        this.f10906h0 = false;
        xf8 xf8Var = this.f10904f0;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f10904f0 = null;
        this.f10907i0 = false;
    }

    /* JADX INFO: renamed from: G1 */
    public final void m4026G1(long j, nt6 nt6Var) {
        if (this.f37866D && !this.f10902d0) {
            m11225v1(nt6Var.f24345c, false);
            this.f10901c0 = j;
            if (!this.f10900b0 && !this.f10899a0) {
                m11219C1();
            }
        }
        this.f10896X = null;
        this.f10902d0 = false;
        this.f10899a0 = false;
        xf8 xf8Var = this.f10897Y;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f10897Y = null;
        this.f10900b0 = false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x009f A[LOOP:2: B:24:0x0071->B:35:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2 A[EDGE_INSN: B:44:0x00a2->B:36:0x00a2 BREAK  A[LOOP:2: B:24:0x0071->B:35:0x009f], SYNTHETIC] */
    /* JADX INFO: renamed from: H1 */
    public final void m4027H1() {
        char c;
        long j;
        long j2;
        he5 he5Var = this.f10894V;
        Object[] objArr = he5Var.f12619c;
        long[] jArr = he5Var.f12617a;
        int length = jArr.length - 2;
        char c2 = 7;
        if (length >= 0) {
            int i = 0;
            j = 128;
            while (true) {
                long j3 = jArr[i];
                j2 = 255;
                if ((((~j3) << c2) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    int i3 = 0;
                    while (i3 < i2) {
                        if ((j3 & 255) < 128) {
                            ((p34) objArr[(i << 3) + i3]).mo895i(null);
                        }
                        j3 >>= 8;
                        i3++;
                        c2 = c2;
                    }
                    c = c2;
                    if (i2 != 8) {
                        break;
                    }
                } else {
                    c = c2;
                }
                if (i == length) {
                    break;
                }
                i++;
                c2 = c;
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
        }
        he5Var.m4484a();
        he5 he5Var2 = this.f10895W;
        Object[] objArr2 = he5Var2.f12619c;
        long[] jArr2 = he5Var2.f12617a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr2[i4];
                if ((((~j4) << c) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length2) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length2)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j4 & j2) < j) {
                            ((ed1) objArr2[(i4 << 3) + i6]).getClass();
                            throw null;
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length2) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        he5Var2.m4484a();
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: R */
    public final void mo3599R() {
        sk3 sk3Var;
        ee5 ee5Var = this.f37881y;
        if (ee5Var != null && (sk3Var = this.f37874L) != null) {
            ee5Var.m2886b(new tk3(sk3Var));
        }
        this.f37874L = null;
        m4024E1(false);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: h1 */
    public final void mo3223h1() {
        m4027H1();
    }

    @Override // p000.AbstractC0817w
    /* JADX INFO: renamed from: q1 */
    public final void mo4028q1(o38 o38Var) {
        if (this.f10892T != null) {
            m38.m7087e(o38Var, this.f10891S, new C0083c6(this, (byte) 19));
        }
    }

    @Override // p000.xx3
    /* JADX INFO: renamed from: w0 */
    public final void mo3988w0() {
        m4024E1(true);
    }

    @Override // p000.AbstractC0817w
    /* JADX INFO: renamed from: z1 */
    public final void mo4029z1() {
        m4027H1();
    }
}
