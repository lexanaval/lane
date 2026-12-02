package p000;

import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g42 implements f42, wn9 {

    /* JADX INFO: renamed from: i */
    public static final g42 f10462i = new g42();

    /* JADX INFO: renamed from: j */
    public static final g42 f10463j = new g42();

    @Override // p000.wn9
    /* JADX INFO: renamed from: d */
    public final sn9 mo3691d(Context context, f42 f42Var) {
        WindowManager windowManager = context.isUiContext() ? (WindowManager) context.getSystemService(WindowManager.class) : (WindowManager) context.getApplicationContext().getSystemService(WindowManager.class);
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return new sn9(bounds, windowManager.getCurrentWindowMetrics().getDensity());
    }

    @Override // p000.f42
    /* JADX INFO: renamed from: e */
    public final float mo3302e(Context context) {
        return ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getDensity();
    }
}
