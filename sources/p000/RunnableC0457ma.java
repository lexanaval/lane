package p000;

import android.os.Build;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* JADX INFO: renamed from: ma */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0457ma implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f21086i;

    public /* synthetic */ RunnableC0457ma(C0888xx c0888xx, int i) {
        this.f21086i = (byte) 2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21086i) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.f4710a;
                return;
            case 1:
                pe5 pe5Var = ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19821U0;
                synchronized (pe5Var) {
                    int i2 = Build.VERSION.SDK_INT;
                    Object[] objArr = pe5Var.f27193a;
                    int i3 = pe5Var.f27194b;
                    int i4 = 0;
                    if (i2 < 30) {
                        while (i4 < i3) {
                            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = (ViewTreeObserverOnGlobalLayoutListenerC0429lj) objArr[i4];
                            boolean showLayoutBounds = viewTreeObserverOnGlobalLayoutListenerC0429lj.getShowLayoutBounds();
                            Class cls = ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19818R0;
                            viewTreeObserverOnGlobalLayoutListenerC0429lj.setShowLayoutBounds(e72.m2822p());
                            if (showLayoutBounds != viewTreeObserverOnGlobalLayoutListenerC0429lj.getShowLayoutBounds()) {
                                viewTreeObserverOnGlobalLayoutListenerC0429lj.post(new RunnableC0135dj(viewTreeObserverOnGlobalLayoutListenerC0429lj, (byte) 2));
                            }
                            i4++;
                        }
                    } else {
                        while (i4 < i3) {
                            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj2 = (ViewTreeObserverOnGlobalLayoutListenerC0429lj) objArr[i4];
                            viewTreeObserverOnGlobalLayoutListenerC0429lj2.post(new RunnableC0135dj(viewTreeObserverOnGlobalLayoutListenerC0429lj2, (byte) 3));
                            i4++;
                        }
                    }
                }
                return;
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m7120a() {
    }
}
