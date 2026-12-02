package p000;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zn9 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ View f43658i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ oj7 f43659j;

    public zn9(View view, oj7 oj7Var) {
        this.f43658i = view;
        this.f43659j = oj7Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f43658i.removeOnAttachStateChangeListener(this);
        this.f43659j.m8058x();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
