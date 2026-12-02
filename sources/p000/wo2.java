package p000;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wo2 {

    /* JADX INFO: renamed from: a */
    public int f39034a;

    /* JADX INFO: renamed from: b */
    public boolean f39035b;

    /* JADX INFO: renamed from: c */
    public Object f39036c = new Object();

    /* JADX INFO: renamed from: d */
    public Object f39037d = new n00(0);

    /* JADX INFO: renamed from: e */
    public Object f39038e;

    /* JADX INFO: renamed from: f */
    public Object f39039f;

    /* JADX INFO: renamed from: a */
    public final boolean m11603a(int i, int i2) {
        mb5 mb5Var = (mb5) ((pe5) this.f39037d).m8399g(this.f39034a + i);
        mb5 mb5Var2 = (mb5) ((pe5) this.f39038e).m8399g(this.f39034a + i2);
        return z14.m12812k(mb5Var, mb5Var2) || mb5Var.getClass() == mb5Var2.getClass();
    }

    /* JADX INFO: renamed from: b */
    public final dn7 m11604b(float f) {
        dn7 dn7VarM11605c;
        boolean z = this.f39035b;
        if (f < 16200.0f) {
            dn7VarM11605c = m11605c(f);
        } else if (f < 20500.0f) {
            dn7 dn7VarM11605c2 = m11605c(16200.0f);
            dn7 dn7VarM11605c3 = m11605c(17700.0f);
            oa1 oa1Var = cp2.f4899a;
            float fM1992a = cp2.m1992a(f, 16200.0f, 20500.0f);
            float[] fArr = dn7VarM11605c2.f6411b;
            ld0.m6761n(fArr, dn7VarM11605c3.f6411b, fM1992a, fArr);
            float[] fArr2 = dn7VarM11605c2.f6412c;
            ld0.m6761n(fArr2, dn7VarM11605c3.f6412c, fM1992a, fArr2);
            float[] fArr3 = dn7VarM11605c2.f6413d;
            ld0.m6761n(fArr3, dn7VarM11605c3.f6413d, fM1992a, fArr3);
            dn7VarM11605c = dn7VarM11605c2;
        } else if (f < 30000.0f || this.f39034a == 0) {
            float f2 = f - 2800.0f;
            dn7VarM11605c = m11605c(f2 <= 26500.0f ? f2 : 26500.0f);
        } else if (f < 33150.0f) {
            dn7 dn7VarM11605c4 = m11605c(26500.0f);
            dn7 dn7VarM11605c5 = m11605c(27950.0f);
            oa1 oa1Var2 = cp2.f4899a;
            float fM1992a2 = cp2.m1992a(f, 30000.0f, 33150.0f);
            float[] fArr4 = dn7VarM11605c4.f6411b;
            ld0.m6761n(fArr4, dn7VarM11605c5.f6411b, fM1992a2, fArr4);
            float[] fArr5 = dn7VarM11605c4.f6412c;
            ld0.m6761n(fArr5, dn7VarM11605c5.f6412c, fM1992a2, fArr5);
            float[] fArr6 = dn7VarM11605c4.f6413d;
            ld0.m6761n(fArr6, dn7VarM11605c5.f6413d, fM1992a2, fArr6);
            dn7VarM11605c = dn7VarM11605c4;
        } else {
            dn7VarM11605c = m11605c(f - 5200.0f);
        }
        oa1 oa1Var3 = cp2.f4899a;
        float fM1992a3 = (f - (cp2.m1992a(f, 16200.0f, 21800.0f) * 2800.0f)) - (cp2.m1992a(f, 27500.0f, 33300.0f) * 2400.0f);
        float[] fArrM7548f0 = ni0.m7548f0(fM1992a3, z, (l70) this.f39037d);
        for (int i = 0; i < 4; i++) {
            dn7VarM11605c.f6414e[i] = fArrM7548f0[i];
        }
        dn7VarM11605c.f6410a[0] = z ? 0.0f : 0.001f * fM1992a3;
        return dn7VarM11605c;
    }

    /* JADX INFO: renamed from: c */
    public final dn7 m11605c(float f) {
        float fM7751j;
        int i;
        float f2;
        int i2;
        char c;
        int i3;
        int i4;
        ArrayList arrayList = (ArrayList) this.f39036c;
        int i5 = this.f39034a;
        int i6 = 1;
        if (f >= 6800.0f) {
            oa1 oa1Var = cp2.f4899a;
            fM7751j = cp2.m1992a(f, 6800.0f, 8000.0f);
            i = 1;
        } else {
            fM7751j = 1.0f;
            i = 0;
        }
        if (f >= 16200.0f) {
            float f3 = f - 16200.0f;
            int i7 = i5 + 3;
            int size = arrayList.size() - i7;
            int i8 = size - 1;
            if (i8 < 0) {
                i8 = 0;
            }
            f2 = 6800.0f;
            float[] fArr = {0.0f, 1550.0f, 3200.0f};
            i = size > 0 ? i7 + i8 : 2;
            oa1 oa1Var2 = cp2.f4899a;
            c = 0;
            float fM1992a = cp2.m1992a(f3, 0.0f, 1500.0f);
            i2 = 1;
            if (1 <= i8) {
                i4 = 1;
                while (true) {
                    float f4 = fArr[i6];
                    if (f3 >= f4) {
                        i = (i7 + i8) - i6;
                        i4 = i + 1;
                        oa1 oa1Var3 = cp2.f4899a;
                        i3 = 2;
                        fM1992a = cp2.m1992a(f3, f4, f4 + 1500.0f);
                    } else {
                        i3 = 2;
                    }
                    if (i6 == i8) {
                        break;
                    }
                    i6++;
                }
                fM7751j = fM1992a;
            } else {
                i3 = 2;
                fM7751j = fM1992a;
                i4 = 1;
            }
        } else {
            f2 = 6800.0f;
            i2 = 1;
            c = 0;
            i3 = 2;
            i4 = 0;
        }
        if (f >= 26500.0f && i5 > 0) {
            float f5 = f - 26500.0f;
            int i9 = i5 + 3;
            if (arrayList.size() <= i9) {
                i9 = i3;
            }
            fM7751j = cp2.f4899a.m7913i(f5, 0.0f, 1450.0f);
            i4 = i9;
            i = 3;
            for (int i10 = i2; i10 < i5; i10++) {
                float f6 = ((i10 - 1) * 1100.0f) + f2;
                if (f5 >= f6) {
                    i = i10 + 3;
                    i4 = i10 + 2;
                    oa1 oa1Var4 = cp2.f4899a;
                    fM7751j = cp2.m1992a(f5, f6, 750.0f + f6);
                }
            }
            if (f5 >= 11800.0f) {
                i4 = i5 + 2;
                oa1 oa1Var5 = cp2.f4899a;
                fM7751j = cp2.m1992a(f5, 11800.0f, 14200.0f);
                i = 3;
            }
        }
        int i11 = i4;
        if (f >= 16200.0f) {
            fM7751j = nv4.m7751j((((2.0f * fM7751j) - 1.0f) * (1.0f - fM7751j) * (nv4.m7751j(1.0f, 0.0f, 2.0f) - 1.0f) * 0.8f * fM7751j) + fM7751j, 0.0f, 1.0f);
        }
        b70 b70Var = (b70) arrayList.get(i11);
        b70 b70Var2 = (b70) arrayList.get(i);
        float[] fArr2 = new float[24];
        float[] fArr3 = new float[24];
        float[] fArr4 = new float[4];
        ld0.m6761n(b70Var.f2192a, b70Var2.f2192a, fM7751j, fArr2);
        ld0.m6761n(b70Var.f2193b, b70Var2.f2193b, fM7751j, fArr3);
        ld0.m6761n(b70Var.f2194c, b70Var2.f2194c, fM7751j, fArr4);
        boolean z = this.f39035b;
        float[] fArr5 = new float[4];
        fArr5[c] = z ? 0.0f : 0.001f * f;
        fArr5[i2] = 0.0f;
        fArr5[i3] = 1.0f;
        fArr5[3] = 0.0f;
        return new dn7(fArr5, fArr2, fArr3, fArr4, ni0.m7548f0(f, z, (l70) this.f39037d), (float[]) this.f39038e, (float[]) this.f39039f, null);
    }

    /* JADX INFO: renamed from: d */
    public final c48 m11606d(b68 b68Var) {
        c48 c48Var;
        synchronized (this.f39036c) {
            int iM11607e = m11607e();
            c48Var = new c48(iM11607e, b68Var);
            if (this.f39035b) {
                c48Var.m1569o();
            } else {
                ((n00) this.f39037d).put(Integer.valueOf(iM11607e), c48Var);
            }
        }
        return c48Var;
    }

    /* JADX INFO: renamed from: e */
    public final int m11607e() {
        int i;
        synchronized (this.f39036c) {
            i = this.f39034a;
            this.f39034a = i + 1;
        }
        return i;
    }

    /* JADX INFO: renamed from: f */
    public final void m11608f() {
        ArrayList arrayList;
        synchronized (this.f39036c) {
            this.f39035b = true;
            arrayList = new ArrayList(((n00) this.f39037d).values());
            ((n00) this.f39037d).clear();
            if (((u25) this.f39038e) != null) {
                Handler handler = (Handler) this.f39039f;
                handler.getClass();
                handler.post((u25) this.f39038e);
                this.f39038e = null;
                this.f39039f = null;
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((c48) obj).m1569o();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m11609g(int i, Object obj) {
        synchronized (this.f39036c) {
            c48 c48Var = (c48) ((n00) this.f39037d).remove(Integer.valueOf(i));
            if (c48Var != null) {
                if (c48Var.f3704q.getClass() == obj.getClass()) {
                    c48Var.m10853k(obj);
                } else {
                    C0863x8.m11952a0("SequencedFutureManager", "Type mismatch, expected " + c48Var.f3704q.getClass() + ", but was " + obj.getClass());
                }
            }
            if (((u25) this.f39038e) != null && ((n00) this.f39037d).isEmpty()) {
                m11608f();
            }
        }
    }
}
