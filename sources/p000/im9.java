package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class im9 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ pm9 f14871a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f14872b;

    public im9(pm9 pm9Var, View view) {
        this.f14871a = pm9Var;
        this.f14872b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        pm9 pm9Var = this.f14871a;
        pm9Var.f27526a.mo7674e(1.0f);
        km9.m6339f(pm9Var, this.f14872b);
    }
}
