package p000;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sj9 {
    /* JADX INFO: renamed from: a */
    public static jn9 m9874a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        jn9 jn9VarM5773c = jn9.m5773c(null, rootWindowInsets);
        gn9 gn9Var = jn9VarM5773c.f16496a;
        gn9Var.mo4211y(jn9VarM5773c);
        View rootView = view.getRootView();
        gn9Var.mo1825d(rootView);
        gn9Var.mo3038p(rootView);
        gn9Var.mo3594q();
        return jn9VarM5773c;
    }
}
