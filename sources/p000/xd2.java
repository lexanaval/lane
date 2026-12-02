package p000;

import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xd2 implements Drawable.Callback {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ yd2 f40130i;

    public xd2(yd2 yd2Var) {
        this.f40130i = yd2Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        drawable.getClass();
        yd2 yd2Var = this.f40130i;
        ky5 ky5Var = yd2Var.f41703o;
        ky5Var.setValue(Integer.valueOf(((Number) ky5Var.getValue()).intValue() + 1));
        yd2Var.f41704p.setValue(new ib8(zd2.m12918a(yd2Var.f41702n)));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        drawable.getClass();
        runnable.getClass();
        ((Handler) zd2.f43179a.getValue()).postAtTime(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        drawable.getClass();
        runnable.getClass();
        ((Handler) zd2.f43179a.getValue()).removeCallbacks(runnable);
    }
}
