package p000;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nr5 extends oj5 {

    /* JADX INFO: renamed from: c */
    public final OnBackInvokedDispatcher f24275c;

    /* JADX INFO: renamed from: d */
    public final int f24276d;

    /* JADX INFO: renamed from: e */
    public final OnBackInvokedCallback f24277e;

    /* JADX INFO: renamed from: f */
    public boolean f24278f;

    public nr5(OnBackInvokedDispatcher onBackInvokedDispatcher, int i) {
        this.f24275c = onBackInvokedDispatcher;
        this.f24276d = i;
        this.f24277e = Build.VERSION.SDK_INT == 33 ? new C0256gu(this, (byte) 1) : new or5(this);
    }

    @Override // p000.oj5
    /* JADX INFO: renamed from: b */
    public final void mo7698b(boolean z) {
        boolean z2 = this.f24278f;
        OnBackInvokedCallback onBackInvokedCallback = this.f24277e;
        if (z) {
            if (z2) {
                return;
            }
            this.f24275c.registerOnBackInvokedCallback(this.f24276d, onBackInvokedCallback);
            this.f24278f = true;
            return;
        }
        if (z2) {
            this.f24275c.unregisterOnBackInvokedCallback(onBackInvokedCallback);
            this.f24278f = false;
        }
    }
}
