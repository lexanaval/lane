package p000;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.util.Log;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uo8 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35968i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ nl4 f35969j;

    public /* synthetic */ uo8(nl4 nl4Var, byte b) {
        this.f35968i = b;
        this.f35969j = nl4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f35968i;
        nl4 nl4Var = this.f35969j;
        switch (b) {
            case 0:
                synchronized (((float[]) nl4Var.f24025f)) {
                    r00.m9119x(0, 14, (float[]) nl4Var.f24025f, ((j33) nl4Var.f24026g).f15639a);
                    nl4Var.f24020a = false;
                }
                if (nl4Var.f24021b) {
                    return;
                }
                float[] fArr = ((j33) nl4Var.f24026g).f15639a;
                if (fArr[0] <= 0.0f || fArr[1] <= 0.0f) {
                    return;
                }
                try {
                    dr2 dr2Var = (dr2) nl4Var.f24028i;
                    if (dr2Var == null) {
                        dr2Var = new dr2();
                        nl4Var.f24028i = dr2Var;
                        dr2Var.m2449b((Surface) nl4Var.f24027h);
                    }
                    dr2Var.m2448a((j33) nl4Var.f24026g);
                    return;
                } catch (RuntimeException e) {
                    Log.e("LaneAtmosphere", "EGL surface unavailable", e);
                    nl4Var.f24021b = true;
                    return;
                }
            default:
                dr2 dr2Var2 = (dr2) nl4Var.f24028i;
                if (dr2Var2 != null && !z14.m12812k(dr2Var2.f6551a, EGL14.EGL_NO_DISPLAY)) {
                    int[] iArr = dr2Var2.f6555e;
                    if (iArr[0] != 0) {
                        GLES20.glDeleteTextures(1, iArr, 0);
                    }
                    int i = dr2Var2.f6554d;
                    if (i != 0) {
                        GLES20.glDeleteProgram(i);
                    }
                    EGLDisplay eGLDisplay = dr2Var2.f6551a;
                    EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                    EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                    if (!z14.m12812k(dr2Var2.f6553c, EGL14.EGL_NO_SURFACE)) {
                        EGL14.eglDestroySurface(dr2Var2.f6551a, dr2Var2.f6553c);
                    }
                    if (!z14.m12812k(dr2Var2.f6552b, EGL14.EGL_NO_CONTEXT)) {
                        EGL14.eglDestroyContext(dr2Var2.f6551a, dr2Var2.f6552b);
                    }
                    EGL14.eglTerminate(dr2Var2.f6551a);
                    EGL14.eglReleaseThread();
                }
                ((Surface) nl4Var.f24027h).release();
                ((SurfaceTexture) nl4Var.f24022c).release();
                ((HandlerThread) nl4Var.f24023d).quitSafely();
                return;
        }
    }
}
