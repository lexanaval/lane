package p000;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jm9 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a */
    public final nb1 f16457a;

    /* JADX INFO: renamed from: b */
    public jn9 f16458b;

    public jm9(View view, nb1 nb1Var) {
        jn9 jn9VarMo8781b;
        this.f16457a = nb1Var;
        Field field = xj9.f40499a;
        jn9 jn9VarM9874a = sj9.m9874a(view);
        if (jn9VarM9874a != null) {
            int i = Build.VERSION.SDK_INT;
            jn9VarMo8781b = (i >= 36 ? new wm9(jn9VarM9874a) : i >= 35 ? new vm9(jn9VarM9874a) : i >= 34 ? new um9(jn9VarM9874a) : i >= 31 ? new tm9(jn9VarM9874a) : i >= 30 ? new sm9(jn9VarM9874a) : i >= 29 ? new rm9(jn9VarM9874a) : new qm9(jn9VarM9874a)).mo8781b();
        } else {
            jn9VarMo8781b = null;
        }
        this.f16458b = jn9VarMo8781b;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.f16458b = jn9.m5773c(view, windowInsets);
            return km9.m6343j(view, windowInsets);
        }
        jn9 jn9VarM5773c = jn9.m5773c(view, windowInsets);
        gn9 gn9Var = jn9VarM5773c.f16496a;
        jn9 jn9VarM9874a = this.f16458b;
        if (jn9VarM9874a == null) {
            Field field = xj9.f40499a;
            jn9VarM9874a = sj9.m9874a(view);
            this.f16458b = jn9VarM9874a;
        }
        if (jn9VarM9874a == null) {
            this.f16458b = jn9VarM5773c;
            return km9.m6343j(view, windowInsets);
        }
        nb1 nb1VarM6344k = km9.m6344k(view);
        if (nb1VarM6344k != null && Objects.equals((jn9) nb1VarM6344k.f23495j, jn9VarM5773c)) {
            return km9.m6343j(view, windowInsets);
        }
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        jn9 jn9Var = this.f16458b;
        int i = 1;
        while (i <= 512) {
            nz3 nz3VarMo1826i = gn9Var.mo1826i(i);
            nz3 nz3VarMo1826i2 = jn9Var.f16496a.mo1826i(i);
            int i2 = nz3VarMo1826i.f24592a;
            int i3 = nz3VarMo1826i.f24595d;
            int i4 = nz3VarMo1826i.f24594c;
            int i5 = nz3VarMo1826i.f24593b;
            int i6 = nz3VarMo1826i2.f24592a;
            int i7 = nz3VarMo1826i2.f24595d;
            int i8 = nz3VarMo1826i2.f24594c;
            int i9 = nz3VarMo1826i2.f24593b;
            boolean z = i2 > i6 || i5 > i9 || i4 > i8 || i3 > i7;
            if (z != (i2 < i6 || i5 < i9 || i4 < i8 || i3 < i7)) {
                if (z) {
                    iArr[0] = iArr[0] | i;
                } else {
                    iArr2[0] = iArr2[0] | i;
                }
            }
            i <<= 1;
            iArr = iArr;
        }
        int i10 = iArr[0];
        int i11 = iArr2[0];
        int i12 = i10 | i11;
        if (i12 == 0) {
            this.f16458b = jn9VarM5773c;
            return km9.m6343j(view, windowInsets);
        }
        jn9 jn9Var2 = this.f16458b;
        if ((i10 & 8) != 0) {
            interpolator = km9.f18282e;
        } else if ((i11 & 8) != 0) {
            interpolator = km9.f18283f;
        } else if ((i10 & 519) != 0) {
            interpolator = km9.f18284g;
        } else {
            interpolator = (i11 & 519) != 0 ? km9.f18285h : null;
        }
        pm9 pm9Var = new pm9(i12, interpolator, (i12 & 8) != 0 ? 160L : 250L);
        pm9Var.f27526a.mo7674e(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(pm9Var.f27526a.mo7671b());
        nz3 nz3VarMo1826i3 = gn9Var.mo1826i(i12);
        nz3 nz3VarMo1826i4 = jn9Var2.f16496a.mo1826i(i12);
        int iMin = Math.min(nz3VarMo1826i3.f24592a, nz3VarMo1826i4.f24592a);
        int i13 = nz3VarMo1826i3.f24593b;
        int i14 = nz3VarMo1826i4.f24593b;
        int iMin2 = Math.min(i13, i14);
        int i15 = nz3VarMo1826i3.f24594c;
        int i16 = nz3VarMo1826i4.f24594c;
        int iMin3 = Math.min(i15, i16);
        int i17 = nz3VarMo1826i3.f24595d;
        int i18 = nz3VarMo1826i4.f24595d;
        gm9 gm9Var = new gm9(nz3.m7781b(iMin, iMin2, iMin3, Math.min(i17, i18)), nz3.m7781b(Math.max(nz3VarMo1826i3.f24592a, nz3VarMo1826i4.f24592a), Math.max(i13, i14), Math.max(i15, i16), Math.max(i17, i18)));
        km9.m6340g(view, pm9Var, jn9VarM5773c, false);
        duration.addUpdateListener(new hm9(pm9Var, jn9VarM5773c, jn9Var2, i12, view));
        duration.addListener(new im9(pm9Var, view));
        e71 e71Var = new e71(view, pm9Var, gm9Var, duration);
        if (view != null) {
            kt5 kt5Var = new kt5(view, e71Var);
            view.getViewTreeObserver().addOnPreDrawListener(kt5Var);
            view.addOnAttachStateChangeListener(kt5Var);
        } else {
            fr2.m3614m("view == null");
        }
        this.f16458b = jn9VarM5773c;
        return km9.m6343j(view, windowInsets);
    }
}
