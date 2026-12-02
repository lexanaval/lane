package p000;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: cl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0098cl {

    /* JADX INFO: renamed from: a */
    public final e42 f4587a;

    /* JADX INFO: renamed from: b */
    public long f4588b = 9205357640488583168L;

    /* JADX INFO: renamed from: c */
    public final il2 f4589c;

    /* JADX INFO: renamed from: d */
    public final ky5 f4590d;

    /* JADX INFO: renamed from: e */
    public final boolean f4591e;

    /* JADX INFO: renamed from: f */
    public boolean f4592f;

    /* JADX INFO: renamed from: g */
    public long f4593g;

    /* JADX INFO: renamed from: h */
    public long f4594h;

    /* JADX INFO: renamed from: i */
    public final k32 f4595i;

    public C0098cl(Context context, e42 e42Var, long j, iw5 iw5Var) {
        this.f4587a = e42Var;
        il2 il2Var = new il2(context, jo7.m5793P(j));
        this.f4589c = il2Var;
        this.f4590d = new ky5(dc9.f5870a, ko3.f18341A);
        this.f4591e = true;
        this.f4593g = 0L;
        this.f4594h = -1L;
        C0062bl c0062bl = new C0062bl(this, (byte) 0);
        ft6 ft6Var = bp8.f3110a;
        fp8 fp8Var = new fp8(null, null, null, c0062bl);
        this.f4595i = Build.VERSION.SDK_INT >= 31 ? new xi8(fp8Var, this, il2Var) : new zb3(fp8Var, this, il2Var, iw5Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m1800a() {
        boolean z;
        il2 il2Var = this.f4589c;
        EdgeEffect edgeEffect = il2Var.f14723d;
        boolean z2 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = !edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = il2Var.f14724e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = !edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = il2Var.f14725f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = !edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = il2Var.f14726g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            m1803d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0126, code lost:
    
        if (r4 == r6) goto L49;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1801b(long r19, p000.m83 r21, p000.pn1 r22) {
        /*
            Method dump skipped, instruction units count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0098cl.m1801b(long, m83, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final long m1802c() {
        long jM10396v = this.f4588b;
        if ((9223372034707292159L & jM10396v) == 9205357640488583168L) {
            jM10396v = tt4.m10396v(this.f4593g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM10396v >> 32)) / Float.intBitsToFloat((int) (this.f4593g >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM10396v & 4294967295L)) / Float.intBitsToFloat((int) (this.f4593g & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: d */
    public final void m1803d() {
        if (this.f4591e) {
            this.f4590d.setValue(dc9.f5870a);
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1804e() {
        il2 il2Var = this.f4589c;
        EdgeEffect edgeEffect = il2Var.f14723d;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? AbstractC0209fk.m3561d(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = il2Var.f14724e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? AbstractC0209fk.m3561d(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = il2Var.f14725f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? AbstractC0209fk.m3561d(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = il2Var.f14726g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? AbstractC0209fk.m3561d(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final float m1805f(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (m1802c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.f4593g & 4294967295L));
        EdgeEffect edgeEffectM5134b = this.f4589c.m5134b();
        float fM3563f = -fIntBitsToFloat2;
        float f = 1.0f - fIntBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fM3563f = AbstractC0209fk.m3563f(edgeEffectM5134b, fM3563f, f);
        } else {
            edgeEffectM5134b.onPull(fM3563f, f);
        }
        return (i2 >= 31 ? AbstractC0209fk.m3561d(edgeEffectM5134b) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.f4593g & 4294967295L)) * (-fM3563f) : Float.intBitsToFloat(i);
    }

    /* JADX INFO: renamed from: g */
    public final float m1806g(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (m1802c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.f4593g >> 32));
        EdgeEffect edgeEffectM5135c = this.f4589c.m5135c();
        float f = 1.0f - fIntBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fIntBitsToFloat2 = AbstractC0209fk.m3563f(edgeEffectM5135c, fIntBitsToFloat2, f);
        } else {
            edgeEffectM5135c.onPull(fIntBitsToFloat2, f);
        }
        return (i2 >= 31 ? AbstractC0209fk.m3561d(edgeEffectM5135c) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.f4593g >> 32)) * fIntBitsToFloat2 : Float.intBitsToFloat(i);
    }

    /* JADX INFO: renamed from: h */
    public final float m1807h(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (m1802c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.f4593g >> 32));
        EdgeEffect edgeEffectM5136d = this.f4589c.m5136d();
        float fM3563f = -fIntBitsToFloat2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fM3563f = AbstractC0209fk.m3563f(edgeEffectM5136d, fM3563f, fIntBitsToFloat);
        } else {
            edgeEffectM5136d.onPull(fM3563f, fIntBitsToFloat);
        }
        return (i2 >= 31 ? AbstractC0209fk.m3561d(edgeEffectM5136d) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.f4593g >> 32)) * (-fM3563f) : Float.intBitsToFloat(i);
    }

    /* JADX INFO: renamed from: i */
    public final float m1808i(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (m1802c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.f4593g & 4294967295L));
        EdgeEffect edgeEffectM5137e = this.f4589c.m5137e();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fIntBitsToFloat2 = AbstractC0209fk.m3563f(edgeEffectM5137e, fIntBitsToFloat2, fIntBitsToFloat);
        } else {
            edgeEffectM5137e.onPull(fIntBitsToFloat2, fIntBitsToFloat);
        }
        return (i2 >= 31 ? AbstractC0209fk.m3561d(edgeEffectM5137e) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.f4593g & 4294967295L)) * fIntBitsToFloat2 : Float.intBitsToFloat(i);
    }

    /* JADX INFO: renamed from: j */
    public final void m1809j(long j) {
        boolean zM4952a = ib8.m4952a(this.f4593g, 0L);
        boolean zM4952a2 = ib8.m4952a(j, this.f4593g);
        this.f4593g = j;
        if (!zM4952a2) {
            long jM5435C = (((long) j15.m5435C(Float.intBitsToFloat((int) (j >> 32)))) << 32) | (((long) j15.m5435C(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L);
            il2 il2Var = this.f4589c;
            il2Var.f14722c = jM5435C;
            EdgeEffect edgeEffect = il2Var.f14723d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jM5435C >> 32), (int) (jM5435C & 4294967295L));
            }
            EdgeEffect edgeEffect2 = il2Var.f14724e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jM5435C >> 32), (int) (jM5435C & 4294967295L));
            }
            EdgeEffect edgeEffect3 = il2Var.f14725f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jM5435C & 4294967295L), (int) (jM5435C >> 32));
            }
            EdgeEffect edgeEffect4 = il2Var.f14726g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jM5435C & 4294967295L), (int) (jM5435C >> 32));
            }
            EdgeEffect edgeEffect5 = il2Var.f14727h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jM5435C >> 32), (int) (jM5435C & 4294967295L));
            }
            EdgeEffect edgeEffect6 = il2Var.f14728i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jM5435C >> 32), (int) (jM5435C & 4294967295L));
            }
            EdgeEffect edgeEffect7 = il2Var.f14729j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jM5435C & 4294967295L), (int) (jM5435C >> 32));
            }
            EdgeEffect edgeEffect8 = il2Var.f14730k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & jM5435C), (int) (jM5435C >> 32));
            }
        }
        if (zM4952a || zM4952a2) {
            return;
        }
        m1800a();
    }
}
