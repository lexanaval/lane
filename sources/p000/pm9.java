package p000;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pm9 {

    /* JADX INFO: renamed from: a */
    public om9 f27526a;

    public pm9(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f27526a = new nm9(AbstractC0709t2.m10030i(i, interpolator, j));
        } else {
            this.f27526a = new km9(i, interpolator, j);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m8453a(View view, nb1 nb1Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(nb1Var != null ? new mm9(nb1Var) : null);
            return;
        }
        PathInterpolator pathInterpolator = km9.f18282e;
        View.OnApplyWindowInsetsListener jm9Var = nb1Var != null ? new jm9(view, nb1Var) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, jm9Var);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(jm9Var);
        }
    }
}
