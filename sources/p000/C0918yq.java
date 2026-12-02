package p000;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: yq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0918yq implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42216i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ak9 f42217j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ te4 f42218k;

    public /* synthetic */ C0918yq(ak9 ak9Var, te4 te4Var, byte b) {
        this.f42216i = b;
        this.f42217j = ak9Var;
        this.f42218k = te4Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        WindowInsets windowInsetsM5774b;
        byte b = this.f42216i;
        dc9 dc9Var = dc9.f5870a;
        te4 te4Var = this.f42218k;
        ak9 ak9Var = this.f42217j;
        switch (b) {
            case 0:
                C0860x5.m11836E(ak9Var, te4Var);
                ak9Var.f8227k.f19847L = true;
                int[] iArr = ak9Var.f8238v;
                int i = iArr[0];
                int i2 = iArr[1];
                View view = ak9Var.f8226j;
                view.getLocationOnScreen(iArr);
                long j = ak9Var.f8239w;
                long jMo642k = ((be4) obj).mo642k();
                ak9Var.f8239w = jMo642k;
                jn9 jn9Var = ak9Var.f8240x;
                if (jn9Var != null && ((i != iArr[0] || i2 != iArr[1] || !x04.m11749a(j, jMo642k)) && (windowInsetsM5774b = ak9Var.m3146k(jn9Var).m5774b()) != null)) {
                    view.dispatchApplyWindowInsets(windowInsetsM5774b);
                }
                break;
            case 1:
                View view2 = ak9Var.f8226j;
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = (ViewTreeObserverOnGlobalLayoutListenerC0429lj) obj;
                if (!(viewTreeObserverOnGlobalLayoutListenerC0429lj instanceof ViewTreeObserverOnGlobalLayoutListenerC0429lj)) {
                    viewTreeObserverOnGlobalLayoutListenerC0429lj = null;
                }
                if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.getAndroidViewsHandler$ui().getHolderToLayoutNode().put(ak9Var, te4Var);
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.getAndroidViewsHandler$ui().addView(ak9Var);
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.getAndroidViewsHandler$ui().getLayoutNodeToHolder().put(te4Var, ak9Var);
                    ak9Var.setImportantForAccessibility(1);
                    xj9.m12217f(ak9Var, new C0245gj(viewTreeObserverOnGlobalLayoutListenerC0429lj, te4Var, viewTreeObserverOnGlobalLayoutListenerC0429lj));
                }
                if (view2.getParent() != ak9Var) {
                    ak9Var.addView(view2);
                }
                break;
            default:
                C0860x5.m11836E(ak9Var, te4Var);
                break;
        }
        return dc9Var;
    }
}
