package p000;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: gj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0245gj extends C0302i2 {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0429lj f11198l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ te4 f11199m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0429lj f11200n;

    public C0245gj(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, te4 te4Var, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj2) {
        this.f11198l = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        this.f11199m = te4Var;
        this.f11200n = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    @Override // p000.C0302i2
    /* JADX INFO: renamed from: c */
    public final void mo4111c(View view, C0931z2 c0931z2) {
        AccessibilityNodeInfo accessibilityNodeInfo = c0931z2.f42726a;
        this.f13625i.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f11198l;
        ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19833E;
        if (viewOnAttachStateChangeListenerC0689sj.m9862q()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        te4 te4Var = this.f11199m;
        te4 te4VarM10252u = te4Var.m10252u();
        while (true) {
            if (te4VarM10252u == null) {
                te4VarM10252u = null;
                break;
            } else if (te4VarM10252u.f33828N.m4646g(8)) {
                break;
            } else {
                te4VarM10252u = te4VarM10252u.m10252u();
            }
        }
        Integer numValueOf = te4VarM10252u != null ? Integer.valueOf(te4VarM10252u.f33841j) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == viewTreeObserverOnGlobalLayoutListenerC0429lj.getSemanticsOwner().m6008a().f12126f) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        c0931z2.f42727b = iIntValue;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj2 = this.f11200n;
        accessibilityNodeInfo.setParent(viewTreeObserverOnGlobalLayoutListenerC0429lj2, iIntValue);
        int i = te4Var.f33841j;
        int iM262d = viewOnAttachStateChangeListenerC0689sj.f32395J.m262d(i);
        if (iM262d != -1) {
            AbstractC0179er abstractC0179erM1327A = bv4.m1327A(viewTreeObserverOnGlobalLayoutListenerC0429lj.getAndroidViewsHandler$ui(), iM262d);
            if (abstractC0179erM1327A != null) {
                accessibilityNodeInfo.setTraversalBefore(abstractC0179erM1327A);
            } else {
                accessibilityNodeInfo.setTraversalBefore(viewTreeObserverOnGlobalLayoutListenerC0429lj2, iM262d);
            }
            viewTreeObserverOnGlobalLayoutListenerC0429lj.m6849b(i, accessibilityNodeInfo, viewOnAttachStateChangeListenerC0689sj.f32397L);
        }
        int iM262d2 = viewOnAttachStateChangeListenerC0689sj.f32396K.m262d(i);
        if (iM262d2 != -1) {
            AbstractC0179er abstractC0179erM1327A2 = bv4.m1327A(viewTreeObserverOnGlobalLayoutListenerC0429lj.getAndroidViewsHandler$ui(), iM262d2);
            if (abstractC0179erM1327A2 != null) {
                accessibilityNodeInfo.setTraversalAfter(abstractC0179erM1327A2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(viewTreeObserverOnGlobalLayoutListenerC0429lj2, iM262d2);
            }
            viewTreeObserverOnGlobalLayoutListenerC0429lj.m6849b(i, accessibilityNodeInfo, viewOnAttachStateChangeListenerC0689sj.f32398M);
        }
    }
}
