package p000;

import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class y61 {
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ LinearGradient m12461c(float f, float f2, float f3, float f4, long[] jArr, float[] fArr, Shader.TileMode tileMode) {
        return new LinearGradient(f, f2, f3, f4, jArr, fArr, tileMode);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ RadialGradient m12462d(float f, float f2, float f3, long[] jArr, float[] fArr, Shader.TileMode tileMode) {
        return new RadialGradient(f, f2, f3, jArr, fArr, tileMode);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ SweepGradient m12464f(float f, float f2, long[] jArr, float[] fArr) {
        return new SweepGradient(f, f2, jArr, fArr);
    }

    /* JADX INFO: renamed from: g */
    public static /* bridge */ /* synthetic */ ContentCaptureSession m12465g(Object obj) {
        return (ContentCaptureSession) obj;
    }
}
