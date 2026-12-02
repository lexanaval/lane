package p000;

import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gd3 implements zv5 {

    /* JADX INFO: renamed from: B */
    public boolean f10912B;

    /* JADX INFO: renamed from: i */
    public dd3 f10914i;

    /* JADX INFO: renamed from: j */
    public final ad3 f10915j;

    /* JADX INFO: renamed from: k */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f10916k;

    /* JADX INFO: renamed from: l */
    public m83 f10917l;

    /* JADX INFO: renamed from: m */
    public fm5 f10918m;

    /* JADX INFO: renamed from: o */
    public boolean f10920o;

    /* JADX INFO: renamed from: q */
    public float[] f10922q;

    /* JADX INFO: renamed from: r */
    public boolean f10923r;

    /* JADX INFO: renamed from: v */
    public int f10927v;

    /* JADX INFO: renamed from: x */
    public cr4 f10929x;

    /* JADX INFO: renamed from: y */
    public boolean f10930y;

    /* JADX INFO: renamed from: z */
    public boolean f10931z;

    /* JADX INFO: renamed from: n */
    public long f10919n = 9223372034707292159L;

    /* JADX INFO: renamed from: p */
    public final float[] f10921p = l15.m6480a();

    /* JADX INFO: renamed from: s */
    public e42 f10924s = kf2.m6223c();

    /* JADX INFO: renamed from: t */
    public ce4 f10925t = ce4.f4130i;

    /* JADX INFO: renamed from: u */
    public final a71 f10926u = new a71();

    /* JADX INFO: renamed from: w */
    public long f10928w = j79.f15875b;

    /* JADX INFO: renamed from: A */
    public boolean f10911A = true;

    /* JADX INFO: renamed from: C */
    public final s11 f10913C = new s11(this, (byte) 26);

    public gd3(dd3 dd3Var, ad3 ad3Var, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, m83 m83Var, fm5 fm5Var) {
        this.f10914i = dd3Var;
        this.f10915j = ad3Var;
        this.f10916k = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        this.f10917l = m83Var;
        this.f10918m = fm5Var;
    }

    /* JADX INFO: renamed from: a */
    public final float[] m4030a() {
        float[] fArrM6480a = this.f10922q;
        if (fArrM6480a == null) {
            fArrM6480a = l15.m6480a();
            this.f10922q = fArrM6480a;
        }
        if (this.f10931z) {
            this.f10931z = false;
            float[] fArrM4031b = m4031b();
            if (this.f10911A) {
                return fArrM4031b;
            }
            if (!kf2.m6240t(fArrM4031b, fArrM6480a)) {
                fArrM6480a[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrM6480a[0])) {
            return null;
        }
        return fArrM6480a;
    }

    /* JADX INFO: renamed from: b */
    public final float[] m4031b() {
        boolean z = this.f10930y;
        float[] fArr = this.f10921p;
        if (z) {
            dd3 dd3Var = this.f10914i;
            long jM10396v = dd3Var.f5914z;
            fd3 fd3Var = dd3Var.f5889a;
            if ((9223372034707292159L & jM10396v) == 9205357640488583168L) {
                jM10396v = tt4.m10396v(x11.m11778O(this.f10919n));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jM10396v >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM10396v & 4294967295L));
            float fMo3414D = fd3Var.mo3414D();
            float fMo3450x = fd3Var.mo3450x();
            float fMo3417G = fd3Var.mo3417G();
            float fMo3442p = fd3Var.mo3442p();
            float fMo3444r = fd3Var.mo3444r();
            float fMo3429c = fd3Var.mo3429c();
            float fMo3424N = fd3Var.mo3424N();
            double d = ((double) fMo3417G) * 0.017453292519943295d;
            float fSin = (float) Math.sin(d);
            float fCos = (float) Math.cos(d);
            float f = -fSin;
            float f2 = (fMo3450x * fCos) - (0.0f * fSin);
            float f3 = (0.0f * fCos) + (fMo3450x * fSin);
            double d2 = ((double) fMo3442p) * 0.017453292519943295d;
            float fSin2 = (float) Math.sin(d2);
            float fCos2 = (float) Math.cos(d2);
            float f4 = -fSin2;
            float f5 = fSin * fSin2;
            float f6 = fSin * fCos2;
            float f7 = fCos * fSin2;
            float f8 = fCos * fCos2;
            float f9 = (f3 * fSin2) + (fMo3414D * fCos2);
            float f10 = (f3 * fCos2) + ((-fMo3414D) * fSin2);
            double d3 = ((double) fMo3444r) * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d3);
            float fCos3 = (float) Math.cos(d3);
            float f11 = -fSin3;
            float f12 = (fCos3 * f5) + (f11 * fCos2);
            float f13 = (f5 * fSin3) + (fCos2 * fCos3);
            float f14 = fSin3 * fCos;
            float f15 = f13 * fMo3429c;
            float f16 = f14 * fMo3429c;
            float f17 = ((fSin3 * f6) + (fCos3 * f4)) * fMo3429c;
            float f18 = f12 * fMo3424N;
            float f19 = fCos * fCos3 * fMo3424N;
            float f20 = ((fCos3 * f6) + (f11 * f4)) * fMo3424N;
            float f21 = f7 * 1.0f;
            float f22 = f * 1.0f;
            float f23 = f8 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f15;
                fArr[1] = f16;
                fArr[2] = f17;
                fArr[3] = 0.0f;
                fArr[4] = f18;
                fArr[5] = f19;
                fArr[6] = f20;
                fArr[7] = 0.0f;
                fArr[8] = f21;
                fArr[9] = f22;
                fArr[10] = f23;
                fArr[11] = 0.0f;
                float f24 = -fIntBitsToFloat;
                fArr[12] = ((f15 * f24) - (fIntBitsToFloat2 * f18)) + f9 + fIntBitsToFloat;
                fArr[13] = ((f16 * f24) - (fIntBitsToFloat2 * f19)) + f2 + fIntBitsToFloat2;
                fArr[14] = ((f24 * f17) - (fIntBitsToFloat2 * f20)) + f10;
                fArr[15] = 1.0f;
            }
            this.f10930y = false;
            this.f10911A = m15.m7061v(fArr);
        }
        return fArr;
    }

    /* JADX INFO: renamed from: c */
    public final void m4032c() {
        if (this.f10923r || this.f10920o) {
            return;
        }
        this.f10916k.invalidate();
        m4035f(true);
    }

    /* JADX INFO: renamed from: d */
    public final void m4033d(long j) {
        boolean zM6830p = ViewTreeObserverOnGlobalLayoutListenerC0429lj.m6830p();
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f10916k;
        if (zM6830p) {
            viewTreeObserverOnGlobalLayoutListenerC0429lj.m6848Q(-4.0f);
        }
        dd3 dd3Var = this.f10914i;
        if (!p04.m8246b(dd3Var.f5908t, j)) {
            dd3Var.f5908t = j;
            dd3Var.f5889a.mo3441o((int) (j >> 32), (int) (j & 4294967295L), dd3Var.f5909u);
        }
        ViewParent parent = viewTreeObserverOnGlobalLayoutListenerC0429lj.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(viewTreeObserverOnGlobalLayoutListenerC0429lj, viewTreeObserverOnGlobalLayoutListenerC0429lj);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4034e(long j) {
        if (x04.m11749a(j, this.f10919n)) {
            return;
        }
        if (ViewTreeObserverOnGlobalLayoutListenerC0429lj.m6830p()) {
            this.f10916k.m6848Q(-4.0f);
        }
        this.f10919n = j;
        m4032c();
    }

    /* JADX INFO: renamed from: f */
    public final void m4035f(boolean z) {
        if (z != this.f10923r) {
            this.f10923r = z;
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f10916k;
            pe5 pe5Var = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19841I;
            boolean z2 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19845K;
            if (!z) {
                if (z2) {
                    return;
                }
                pe5Var.m8403k(this);
                pe5 pe5Var2 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19843J;
                if (pe5Var2 != null) {
                    pe5Var2.m8403k(this);
                    return;
                }
                return;
            }
            if (!z2) {
                pe5Var.m8393a(this);
                return;
            }
            pe5 pe5Var3 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19843J;
            if (pe5Var3 == null) {
                pe5Var3 = new pe5();
                viewTreeObserverOnGlobalLayoutListenerC0429lj.f19843J = pe5Var3;
            }
            pe5Var3.m8393a(this);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4036g() {
        ViewTreeObserverOnGlobalLayoutListenerC0429lj.m6830p();
        if (this.f10923r) {
            if (!j79.m5524a(this.f10928w, j79.f15875b) && !x04.m11749a(this.f10914i.f5909u, this.f10919n)) {
                dd3 dd3Var = this.f10914i;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f10928w >> 32)) * ((int) (this.f10919n >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f10928w & 4294967295L)) * ((int) (this.f10919n & 4294967295L)))) & 4294967295L);
                if (!nq5.m7691c(dd3Var.f5914z, jFloatToRawIntBits)) {
                    dd3Var.f5914z = jFloatToRawIntBits;
                    dd3Var.f5889a.mo3445s(jFloatToRawIntBits);
                }
            }
            this.f10914i.m2339f(this.f10924s, this.f10925t, this.f10919n, this.f10913C);
            m4035f(false);
        }
    }
}
