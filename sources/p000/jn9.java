package p000;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jn9 {

    /* JADX INFO: renamed from: b */
    public static final jn9 f16495b;

    /* JADX INFO: renamed from: a */
    public final gn9 f16496a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            f16495b = en9.f8050x;
        } else if (i >= 30) {
            f16495b = cn9.f4679w;
        } else {
            f16495b = gn9.f11533b;
        }
    }

    public jn9(jn9 jn9Var) {
        if (jn9Var == null) {
            this.f16496a = new gn9(this);
            return;
        }
        gn9 gn9Var = jn9Var.f16496a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 && (gn9Var instanceof fn9)) {
            this.f16496a = new fn9(this, (fn9) gn9Var);
        } else if (i >= 34 && (gn9Var instanceof en9)) {
            this.f16496a = new en9(this, (en9) gn9Var);
        } else if (i >= 31 && (gn9Var instanceof dn9)) {
            this.f16496a = new dn9(this, (dn9) gn9Var);
        } else if (i >= 30 && (gn9Var instanceof cn9)) {
            this.f16496a = new cn9(this, (cn9) gn9Var);
        } else if (i >= 29 && (gn9Var instanceof bn9)) {
            this.f16496a = new bn9(this, (bn9) gn9Var);
        } else if (i >= 28 && (gn9Var instanceof an9)) {
            this.f16496a = new an9(this, (an9) gn9Var);
        } else if (gn9Var instanceof zm9) {
            this.f16496a = new zm9(this, (zm9) gn9Var);
        } else if (gn9Var instanceof ym9) {
            this.f16496a = new ym9(this, (ym9) gn9Var);
        } else {
            this.f16496a = new gn9(this);
        }
        gn9Var.mo4203e(this);
    }

    /* JADX INFO: renamed from: a */
    public static nz3 m5772a(nz3 nz3Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, nz3Var.f24592a - i);
        int iMax2 = Math.max(0, nz3Var.f24593b - i2);
        int iMax3 = Math.max(0, nz3Var.f24594c - i3);
        int iMax4 = Math.max(0, nz3Var.f24595d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? nz3Var : nz3.m7781b(iMax, iMax2, iMax3, iMax4);
    }

    /* JADX INFO: renamed from: c */
    public static jn9 m5773c(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        jn9 jn9Var = new jn9(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = xj9.f40499a;
            jn9 jn9VarM9874a = sj9.m9874a(view);
            gn9 gn9Var = jn9Var.f16496a;
            gn9Var.mo4211y(jn9VarM9874a);
            View rootView = view.getRootView();
            gn9Var.mo1825d(rootView);
            gn9Var.mo3038p(rootView);
            gn9Var.mo3594q();
            gn9Var.mo4198A(view.getWindowSystemUiVisibility());
        }
        return jn9Var;
    }

    /* JADX INFO: renamed from: b */
    public final WindowInsets m5774b() {
        gn9 gn9Var = this.f16496a;
        if (gn9Var instanceof ym9) {
            return ((ym9) gn9Var).f42074c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jn9) {
            return Objects.equals(this.f16496a, ((jn9) obj).f16496a);
        }
        return false;
    }

    public final int hashCode() {
        gn9 gn9Var = this.f16496a;
        if (gn9Var == null) {
            return 0;
        }
        return gn9Var.hashCode();
    }

    public jn9(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.f16496a = new fn9(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.f16496a = new en9(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.f16496a = new dn9(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.f16496a = new cn9(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.f16496a = new bn9(this, windowInsets);
        } else if (i >= 28) {
            this.f16496a = new an9(this, windowInsets);
        } else {
            this.f16496a = new zm9(this, windowInsets);
        }
    }
}
