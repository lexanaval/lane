package p000;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rj9 {
    /* JADX INFO: renamed from: a */
    public static void m9301a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    /* JADX INFO: renamed from: b */
    public static jn9 m9302b(View view, jn9 jn9Var, Rect rect) {
        WindowInsets windowInsetsM5774b = jn9Var.m5774b();
        if (windowInsetsM5774b != null) {
            return jn9.m5773c(view, view.computeSystemWindowInsets(windowInsetsM5774b, rect));
        }
        rect.setEmpty();
        return jn9Var;
    }

    /* JADX INFO: renamed from: c */
    public static void m9303c(View view, mr5 mr5Var) {
        qj9 qj9Var = mr5Var != null ? new qj9(view, mr5Var) : null;
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, qj9Var);
        }
        if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
            return;
        }
        if (qj9Var != null) {
            view.setOnApplyWindowInsetsListener(qj9Var);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        }
    }
}
