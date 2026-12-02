package p000;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.TextureView;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ao4 extends TextureView implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: i */
    public final j33 f1397i;

    /* JADX INFO: renamed from: j */
    public nl4 f1398j;

    public ao4(Context context) {
        super(context);
        this.f1397i = new j33();
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m520a(v80 v80Var, y80 y80Var, long j) {
        v80Var.getClass();
        this.f1397i.m5500a(getWidth(), getHeight(), v80Var, y80Var, j);
        nl4 nl4Var = this.f1398j;
        if (nl4Var != null) {
            nl4Var.m7622n(this.f1397i.f15639a);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        surfaceTexture.getClass();
        this.f1398j = new nl4(surfaceTexture);
        onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
        nl4 nl4Var = this.f1398j;
        if (nl4Var != null) {
            Handler handler = (Handler) nl4Var.f24024e;
            handler.removeCallbacks((uo8) nl4Var.f24029j);
            handler.post(new uo8(nl4Var, (byte) 1));
        }
        this.f1398j = null;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        surfaceTexture.getClass();
        float[] fArr = this.f1397i.f15639a;
        fArr[0] = i;
        fArr[1] = i2;
        nl4 nl4Var = this.f1398j;
        if (nl4Var != null) {
            nl4Var.m7622n(fArr);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
    }
}
