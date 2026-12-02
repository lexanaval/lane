package p000;

import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m95 extends pp4 implements c95 {

    /* JADX INFO: renamed from: H */
    public static final Method f21071H;

    /* JADX INFO: renamed from: G */
    public vk1 f21072G;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f21071H = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // p000.c95
    /* JADX INFO: renamed from: f */
    public final void mo1631f(b95 b95Var, d95 d95Var) {
        vk1 vk1Var = this.f21072G;
        if (vk1Var != null) {
            vk1Var.mo1631f(b95Var, d95Var);
        }
    }

    @Override // p000.c95
    /* JADX INFO: renamed from: n */
    public final void mo1632n(b95 b95Var, d95 d95Var) {
        vk1 vk1Var = this.f21072G;
        if (vk1Var != null) {
            vk1Var.mo1632n(b95Var, d95Var);
        }
    }
}
