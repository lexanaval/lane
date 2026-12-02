package p000;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ym9 extends gn9 {

    /* JADX INFO: renamed from: n */
    public static boolean f42069n = false;

    /* JADX INFO: renamed from: o */
    public static Method f42070o;

    /* JADX INFO: renamed from: p */
    public static Class f42071p;

    /* JADX INFO: renamed from: q */
    public static Field f42072q;

    /* JADX INFO: renamed from: r */
    public static Field f42073r;

    /* JADX INFO: renamed from: c */
    public final WindowInsets f42074c;

    /* JADX INFO: renamed from: d */
    public nz3[] f42075d;

    /* JADX INFO: renamed from: e */
    public nz3 f42076e;

    /* JADX INFO: renamed from: f */
    public jn9 f42077f;

    /* JADX INFO: renamed from: g */
    public nz3 f42078g;

    /* JADX INFO: renamed from: h */
    public int f42079h;

    /* JADX INFO: renamed from: i */
    public s92 f42080i;

    /* JADX INFO: renamed from: j */
    public int f42081j;

    /* JADX INFO: renamed from: k */
    public int f42082k;

    /* JADX INFO: renamed from: l */
    public Rect[][] f42083l;

    /* JADX INFO: renamed from: m */
    public Rect[][] f42084m;

    public ym9(jn9 jn9Var, WindowInsets windowInsets) {
        super(jn9Var);
        this.f42076e = null;
        this.f42083l = new Rect[10][];
        this.f42084m = new Rect[10][];
        this.f42074c = windowInsets;
    }

    /* JADX INFO: renamed from: D */
    private s92 m12675D(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.f11534a.f16496a.mo4207t()) {
            return s92.m9706a(point.x, point.y, true, 0, 0, 0, 0);
        }
        lt7 lt7VarM2774E = e65.m2774E(display, 0);
        lt7 lt7VarM2774E2 = e65.m2774E(display, 1);
        lt7 lt7VarM2774E3 = e65.m2774E(display, 2);
        lt7 lt7VarM2774E4 = e65.m2774E(display, 3);
        return s92.m9706a(point.x, point.y, false, lt7VarM2774E != null ? lt7VarM2774E.f20382b : 0, lt7VarM2774E2 != null ? lt7VarM2774E2.f20382b : 0, lt7VarM2774E3 != null ? lt7VarM2774E3.f20382b : 0, lt7VarM2774E4 != null ? lt7VarM2774E4.f20382b : 0);
    }

    /* JADX INFO: renamed from: E */
    private static List<Rect> m12676E(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[bz4.m1396j(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    /* JADX INFO: renamed from: F */
    private Rect[] m12677F(nz3 nz3Var) {
        ArrayList arrayList = new ArrayList();
        int i = nz3Var.f24592a;
        int i2 = nz3Var.f24595d;
        int i3 = nz3Var.f24594c;
        int i4 = nz3Var.f24593b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, nz3Var.f24592a, this.f42081j));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.f42082k, i4));
        }
        if (i3 != 0) {
            int i5 = this.f42082k;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.f42081j));
        }
        if (i2 != 0) {
            int i6 = this.f42081j;
            arrayList.add(new Rect(0, i6 - i2, this.f42082k, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    /* JADX INFO: renamed from: G */
    private nz3 m12678G(int i, boolean z) {
        nz3 nz3VarM7780a = nz3.f24591e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                nz3VarM7780a = nz3.m7780a(nz3VarM7780a, m12683H(i2, z));
            }
        }
        return nz3VarM7780a;
    }

    /* JADX INFO: renamed from: I */
    private nz3 m12679I() {
        jn9 jn9Var = this.f42077f;
        return jn9Var != null ? jn9Var.f16496a.mo4204l() : nz3.f24591e;
    }

    /* JADX INFO: renamed from: J */
    private nz3 m12680J(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            px7.m8575l("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!f42069n) {
            m12681L();
        }
        Method method = f42070o;
        if (method != null && f42071p != null && f42072q != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f42072q.get(f42073r.get(objInvoke));
                if (rect != null) {
                    return nz3.m7781b(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    private static void m12681L() {
        try {
            f42070o = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f42071p = cls;
            f42072q = cls.getDeclaredField("mVisibleInsets");
            f42073r = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f42072q.setAccessible(true);
            f42073r.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        f42069n = true;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m12682M(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: A */
    public void mo4198A(int i) {
        this.f42079h = i;
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: B */
    public void mo4199B(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.f42083l = (Rect[][]) rectArr.clone();
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: C */
    public void mo4200C(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.f42084m = (Rect[][]) rectArr.clone();
    }

    /* JADX INFO: renamed from: H */
    public nz3 m12683H(int i, boolean z) {
        nz3 nz3VarMo4204l;
        int i2;
        int i3;
        int iM4190n;
        int iM4189m;
        nz3 nz3Var = nz3.f24591e;
        int iM4187k = 0;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    nz3[] nz3VarArr = this.f42075d;
                    nz3VarMo4204l = nz3VarArr != null ? nz3VarArr[bz4.m1396j(8)] : null;
                    if (nz3VarMo4204l != null) {
                        return nz3VarMo4204l;
                    }
                    nz3 nz3VarMo4205n = mo4205n();
                    nz3 nz3VarM12679I = m12679I();
                    int i4 = nz3VarMo4205n.f24595d;
                    if (i4 > nz3VarM12679I.f24595d) {
                        return nz3.m7781b(0, 0, 0, i4);
                    }
                    nz3 nz3Var2 = this.f42078g;
                    if (nz3Var2 != null && !nz3Var2.equals(nz3Var) && (i2 = this.f42078g.f24595d) > nz3VarM12679I.f24595d) {
                        return nz3.m7781b(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return mo1226m();
                    }
                    if (i == 32) {
                        return mo1225k();
                    }
                    if (i == 64) {
                        return mo1227o();
                    }
                    if (i == 128) {
                        jn9 jn9Var = this.f42077f;
                        q92 q92VarMo431h = jn9Var != null ? jn9Var.f16496a.mo431h() : mo431h();
                        if (q92VarMo431h != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int iM4188l = gn1.m4188l(q92VarMo431h.f28538a);
                                iM4190n = gn1.m4190n(q92VarMo431h.f28538a);
                                iM4189m = gn1.m4189m(q92VarMo431h.f28538a);
                                iM4187k = gn1.m4187k(q92VarMo431h.f28538a);
                                i3 = iM4188l;
                            } else {
                                i3 = 0;
                                iM4190n = 0;
                                iM4189m = 0;
                            }
                            return nz3.m7781b(i3, iM4190n, iM4189m, iM4187k);
                        }
                    }
                }
            } else {
                if (z) {
                    nz3 nz3VarM12679I2 = m12679I();
                    nz3 nz3VarMo4204l2 = mo4204l();
                    return nz3.m7781b(Math.max(nz3VarM12679I2.f24592a, nz3VarMo4204l2.f24592a), 0, Math.max(nz3VarM12679I2.f24594c, nz3VarMo4204l2.f24594c), Math.max(nz3VarM12679I2.f24595d, nz3VarMo4204l2.f24595d));
                }
                if ((this.f42079h & 2) == 0) {
                    nz3 nz3VarMo4205n2 = mo4205n();
                    jn9 jn9Var2 = this.f42077f;
                    nz3VarMo4204l = jn9Var2 != null ? jn9Var2.f16496a.mo4204l() : null;
                    int iMin = nz3VarMo4205n2.f24595d;
                    if (nz3VarMo4204l != null) {
                        iMin = Math.min(iMin, nz3VarMo4204l.f24595d);
                    }
                    return nz3.m7781b(nz3VarMo4205n2.f24592a, 0, nz3VarMo4205n2.f24594c, iMin);
                }
            }
        } else {
            if (z) {
                return nz3.m7781b(0, Math.max(m12679I().f24593b, mo4205n().f24593b), 0, 0);
            }
            if ((this.f42079h & 4) == 0) {
                return nz3.m7781b(0, mo4205n().f24593b, 0, 0);
            }
        }
        return nz3Var;
    }

    /* JADX INFO: renamed from: K */
    public boolean m12684K(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !m12683H(i, false).equals(nz3.f24591e);
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: d */
    public void mo1825d(View view) {
        this.f42082k = view.getWidth();
        this.f42081j = view.getHeight();
        nz3 nz3VarM12680J = m12680J(view);
        if (nz3VarM12680J == null) {
            nz3VarM12680J = nz3.f24591e;
        }
        mo4210x(nz3VarM12680J);
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: e */
    public void mo4203e(jn9 jn9Var) {
        jn9Var.f16496a.mo4211y(this.f42077f);
        nz3 nz3Var = this.f42078g;
        gn9 gn9Var = jn9Var.f16496a;
        gn9Var.mo4210x(nz3Var);
        gn9Var.mo4198A(this.f42079h);
        gn9Var.mo4208v(this.f42080i);
        gn9Var.mo4199B(this.f42083l);
        gn9Var.mo4200C(this.f42084m);
    }

    @Override // p000.gn9
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        ym9 ym9Var = (ym9) obj;
        return Objects.equals(this.f42078g, ym9Var.f42078g) && m12682M(this.f42079h, ym9Var.f42079h);
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: f */
    public List<Rect> mo3592f(int i) {
        return m12676E(this.f42083l, i);
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: g */
    public List<Rect> mo3593g(int i) {
        return m12676E(this.f42084m, i);
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: i */
    public nz3 mo1826i(int i) {
        return m12678G(i, false);
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: j */
    public nz3 mo1827j(int i) {
        return m12678G(i, true);
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: n */
    public final nz3 mo4205n() {
        nz3 nz3Var = this.f42076e;
        if (nz3Var != null) {
            return nz3Var;
        }
        WindowInsets windowInsets = this.f42074c;
        nz3 nz3VarM7781b = nz3.m7781b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.f42076e = nz3VarM7781b;
        return nz3VarM7781b;
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: p */
    public void mo3038p(View view) {
        this.f42080i = m12675D(view);
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: q */
    public void mo3594q() {
        for (int i = 1; i <= 512; i <<= 1) {
            int iM1396j = bz4.m1396j(i);
            this.f42083l[iM1396j] = m12677F(mo1826i(i));
            if (i != 8) {
                this.f42084m[iM1396j] = m12677F(mo1827j(i));
            }
        }
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: r */
    public jn9 mo1228r(int i, int i2, int i3, int i4) {
        xm9 rm9Var;
        jn9 jn9VarM5773c = jn9.m5773c(null, this.f42074c);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 36) {
            rm9Var = new wm9(jn9VarM5773c);
        } else if (i5 >= 35) {
            rm9Var = new vm9(jn9VarM5773c);
        } else if (i5 >= 34) {
            rm9Var = new um9(jn9VarM5773c);
        } else if (i5 >= 31) {
            rm9Var = new tm9(jn9VarM5773c);
        } else if (i5 >= 30) {
            rm9Var = new sm9(jn9VarM5773c);
        } else {
            rm9Var = i5 >= 29 ? new rm9(jn9VarM5773c) : new qm9(jn9VarM5773c);
        }
        rm9Var.mo8783h(jn9.m5772a(mo4205n(), i, i2, i3, i4));
        rm9Var.mo8782f(jn9.m5772a(mo4204l(), i, i2, i3, i4));
        return rm9Var.mo8781b();
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: t */
    public boolean mo4207t() {
        return this.f42074c.isRound();
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: u */
    public boolean mo1828u(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !m12684K(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: v */
    public void mo4208v(s92 s92Var) {
        this.f42080i = s92Var;
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: w */
    public void mo4209w(nz3[] nz3VarArr) {
        this.f42075d = nz3VarArr;
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: x */
    public void mo4210x(nz3 nz3Var) {
        this.f42078g = nz3Var;
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: y */
    public void mo4211y(jn9 jn9Var) {
        this.f42077f = jn9Var;
    }

    public ym9(jn9 jn9Var, ym9 ym9Var) {
        this(jn9Var, new WindowInsets(ym9Var.f42074c));
    }
}
