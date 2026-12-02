package p000;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qj9 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a */
    public jn9 f28908a = null;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f28909b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ mr5 f28910c;

    public qj9(View view, mr5 mr5Var) {
        this.f28909b = view;
        this.f28910c = mr5Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        jn9 jn9VarM5773c = jn9.m5773c(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        mr5 mr5Var = this.f28910c;
        if (i < 30) {
            rj9.m9301a(windowInsets, this.f28909b);
            if (jn9VarM5773c.equals(this.f28908a)) {
                return mr5Var.mo3145i(view, jn9VarM5773c).m5774b();
            }
        }
        this.f28908a = jn9VarM5773c;
        jn9 jn9VarMo3145i = mr5Var.mo3145i(view, jn9VarM5773c);
        if (i >= 30) {
            return jn9VarMo3145i.m5774b();
        }
        Field field = xj9.f40499a;
        view.requestApplyInsets();
        return jn9VarMo3145i.m5774b();
    }
}
