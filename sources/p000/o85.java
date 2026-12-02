package p000;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o85 implements SurfaceHolder {

    /* JADX INFO: renamed from: a */
    public final Surface f24988a;

    /* JADX INFO: renamed from: b */
    public final Rect f24989b;

    /* JADX INFO: renamed from: c */
    public SurfaceHolder.Callback f24990c;

    public o85(Surface surface, int i, int i2) {
        Rect rect = new Rect();
        this.f24989b = rect;
        this.f24988a = surface;
        rect.set(0, 0, i, i2);
    }

    @Override // android.view.SurfaceHolder
    public final void addCallback(SurfaceHolder.Callback callback) {
        this.f24990c = callback;
    }

    @Override // android.view.SurfaceHolder
    public final Surface getSurface() {
        return this.f24988a;
    }

    @Override // android.view.SurfaceHolder
    public final Rect getSurfaceFrame() {
        return this.f24989b;
    }

    @Override // android.view.SurfaceHolder
    public final boolean isCreating() {
        return false;
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.SurfaceHolder
    public final void removeCallback(SurfaceHolder.Callback callback) {
        if (this.f24990c == callback) {
            this.f24990c = null;
        }
    }

    @Override // android.view.SurfaceHolder
    public final void setFixedSize(int i, int i2) {
        this.f24989b.set(0, 0, i, i2);
        SurfaceHolder.Callback callback = this.f24990c;
        if (callback != null) {
            callback.surfaceChanged(this, 1, i, i2);
        }
    }

    @Override // android.view.SurfaceHolder
    public final Canvas lockCanvas(Rect rect) {
        throw new UnsupportedOperationException();
    }

    public o85(Surface surface) {
        this.f24989b = new Rect();
        this.f24988a = surface;
    }

    @Override // android.view.SurfaceHolder
    public final void setSizeFromLayout() {
    }

    @Override // android.view.SurfaceHolder
    public final void setFormat(int i) {
    }

    @Override // android.view.SurfaceHolder
    public final void setKeepScreenOn(boolean z) {
    }

    @Override // android.view.SurfaceHolder
    public final void setType(int i) {
    }

    @Override // android.view.SurfaceHolder
    public final void unlockCanvasAndPost(Canvas canvas) {
    }
}
