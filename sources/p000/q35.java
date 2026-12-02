package p000;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.TextureView;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q35 implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ r35 f28306i;

    public q35(r35 r35Var) {
        this.f28306i = r35Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        r35 r35Var = this.f28306i;
        if (r35Var.f29884A == surfaceHolder && r35Var.m9178p()) {
            if (r35Var.m9177o() >= 8) {
                r35Var.m9170g(new x25(this, i2, i3, (byte) 3));
            }
            r35Var.m9183y(i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        r35 r35Var = this.f28306i;
        if (r35Var.f29884A != surfaceHolder) {
            return;
        }
        r35Var.f29917z = surfaceHolder.getSurface();
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        r35Var.m9163K(r35Var.f29917z, surfaceFrame.width(), surfaceFrame.height());
        r35Var.m9183y(surfaceFrame.width(), surfaceFrame.height());
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        r35 r35Var = this.f28306i;
        if (r35Var.f29884A != surfaceHolder) {
            return;
        }
        r35Var.f29917z = null;
        r35Var.m9163K(null, 0, 0);
        r35Var.m9183y(0, 0);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
