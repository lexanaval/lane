package p000;

import android.os.Trace;
import android.view.MotionEvent;

/* JADX INFO: renamed from: dj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0135dj implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6235i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0429lj f6236j;

    public /* synthetic */ RunnableC0135dj(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, byte b) {
        this.f6235i = b;
        this.f6236j = viewTreeObserverOnGlobalLayoutListenerC0429lj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f6235i;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f6236j;
        switch (b) {
            case 0:
                g00 g00Var = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19889q;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!g00Var.isEmpty()) {
                    try {
                        ((w73) g00Var.removeLast()).mo240b();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                Trace.endSection();
                return;
            case 1:
                viewTreeObserverOnGlobalLayoutListenerC0429lj.f19836F0 = false;
                MotionEvent motionEvent = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.m6843L(motionEvent);
                    return;
                } else {
                    fr2.m3619r("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
            case 2:
                ViewTreeObserverOnGlobalLayoutListenerC0429lj.m6829n(viewTreeObserverOnGlobalLayoutListenerC0429lj.getRoot());
                return;
            default:
                ViewTreeObserverOnGlobalLayoutListenerC0429lj.m6829n(viewTreeObserverOnGlobalLayoutListenerC0429lj.getRoot());
                return;
        }
    }
}
