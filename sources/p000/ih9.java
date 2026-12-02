package p000;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ih9 extends Animatable2.AnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ w73 f14601a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ w73 f14602b;

    public ih9(w73 w73Var, w73 w73Var2) {
        this.f14601a = w73Var;
        this.f14602b = w73Var2;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        w73 w73Var = this.f14602b;
        if (w73Var != null) {
            w73Var.mo240b();
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        w73 w73Var = this.f14601a;
        if (w73Var != null) {
            w73Var.mo240b();
        }
    }
}
