package p000;

import android.view.MotionEvent;
import java.util.HashMap;

/* JADX INFO: renamed from: zq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0955zq implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43741i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ak9 f43742j;

    public /* synthetic */ C0955zq(ak9 ak9Var, byte b) {
        this.f43741i = b;
        this.f43742j = ak9Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        boolean zDispatchTouchEvent;
        byte b = this.f43741i;
        dc9 dc9Var = dc9.f5870a;
        ak9 ak9Var = this.f43742j;
        switch (b) {
            case 0:
                ak9Var.f8241y = (y73) obj;
                return dc9Var;
            case 1:
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = (ViewTreeObserverOnGlobalLayoutListenerC0429lj) obj;
                if (!(viewTreeObserverOnGlobalLayoutListenerC0429lj instanceof ViewTreeObserverOnGlobalLayoutListenerC0429lj)) {
                    viewTreeObserverOnGlobalLayoutListenerC0429lj = null;
                }
                if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.getAndroidViewsHandler$ui().removeViewInLayout(ak9Var);
                    HashMap<te4, AbstractC0179er> layoutNodeToHolder = viewTreeObserverOnGlobalLayoutListenerC0429lj.getAndroidViewsHandler$ui().getLayoutNodeToHolder();
                    o99.m7876v(layoutNodeToHolder).remove(viewTreeObserverOnGlobalLayoutListenerC0429lj.getAndroidViewsHandler$ui().getHolderToLayoutNode().remove(ak9Var));
                    ak9Var.setImportantForAccessibility(0);
                }
                ak9Var.removeAllViewsInLayout();
                return dc9Var;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                switch (motionEvent.getActionMasked()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        zDispatchTouchEvent = ak9Var.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = ak9Var.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
