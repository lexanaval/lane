package p000;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dr2 {

    /* JADX INFO: renamed from: d */
    public int f6554d;

    /* JADX INFO: renamed from: g */
    public final FloatBuffer f6557g;

    /* JADX INFO: renamed from: a */
    public EGLDisplay f6551a = EGL14.EGL_NO_DISPLAY;

    /* JADX INFO: renamed from: b */
    public EGLContext f6552b = EGL14.EGL_NO_CONTEXT;

    /* JADX INFO: renamed from: c */
    public EGLSurface f6553c = EGL14.EGL_NO_SURFACE;

    /* JADX INFO: renamed from: e */
    public final int[] f6555e = new int[1];

    /* JADX INFO: renamed from: f */
    public final int[] f6556f = new int[7];

    public dr2() {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(24).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 3.0f, -1.0f, -1.0f, 3.0f});
        floatBufferAsFloatBuffer.position(0);
        this.f6557g = floatBufferAsFloatBuffer;
    }

    /* JADX INFO: renamed from: c */
    public static final void m2447c(int[] iArr, dr2 dr2Var, int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            GLES20.glAttachShader(dr2Var.f6554d, iGlCreateShader);
            GLES20.glDeleteShader(iGlCreateShader);
        } else {
            String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
            strGlGetShaderInfoLog.getClass();
            b85.m935d(strGlGetShaderInfoLog);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2448a(j33 j33Var) {
        float[] fArr = j33Var.f15639a;
        GLES20.glViewport(0, 0, (int) fArr[0], (int) fArr[1]);
        int i = 0;
        int i2 = 0;
        while (i < 7) {
            int i3 = r00.f29658s[i];
            int i4 = i2 + i3;
            boolean z = false;
            for (int i5 = i2; i5 < i4; i5++) {
                float[] fArr2 = j33Var.f15640b;
                float f = fArr2[i5];
                float f2 = fArr[i5];
                if (f != f2) {
                    fArr2[i5] = f2;
                    z = true;
                }
            }
            if (z) {
                int[] iArr = this.f6556f;
                if (i3 == 2) {
                    GLES20.glUniform2fv(iArr[i], 1, fArr, i2);
                } else if (i3 == 3) {
                    GLES20.glUniform3fv(iArr[i], 1, fArr, i2);
                } else if (i3 == 4) {
                    GLES20.glUniform4fv(iArr[i], 1, fArr, i2);
                }
            }
            i++;
            i2 = i4;
        }
        GLES20.glDrawArrays(4, 0, 3);
        if (EGL14.eglSwapBuffers(this.f6551a, this.f6553c)) {
            return;
        }
        fr2.m3619r("Check failed.");
    }

    /* JADX INFO: renamed from: b */
    public final void m2449b(Surface surface) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f6551a = eGLDisplayEglGetDisplay;
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, null, 0, null, 0)) {
            fr2.m3619r("Check failed.");
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        if (!EGL14.eglChooseConfig(this.f6551a, new int[]{12352, 4, 12339, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344}, 0, eGLConfigArr, 0, 1, iArr, 0) || iArr[0] <= 0) {
            fr2.m3619r("Check failed.");
            return;
        }
        this.f6552b = EGL14.eglCreateContext(this.f6551a, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.f6551a, eGLConfigArr[0], surface, new int[]{12344}, 0);
        this.f6553c = eGLSurfaceEglCreateWindowSurface;
        if (!EGL14.eglMakeCurrent(this.f6551a, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, this.f6552b)) {
            fr2.m3619r("Check failed.");
            return;
        }
        this.f6554d = GLES20.glCreateProgram();
        m2447c(iArr, this, 35633, "attribute vec2 xy; void main(){gl_Position=vec4(xy,0.0,1.0);}");
        m2447c(iArr, this, 35632, (String) rj4.f30644a.getValue());
        GLES20.glBindAttribLocation(this.f6554d, 0, "xy");
        GLES20.glLinkProgram(this.f6554d);
        GLES20.glGetProgramiv(this.f6554d, 35714, iArr, 0);
        int i = iArr[0];
        int i2 = this.f6554d;
        if (i == 0) {
            String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(i2);
            strGlGetProgramInfoLog.getClass();
            b85.m935d(strGlGetProgramInfoLog);
            return;
        }
        GLES20.glUseProgram(i2);
        int[] iArr2 = this.f6555e;
        GLES20.glGenTextures(1, iArr2, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iArr2[0]);
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, 10240, 9728);
        GLES20.glTexParameteri(3553, 10242, 10497);
        GLES20.glTexParameteri(3553, 10243, 10497);
        rp8 rp8Var = ea8.f7392a;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(((byte[]) rp8Var.getValue()).length);
        byteBufferAllocateDirect.put((byte[]) rp8Var.getValue());
        byteBufferAllocateDirect.position(0);
        GLES20.glTexImage2D(3553, 0, 6406, 128, 128, 0, 6406, 5121, byteBufferAllocateDirect);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f6554d, "lattice"), 0);
        int[] iArr3 = this.f6556f;
        int length = iArr3.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr3[i3] = GLES20.glGetUniformLocation(this.f6554d, r00.f29657r[i3]);
        }
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 0, (Buffer) this.f6557g);
    }
}
