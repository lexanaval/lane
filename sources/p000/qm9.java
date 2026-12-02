package p000;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qm9 extends xm9 {

    /* JADX INFO: renamed from: g */
    public static Field f29010g = null;

    /* JADX INFO: renamed from: h */
    public static boolean f29011h = false;

    /* JADX INFO: renamed from: i */
    public static Constructor f29012i = null;

    /* JADX INFO: renamed from: j */
    public static boolean f29013j = false;

    /* JADX INFO: renamed from: e */
    public WindowInsets f29014e;

    /* JADX INFO: renamed from: f */
    public nz3 f29015f;

    public qm9() {
        this.f29014e = m8780j();
    }

    /* JADX INFO: renamed from: j */
    private static WindowInsets m8780j() {
        if (!f29011h) {
            try {
                f29010g = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
            }
            f29011h = true;
        }
        Field field = f29010g;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e2);
            }
        }
        if (!f29013j) {
            try {
                f29012i = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
            }
            f29013j = true;
        }
        Constructor constructor = f29012i;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e4);
            }
        }
        return null;
    }

    @Override // p000.xm9
    /* JADX INFO: renamed from: b */
    public jn9 mo8781b() {
        m12243a();
        jn9 jn9VarM5773c = jn9.m5773c(null, this.f29014e);
        nz3[] nz3VarArr = this.f40626b;
        gn9 gn9Var = jn9VarM5773c.f16496a;
        gn9Var.mo4209w(nz3VarArr);
        gn9Var.mo1229z(this.f29015f);
        gn9Var.mo4208v(null);
        gn9Var.mo4199B(this.f40627c);
        gn9Var.mo4200C(this.f40628d);
        return jn9VarM5773c;
    }

    @Override // p000.xm9
    /* JADX INFO: renamed from: f */
    public void mo8782f(nz3 nz3Var) {
        this.f29015f = nz3Var;
    }

    @Override // p000.xm9
    /* JADX INFO: renamed from: h */
    public void mo8783h(nz3 nz3Var) {
        WindowInsets windowInsets = this.f29014e;
        if (windowInsets != null) {
            this.f29014e = windowInsets.replaceSystemWindowInsets(nz3Var.f24592a, nz3Var.f24593b, nz3Var.f24594c, nz3Var.f24595d);
        }
    }

    public qm9(jn9 jn9Var) {
        super(jn9Var);
        this.f29014e = jn9Var.m5774b();
    }
}
