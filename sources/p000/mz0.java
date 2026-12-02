package p000;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mz0 implements lz0, wn9 {

    /* JADX INFO: renamed from: i */
    public static final mz0 f23023i = new mz0();

    /* JADX INFO: renamed from: j */
    public static final mz0 f23024j = new mz0();

    @Override // p000.lz0
    /* JADX INFO: renamed from: a */
    public final Rect mo3689a(Activity activity) {
        Rect bounds = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return bounds;
    }

    @Override // p000.wn9
    /* JADX INFO: renamed from: d */
    public final sn9 mo3691d(Context context, f42 f42Var) {
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        float f = context.getResources().getDisplayMetrics().density;
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return new sn9(bounds, f);
    }
}
