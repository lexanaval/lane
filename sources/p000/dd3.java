package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dd3 {

    /* JADX INFO: renamed from: C */
    public static final vd4 f5886C;

    /* JADX INFO: renamed from: A */
    public boolean f5887A;

    /* JADX INFO: renamed from: B */
    public RectF f5888B;

    /* JADX INFO: renamed from: a */
    public final fd3 f5889a;

    /* JADX INFO: renamed from: f */
    public Outline f5894f;

    /* JADX INFO: renamed from: j */
    public float f5898j;

    /* JADX INFO: renamed from: k */
    public cr4 f5899k;

    /* JADX INFO: renamed from: l */
    public C0951zm f5900l;

    /* JADX INFO: renamed from: m */
    public C0951zm f5901m;

    /* JADX INFO: renamed from: n */
    public boolean f5902n;

    /* JADX INFO: renamed from: o */
    public a71 f5903o;

    /* JADX INFO: renamed from: p */
    public C0617qm f5904p;

    /* JADX INFO: renamed from: q */
    public int f5905q;

    /* JADX INFO: renamed from: s */
    public boolean f5907s;

    /* JADX INFO: renamed from: t */
    public long f5908t;

    /* JADX INFO: renamed from: u */
    public long f5909u;

    /* JADX INFO: renamed from: v */
    public int f5910v;

    /* JADX INFO: renamed from: w */
    public int f5911w;

    /* JADX INFO: renamed from: x */
    public int f5912x;

    /* JADX INFO: renamed from: y */
    public int f5913y;

    /* JADX INFO: renamed from: z */
    public long f5914z;

    /* JADX INFO: renamed from: b */
    public e42 f5890b = AbstractC0021ak.f941s;

    /* JADX INFO: renamed from: c */
    public ce4 f5891c = ce4.f4130i;

    /* JADX INFO: renamed from: d */
    public y73 f5892d = C0660rr.f31042y;

    /* JADX INFO: renamed from: e */
    public final C0808vr f5893e = new C0808vr(this, (byte) 5);

    /* JADX INFO: renamed from: g */
    public boolean f5895g = true;

    /* JADX INFO: renamed from: h */
    public long f5896h = 0;

    /* JADX INFO: renamed from: i */
    public long f5897i = 9205357640488583168L;

    /* JADX INFO: renamed from: r */
    public final C0917yp f5906r = new C0917yp();

    static {
        vd4 vd4Var;
        if (z14.m12812k(Build.FINGERPRINT, "robolectric")) {
            vd4Var = fv7.f10088S;
        } else {
            vd4Var = Build.VERSION.SDK_INT >= 28 ? ko3.f18369y : hf3.f12700z;
        }
        f5886C = vd4Var;
    }

    public dd3(fd3 fd3Var) {
        this.f5889a = fd3Var;
        fd3Var.mo3416F(false);
        this.f5908t = 0L;
        this.f5909u = 0L;
        this.f5914z = 9205357640488583168L;
    }

    /* JADX INFO: renamed from: a */
    public final void m2334a() {
        Outline outline;
        if (this.f5895g) {
            boolean z = this.f5887A;
            Outline outline2 = null;
            fd3 fd3Var = this.f5889a;
            if (z || fd3Var.mo3423M() > 0.0f) {
                C0951zm c0951zm = this.f5900l;
                if (c0951zm != null) {
                    Path path = c0951zm.f43576a;
                    RectF rectF = this.f5888B;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.f5888B = rectF;
                    }
                    path.computeBounds(rectF, false);
                    int i = Build.VERSION.SDK_INT;
                    if (i > 28 || path.isConvex()) {
                        outline = this.f5894f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f5894f = outline;
                        }
                        if (i >= 30) {
                            outline.setPath(path);
                        } else {
                            outline.setConvexPath(path);
                        }
                        outline.offset(this.f5910v, this.f5911w);
                        this.f5902n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f5894f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.f5902n = true;
                        outline = null;
                    }
                    this.f5900l = c0951zm;
                    if (outline != null) {
                        outline.setAlpha(fd3Var.mo3427a());
                        outline2 = outline;
                    }
                    fd3Var.mo3434h(outline2, (((long) Math.round(rectF.width())) << 32) | (((long) Math.round(rectF.height())) & 4294967295L));
                    if (this.f5902n && this.f5887A) {
                        fd3Var.mo3416F(false);
                        fd3Var.mo3436j();
                    } else {
                        fd3Var.mo3416F(this.f5887A);
                    }
                } else {
                    fd3Var.mo3416F(this.f5887A);
                    Outline outline4 = this.f5894f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f5894f = outline4;
                    }
                    Outline outline5 = outline4;
                    long jM11778O = x11.m11778O(this.f5909u);
                    long j = this.f5896h;
                    long j2 = this.f5897i;
                    if (j2 != 9205357640488583168L) {
                        jM11778O = j2;
                    }
                    int i2 = (int) (j >> 32);
                    int i3 = (int) (j & 4294967295L);
                    int i4 = (int) (jM11778O >> 32);
                    int i5 = (int) (jM11778O & 4294967295L);
                    outline5.setRoundRect(Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3)), Math.round(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i3)), this.f5898j);
                    outline5.setAlpha(fd3Var.mo3427a());
                    fd3Var.mo3434h(outline5, (((long) Math.round(Float.intBitsToFloat(i4))) << 32) | (((long) Math.round(Float.intBitsToFloat(i5))) & 4294967295L));
                }
            } else {
                fd3Var.mo3416F(false);
                fd3Var.mo3434h(null, 0L);
            }
        }
        this.f5895g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:0: B:14:0x002d->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:0: B:14:0x002d->B:24:0x006a], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m2335b() {
        if (this.f5907s && this.f5905q == 0) {
            C0917yp c0917yp = this.f5906r;
            dd3 dd3Var = (dd3) c0917yp.f42171b;
            if (dd3Var != null) {
                dd3Var.f5905q--;
                dd3Var.m2335b();
                c0917yp.f42171b = null;
            }
            ye5 ye5Var = (ye5) c0917yp.f42173d;
            if (ye5Var != null) {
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
                                    dd3 dd3Var2 = (dd3) objArr[(i << 3) + i3];
                                    dd3Var2.f5905q--;
                                    dd3Var2.m2335b();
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
                ye5Var.m12611b();
            }
            this.f5889a.mo3436j();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2336c(x61 x61Var, dd3 dd3Var) {
        fd3 fd3Var;
        fd3 fd3Var2;
        float f;
        if (this.f5907s) {
            return;
        }
        long j = this.f5896h;
        Canvas canvasM10714b = AbstractC0762ui.m10714b(x61Var);
        boolean zIsHardwareAccelerated = canvasM10714b.isHardwareAccelerated();
        fd3 fd3Var3 = this.f5889a;
        if (zIsHardwareAccelerated) {
            fd3Var = fd3Var3;
        } else {
            long j2 = this.f5908t;
            float f2 = (int) (j2 >> 32);
            float f3 = f2 - this.f5910v;
            float f4 = (int) (j2 & 4294967295L);
            float f5 = f4 - this.f5911w;
            long j3 = this.f5909u;
            fd3Var = fd3Var3;
            float f6 = f2 + ((int) (j3 >> 32)) + this.f5912x;
            float f7 = f4 + ((int) (j3 & 4294967295L)) + this.f5913y;
            float fMo3427a = fd3Var.mo3427a();
            fc1 fc1VarMo3439m = fd3Var.mo3439m();
            int iMo3426P = fd3Var.mo3426P();
            if (fMo3427a < 1.0f || iMo3426P != 3 || fc1VarMo3439m != null || fd3Var.mo3438l() == 1) {
                C0617qm c0617qmM13028g = this.f5904p;
                if (c0617qmM13028g == null) {
                    c0617qmM13028g = zl5.m13028g();
                    this.f5904p = c0617qmM13028g;
                }
                c0617qmM13028g.m8757h(fMo3427a);
                c0617qmM13028g.m8758i(iMo3426P);
                c0617qmM13028g.m8760k(fc1VarMo3439m);
                f = f3;
                canvasM10714b.saveLayer(f, f5, f6, f7, (Paint) c0617qmM13028g.f28970b);
            } else {
                canvasM10714b.save();
                f = f3;
            }
            canvasM10714b.translate(f, f5);
            Matrix matrixMo3421K = fd3Var.mo3421K();
            matrixMo3421K.preTranslate(this.f5910v, this.f5911w);
            canvasM10714b.concat(matrixMo3421K);
            this.f5896h = nq5.m7694f(this.f5896h, (((long) Float.floatToRawIntBits(this.f5910v)) << 32) | (((long) Float.floatToRawIntBits(this.f5911w)) & 4294967295L));
        }
        m2334a();
        if (fd3Var.mo3443q()) {
            fd3Var2 = fd3Var;
        } else {
            try {
                fd3Var2 = fd3Var;
                try {
                    fd3Var2.mo3413C(this.f5890b, this.f5891c, this, this.f5893e);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                fd3Var2 = fd3Var;
            }
        }
        boolean z = false;
        boolean z2 = fd3Var2.mo3423M() > 0.0f;
        if (z2) {
            x61Var.mo9351t();
        }
        boolean z3 = !zIsHardwareAccelerated && this.f5887A;
        if (z3) {
            x61Var.mo9341i();
            cr4 cr4VarM2338e = m2338e();
            if (cr4VarM2338e instanceof iv5) {
                x61.m11900r(x61Var, ((iv5) cr4VarM2338e).f15269b);
            } else if (cr4VarM2338e instanceof jv5) {
                C0951zm c0951zmM1818a = this.f5901m;
                if (c0951zmM1818a != null) {
                    c0951zmM1818a.m13059k();
                } else {
                    c0951zmM1818a = AbstractC0100cn.m1818a();
                    this.f5901m = c0951zmM1818a;
                }
                C0951zm.m13051c(c0951zmM1818a, ((jv5) cr4VarM2338e).f16824b);
                x61Var.mo9336d(c0951zmM1818a, 1);
            } else {
                if (!(cr4VarM2338e instanceof hv5)) {
                    fr2.m3615n();
                    return;
                }
                x61Var.mo9336d(((hv5) cr4VarM2338e).f13378b, 1);
            }
        }
        if (dd3Var != null) {
            C0917yp c0917yp = dd3Var.f5906r;
            if (!c0917yp.f42170a) {
                ry3.m9449a("Only add dependencies during a tracking");
            }
            ye5 ye5Var = (ye5) c0917yp.f42173d;
            if (ye5Var != null) {
                ye5Var.m12610a(this);
            } else if (((dd3) c0917yp.f42171b) != null) {
                ye5 ye5Var2 = hx7.f13446a;
                ye5 ye5Var3 = new ye5();
                dd3 dd3Var2 = (dd3) c0917yp.f42171b;
                dd3Var2.getClass();
                ye5Var3.m12610a(dd3Var2);
                ye5Var3.m12610a(this);
                c0917yp.f42173d = ye5Var3;
                c0917yp.f42171b = null;
            } else {
                c0917yp.f42171b = this;
            }
            ye5 ye5Var4 = (ye5) c0917yp.f42174e;
            if (ye5Var4 != null) {
                z = !ye5Var4.m12621l(this);
            } else if (((dd3) c0917yp.f42172c) != this) {
                z = true;
            } else {
                c0917yp.f42172c = null;
            }
            if (z) {
                this.f5905q++;
            }
        }
        if (((C0725ti) x61Var).f33971a.isHardwareAccelerated()) {
            fd3Var2.mo3437k(x61Var);
        } else {
            a71 a71Var = this.f5903o;
            if (a71Var == null) {
                a71Var = new a71();
                this.f5903o = a71Var;
            }
            oa1 oa1Var = a71Var.f301j;
            e42 e42Var = this.f5890b;
            ce4 ce4Var = this.f5891c;
            long jM11778O = x11.m11778O(this.f5909u);
            e42 e42VarM7927z = oa1Var.m7927z();
            ce4 ce4VarM7886B = oa1Var.m7886B();
            x61 x61VarM7923v = oa1Var.m7923v();
            long jM7889E = oa1Var.m7889E();
            dd3 dd3Var3 = (dd3) oa1Var.f25077k;
            oa1Var.m7905W(e42Var);
            oa1Var.m7906X(ce4Var);
            oa1Var.m7904V(x61Var);
            oa1Var.m7907Y(jM11778O);
            oa1Var.f25077k = this;
            x61Var.mo9341i();
            try {
                m2337d(a71Var);
                x61Var.mo9349q();
                oa1Var.m7905W(e42VarM7927z);
                oa1Var.m7906X(ce4VarM7886B);
                oa1Var.m7904V(x61VarM7923v);
                oa1Var.m7907Y(jM7889E);
                oa1Var.f25077k = dd3Var3;
            } catch (Throwable th) {
                x61Var.mo9349q();
                oa1Var.m7905W(e42VarM7927z);
                oa1Var.m7906X(ce4VarM7886B);
                oa1Var.m7904V(x61VarM7923v);
                oa1Var.m7907Y(jM7889E);
                oa1Var.f25077k = dd3Var3;
                throw th;
            }
        }
        if (z3) {
            x61Var.mo9349q();
        }
        if (z2) {
            x61Var.mo9343k();
        }
        if (!zIsHardwareAccelerated) {
            canvasM10714b.restore();
        }
        this.f5896h = j;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:0: B:20:0x0059->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[EDGE_INSN: B:34:0x0099->B:31:0x0099 BREAK  A[LOOP:0: B:20:0x0059->B:30:0x0096], SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final void m2337d(md2 md2Var) {
        C0917yp c0917yp = this.f5906r;
        c0917yp.f42172c = (dd3) c0917yp.f42171b;
        ye5 ye5Var = (ye5) c0917yp.f42173d;
        if (ye5Var != null && ye5Var.m12617h()) {
            ye5 ye5Var2 = (ye5) c0917yp.f42174e;
            if (ye5Var2 == null) {
                ye5 ye5Var3 = hx7.f13446a;
                ye5Var2 = new ye5();
                c0917yp.f42174e = ye5Var2;
            }
            ye5Var2.m12619j(ye5Var);
            ye5Var.m12611b();
        }
        c0917yp.f42170a = true;
        this.f5892d.mo37c(md2Var);
        c0917yp.f42170a = false;
        dd3 dd3Var = (dd3) c0917yp.f42172c;
        if (dd3Var != null) {
            dd3Var.f5905q--;
            dd3Var.m2335b();
        }
        ye5 ye5Var4 = (ye5) c0917yp.f42174e;
        if (ye5Var4 == null || !ye5Var4.m12617h()) {
            return;
        }
        Object[] objArr = ye5Var4.f41744b;
        long[] jArr = ye5Var4.f41743a;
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
                            dd3 dd3Var2 = (dd3) objArr[(i << 3) + i3];
                            dd3Var2.f5905q--;
                            dd3Var2.m2335b();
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
        ye5Var4.m12611b();
    }

    /* JADX INFO: renamed from: e */
    public final cr4 m2338e() {
        cr4 iv5Var;
        cr4 cr4Var = this.f5899k;
        C0951zm c0951zm = this.f5900l;
        if (cr4Var != null) {
            return cr4Var;
        }
        if (c0951zm != null) {
            hv5 hv5Var = new hv5(c0951zm);
            this.f5899k = hv5Var;
            return hv5Var;
        }
        long jM11778O = x11.m11778O(this.f5909u);
        long j = this.f5896h;
        long j2 = this.f5897i;
        if (j2 != 9205357640488583168L) {
            jM11778O = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jM11778O >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jM11778O & 4294967295L)) + fIntBitsToFloat2;
        float f = this.f5898j;
        if (f > 0.0f) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
            iv5Var = new jv5(f95.m3336d(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))));
        } else {
            iv5Var = new iv5(new uj7(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.f5899k = iv5Var;
        return iv5Var;
    }

    /* JADX INFO: renamed from: f */
    public final void m2339f(e42 e42Var, ce4 ce4Var, long j, y73 y73Var) {
        boolean zM11749a = x04.m11749a(this.f5909u, j);
        fd3 fd3Var = this.f5889a;
        if (!zM11749a) {
            this.f5909u = j;
            long j2 = this.f5908t;
            fd3Var.mo3441o((int) (j2 >> 32), (int) (j2 & 4294967295L), j);
            if (this.f5897i == 9205357640488583168L) {
                this.f5895g = true;
                m2334a();
            }
        }
        this.f5890b = e42Var;
        this.f5891c = ce4Var;
        this.f5892d = y73Var;
        fd3Var.mo3413C(e42Var, ce4Var, this, this.f5893e);
    }

    /* JADX INFO: renamed from: g */
    public final void m2340g(float f) {
        fd3 fd3Var = this.f5889a;
        if (fd3Var.mo3427a() == f) {
            return;
        }
        fd3Var.mo3447u(f);
    }

    /* JADX INFO: renamed from: h */
    public final void m2341h(int i, int i2, int i3, int i4) {
        this.f5910v = i;
        this.f5911w = i2;
        this.f5912x = i3;
        this.f5913y = i4;
        this.f5889a.mo3449w(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: i */
    public final void m2342i(long j, long j2, float f) {
        long jM7695g = nq5.m7695g(j, (((long) Float.floatToRawIntBits(this.f5910v)) << 32) | (((long) Float.floatToRawIntBits(this.f5911w)) & 4294967295L));
        if (nq5.m7691c(this.f5896h, jM7695g) && ib8.m4952a(this.f5897i, j2) && this.f5898j == f && this.f5900l == null) {
            return;
        }
        this.f5899k = null;
        this.f5900l = null;
        this.f5895g = true;
        this.f5902n = false;
        this.f5896h = jM7695g;
        this.f5897i = j2;
        this.f5898j = f;
        m2334a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m2343j(pn1 pn1Var) {
        cd3 cd3Var;
        if (pn1Var instanceof cd3) {
            cd3Var = (cd3) pn1Var;
            int i = cd3Var.f4106n;
            if ((i & Integer.MIN_VALUE) != 0) {
                cd3Var.f4106n = i - Integer.MIN_VALUE;
            } else {
                cd3Var = new cd3(this, pn1Var);
            }
        } else {
            cd3Var = new cd3(this, pn1Var);
        }
        Object objMo3693j = cd3Var.f4104l;
        int i2 = cd3Var.f4106n;
        if (i2 == 0) {
            yy4.m12769w(objMo3693j);
            cd3Var.f4106n = 1;
            objMo3693j = f5886C.mo3693j(this, cd3Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo3693j == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objMo3693j);
        }
        return new C0765ul((Bitmap) objMo3693j);
    }
}
