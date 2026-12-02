package p000;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: yi */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0910yi implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41895i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0429lj f41896j;

    public /* synthetic */ C0910yi(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, byte b) {
        this.f41895i = b;
        this.f41896j = viewTreeObserverOnGlobalLayoutListenerC0429lj;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f41895i;
        dc9 dc9Var = dc9.f5870a;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f41896j;
        switch (b) {
            case 0:
                return new C0322in(viewTreeObserverOnGlobalLayoutListenerC0429lj, viewTreeObserverOnGlobalLayoutListenerC0429lj.getTextInputService(), (zo1) obj);
            case 1:
                w73 w73Var = (w73) obj;
                Handler handler = viewTreeObserverOnGlobalLayoutListenerC0429lj.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    w73Var.mo240b();
                } else {
                    Handler handler2 = viewTreeObserverOnGlobalLayoutListenerC0429lj.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC0134di(w73Var, (byte) 2));
                    }
                }
                return dc9Var;
            case 2:
                ((mz2) viewTreeObserverOnGlobalLayoutListenerC0429lj.getFocusOwner()).m7377h(((az2) obj).f1869a, false);
                return dc9Var;
            case 3:
                return viewTreeObserverOnGlobalLayoutListenerC0429lj.getSavedStateRegistry();
            case 4:
                return Boolean.valueOf(viewTreeObserverOnGlobalLayoutListenerC0429lj.getScrollCaptureInProgress());
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return viewTreeObserverOnGlobalLayoutListenerC0429lj.getInputModeManager();
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return viewTreeObserverOnGlobalLayoutListenerC0429lj.getTextInputService();
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return viewTreeObserverOnGlobalLayoutListenerC0429lj.getSoftwareKeyboardController();
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return viewTreeObserverOnGlobalLayoutListenerC0429lj.getTextToolbar();
            default:
                return viewTreeObserverOnGlobalLayoutListenerC0429lj.getPointerIconService();
        }
    }
}
