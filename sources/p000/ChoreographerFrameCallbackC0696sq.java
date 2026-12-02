package p000;

import android.view.Choreographer;

/* JADX INFO: renamed from: sq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC0696sq implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ t61 f32724i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f32725j;

    public ChoreographerFrameCallbackC0696sq(t61 t61Var, C0733tq c0733tq, y73 y73Var) {
        this.f32724i = t61Var;
        this.f32725j = y73Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object oq7Var;
        try {
            oq7Var = this.f32725j.mo37c(Long.valueOf(j));
        } catch (Throwable th) {
            oq7Var = new oq7(th);
        }
        this.f32724i.mo913k(oq7Var);
    }
}
