package p000;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import com.skiy.lane.R;

/* JADX INFO: renamed from: sl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0691sl implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32506i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f32507j;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0691sl(Object obj, byte b) {
        this.f32506i = b;
        this.f32507j = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f32506i) {
            case 0:
                C0728tl c0728tl = (C0728tl) this.f32507j;
                Context context = view.getContext();
                if (!c0728tl.f34334d) {
                    context.getApplicationContext().registerComponentCallbacks(c0728tl.f34336f);
                    c0728tl.f34334d = true;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.f32506i;
        Object obj = this.f32507j;
        switch (b) {
            case 0:
                C0728tl c0728tl = (C0728tl) obj;
                Context context = view.getContext();
                if (c0728tl.f34334d) {
                    context.getApplicationContext().unregisterComponentCallbacks(c0728tl.f34336f);
                    c0728tl.f34334d = false;
                }
                c0728tl.m10334d();
                break;
            case 1:
                g71 g71Var = (g71) obj;
                ViewTreeObserver viewTreeObserver = g71Var.f10650F;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        g71Var.f10650F = view.getViewTreeObserver();
                    }
                    g71Var.f10650F.removeGlobalOnLayoutListener(g71Var.f10660q);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                zf8 zf8Var = (zf8) obj;
                ViewTreeObserver viewTreeObserver2 = zf8Var.f43316w;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        zf8Var.f43316w = view.getViewTreeObserver();
                    }
                    zf8Var.f43316w.removeGlobalOnLayoutListener(zf8Var.f43310q);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 3:
                AbstractC0041b0 abstractC0041b0 = (AbstractC0041b0) obj;
                for (Object obj2 : d48.m2224E0(ck9.f4586p, abstractC0041b0.getParent())) {
                    if (obj2 instanceof View) {
                        View view2 = (View) obj2;
                        view2.getClass();
                        Object tag = view2.getTag(R.id.is_pooling_container_tag);
                        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                        if (bool != null ? bool.booleanValue() : false) {
                            break;
                        }
                    }
                }
                abstractC0041b0.m727e();
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((xf8) obj).mo895i(null);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m9885a(View view) {
    }

    /* JADX INFO: renamed from: b */
    private final void m9886b(View view) {
    }

    /* JADX INFO: renamed from: c */
    private final void m9887c(View view) {
    }

    /* JADX INFO: renamed from: d */
    private final void m9888d(View view) {
    }
}
