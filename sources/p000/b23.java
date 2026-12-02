package p000;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b23 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1968i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ViewOnTouchListenerC0377k4 f1969j;

    public /* synthetic */ b23(ViewOnTouchListenerC0377k4 viewOnTouchListenerC0377k4, byte b) {
        this.f1968i = b;
        this.f1969j = viewOnTouchListenerC0377k4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f1968i;
        ViewOnTouchListenerC0377k4 viewOnTouchListenerC0377k4 = this.f1969j;
        switch (b) {
            case 0:
                ViewParent parent = viewOnTouchListenerC0377k4.f17245l.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                viewOnTouchListenerC0377k4.m6010a();
                View view = viewOnTouchListenerC0377k4.f17245l;
                if (view.isEnabled() && !view.isLongClickable() && viewOnTouchListenerC0377k4.m6012c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    viewOnTouchListenerC0377k4.f17248o = true;
                    break;
                }
                break;
        }
    }
}
