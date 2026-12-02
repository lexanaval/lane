package p000;

import android.hardware.display.DisplayManager;
import android.view.Display;

/* JADX INFO: renamed from: ni */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0502ni implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ChoreographerFrameCallbackC0539oi f23841a;

    public C0502ni(ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi) {
        this.f23841a = choreographerFrameCallbackC0539oi;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = this.f23841a;
        Display display = choreographerFrameCallbackC0539oi.f25436x;
        if (display == null || choreographerFrameCallbackC0539oi.f25403A || display.getDisplayId() != i) {
            return;
        }
        this.f23841a.m8031q(display);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
