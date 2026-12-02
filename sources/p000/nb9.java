package p000;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nb9 implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: i */
    public final TextureView f23520i;

    /* JADX INFO: renamed from: j */
    public Surface f23521j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob9 f23522k;

    public nb9(ob9 ob9Var, TextureView textureView) {
        SurfaceTexture surfaceTexture;
        this.f23522k = ob9Var;
        this.f23520i = textureView;
        textureView.setSurfaceTextureListener(this);
        if (!textureView.isAvailable() || (surfaceTexture = textureView.getSurfaceTexture()) == null) {
            return;
        }
        onSurfaceTextureAvailable(surfaceTexture, ob9Var.f25161a, ob9Var.f25162b);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int i3;
        ob9 ob9Var = this.f23522k;
        int i4 = ob9Var.f25161a;
        if (i4 > 0 && (i3 = ob9Var.f25162b) > 0) {
            surfaceTexture.setDefaultBufferSize(i4, i3);
        }
        Surface surface = new Surface(surfaceTexture);
        this.f23521j = surface;
        ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = ob9Var.f25164d;
        if (choreographerFrameCallbackC0539oi != null) {
            choreographerFrameCallbackC0539oi.m8020f(surface);
        }
        ob9Var.f25165e = true;
        ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi2 = ob9Var.f25164d;
        if (choreographerFrameCallbackC0539oi2 != null) {
            choreographerFrameCallbackC0539oi2.m8021g(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.f23521j;
        if (surface != null) {
            surface.release();
        }
        this.f23521j = null;
        this.f23522k.m7981a();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        int i3;
        ob9 ob9Var = this.f23522k;
        ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = ob9Var.f25164d;
        if (choreographerFrameCallbackC0539oi != null) {
            int i4 = ob9Var.f25161a;
            if (i4 <= 0 || (i3 = ob9Var.f25162b) <= 0) {
                choreographerFrameCallbackC0539oi.m8021g(i, i2);
            } else {
                surfaceTexture.setDefaultBufferSize(i4, i3);
                ob9Var.f25164d.m8021g(ob9Var.f25161a, ob9Var.f25162b);
            }
            Surface surface = this.f23521j;
            if (surface != null) {
                ob9Var.f25164d.m8020f(surface);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
