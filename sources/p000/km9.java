package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.skiy.lane.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class km9 extends om9 {

    /* JADX INFO: renamed from: e */
    public static final PathInterpolator f18282e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: f */
    public static final et2 f18283f = new et2();

    /* JADX INFO: renamed from: g */
    public static final DecelerateInterpolator f18284g = new DecelerateInterpolator(1.5f);

    /* JADX INFO: renamed from: h */
    public static final AccelerateInterpolator f18285h = new AccelerateInterpolator(1.5f);

    /* JADX INFO: renamed from: f */
    public static void m6339f(pm9 pm9Var, View view) {
        nb1 nb1VarM6344k = m6344k(view);
        if (nb1VarM6344k != null) {
            nb1VarM6344k.mo7463d(pm9Var);
            if (nb1VarM6344k.f23494i == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m6339f(pm9Var, viewGroup.getChildAt(i));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m6340g(View view, pm9 pm9Var, jn9 jn9Var, boolean z) {
        nb1 nb1VarM6344k = m6344k(view);
        if (nb1VarM6344k != null) {
            nb1VarM6344k.f23495j = jn9Var;
            if (!z) {
                nb1VarM6344k.mo7464e(pm9Var);
                z = nb1VarM6344k.f23494i == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m6340g(viewGroup.getChildAt(i), pm9Var, jn9Var, z);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m6341h(View view, jn9 jn9Var, List list) {
        nb1 nb1VarM6344k = m6344k(view);
        if (nb1VarM6344k != null) {
            jn9Var = nb1VarM6344k.mo1308f(jn9Var, list);
            if (nb1VarM6344k.f23494i == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m6341h(viewGroup.getChildAt(i), jn9Var, list);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m6342i(View view, pm9 pm9Var, gm9 gm9Var) {
        nb1 nb1VarM6344k = m6344k(view);
        if (nb1VarM6344k != null) {
            nb1VarM6344k.mo1309g(pm9Var, gm9Var);
            if (nb1VarM6344k.f23494i == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m6342i(viewGroup.getChildAt(i), pm9Var, gm9Var);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static WindowInsets m6343j(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    /* JADX INFO: renamed from: k */
    public static nb1 m6344k(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof jm9) {
            return ((jm9) tag).f16457a;
        }
        return null;
    }
}
