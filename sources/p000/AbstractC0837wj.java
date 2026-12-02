package p000;

import android.app.ForegroundServiceStartNotAllowedException;
import android.view.ScrollCaptureSession;
import android.view.translation.ViewTranslationResponse;

/* JADX INFO: renamed from: wj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0837wj {
    /* JADX INFO: renamed from: i */
    public static /* bridge */ /* synthetic */ ScrollCaptureSession m11551i(Object obj) {
        return (ScrollCaptureSession) obj;
    }

    /* JADX INFO: renamed from: m */
    public static /* bridge */ /* synthetic */ ViewTranslationResponse m11555m(Object obj) {
        return (ViewTranslationResponse) obj;
    }

    /* JADX INFO: renamed from: y */
    public static /* bridge */ /* synthetic */ boolean m11567y(IllegalStateException illegalStateException) {
        return illegalStateException instanceof ForegroundServiceStartNotAllowedException;
    }

    /* JADX INFO: renamed from: z */
    public static /* bridge */ /* synthetic */ boolean m11568z(Throwable th) {
        return th instanceof ForegroundServiceStartNotAllowedException;
    }
}
