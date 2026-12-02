package p000;

import android.view.View;
import android.view.ViewGroup;
import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kq9 {

    /* JADX INFO: renamed from: a */
    public static final ViewGroup.LayoutParams f18501a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX INFO: renamed from: a */
    public static final hq9 m6376a(AbstractC0041b0 abstractC0041b0, ri1 ri1Var, bh1 bh1Var) {
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj;
        hq9 hq9Var;
        if (xb3.f40046a.compareAndSet(false, true)) {
            f11 f11VarM3814c = fy5.m3814c(1, 6, null);
            e65.m2776G(iz1.m5358e((qo1) C0659rq.f30988u.getValue()), null, null, new x42(f11VarM3814c, (nn1) null, (byte) 8), 3);
            s11 s11Var = new s11(f11VarM3814c, (byte) 25);
            synchronized (sd8.f32154c) {
                sd8.f32160i = xb1.m12074y0(sd8.f32160i, s11Var);
            }
            sd8.m9756c();
        }
        if (abstractC0041b0.getChildCount() > 0) {
            View childAt = abstractC0041b0.getChildAt(0);
            viewTreeObserverOnGlobalLayoutListenerC0429lj = childAt instanceof ViewTreeObserverOnGlobalLayoutListenerC0429lj ? (ViewTreeObserverOnGlobalLayoutListenerC0429lj) childAt : null;
            if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
                viewTreeObserverOnGlobalLayoutListenerC0429lj.setComposeViewContext(ri1Var);
            }
            if (viewTreeObserverOnGlobalLayoutListenerC0429lj == null) {
                viewTreeObserverOnGlobalLayoutListenerC0429lj = new ViewTreeObserverOnGlobalLayoutListenerC0429lj(abstractC0041b0.getContext(), ri1Var);
                abstractC0041b0.addView(viewTreeObserverOnGlobalLayoutListenerC0429lj.getView(), f18501a);
            }
            viewTreeObserverOnGlobalLayoutListenerC0429lj.setComposeViewContext(ri1Var);
            if (abstractC0041b0.getComposeViewContext$ui() != null) {
                ri1Var.m9289e();
                viewTreeObserverOnGlobalLayoutListenerC0429lj.setComposeViewContextIncrementedDuringInit$ui(true);
            }
            Object tag = viewTreeObserverOnGlobalLayoutListenerC0429lj.getTag(R.id.wrapped_composition_tag);
            hq9Var = tag instanceof hq9 ? (hq9) tag : null;
            if (hq9Var == null) {
                hq9Var = new hq9(viewTreeObserverOnGlobalLayoutListenerC0429lj, new hj1(ri1Var.m9287c(), new lb9(viewTreeObserverOnGlobalLayoutListenerC0429lj.getRoot())));
                viewTreeObserverOnGlobalLayoutListenerC0429lj.setTag(R.id.wrapped_composition_tag, hq9Var);
            }
            hq9Var.m4696b(bh1Var);
            viewTreeObserverOnGlobalLayoutListenerC0429lj.setFrameEndScheduler$ui(new jq9(ri1Var.m9287c()));
            return hq9Var;
        }
        abstractC0041b0.removeAllViews();
        viewTreeObserverOnGlobalLayoutListenerC0429lj = null;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj == null) {
            viewTreeObserverOnGlobalLayoutListenerC0429lj = new ViewTreeObserverOnGlobalLayoutListenerC0429lj(abstractC0041b0.getContext(), ri1Var);
            abstractC0041b0.addView(viewTreeObserverOnGlobalLayoutListenerC0429lj.getView(), f18501a);
        }
        viewTreeObserverOnGlobalLayoutListenerC0429lj.setComposeViewContext(ri1Var);
        if (abstractC0041b0.getComposeViewContext$ui() != null) {
            ri1Var.m9289e();
            viewTreeObserverOnGlobalLayoutListenerC0429lj.setComposeViewContextIncrementedDuringInit$ui(true);
        }
        Object tag2 = viewTreeObserverOnGlobalLayoutListenerC0429lj.getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof hq9) {
        }
        if (hq9Var == null) {
            hq9Var = new hq9(viewTreeObserverOnGlobalLayoutListenerC0429lj, new hj1(ri1Var.m9287c(), new lb9(viewTreeObserverOnGlobalLayoutListenerC0429lj.getRoot())));
            viewTreeObserverOnGlobalLayoutListenerC0429lj.setTag(R.id.wrapped_composition_tag, hq9Var);
        }
        hq9Var.m4696b(bh1Var);
        viewTreeObserverOnGlobalLayoutListenerC0429lj.setFrameEndScheduler$ui(new jq9(ri1Var.m9287c()));
        return hq9Var;
    }
}
