package p000;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qi1 implements ComponentCallbacks2, ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ ri1 f28846i;

    public qi1(ri1 ri1Var) {
        this.f28846i = ri1Var;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f28846i.m9290f(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        ri1 ri1Var = this.f28846i;
        ri1Var.f30522g.f32762a.clear();
        lo7 lo7Var = ri1Var.f30523h;
        synchronized (lo7Var) {
            lo7Var.f20154a.m1679c();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        ri1 ri1Var = this.f28846i;
        ri1Var.f30522g.f32762a.clear();
        lo7 lo7Var = ri1Var.f30523h;
        synchronized (lo7Var) {
            lo7Var.f20154a.m1679c();
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        this.f28846i.f30535t.f16314c.setValue(Boolean.valueOf(z));
    }
}
