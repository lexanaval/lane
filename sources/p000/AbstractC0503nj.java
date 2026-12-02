package p000;

import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: nj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0503nj {
    /* JADX INFO: renamed from: a */
    public static final void m7585a(h38 h38Var, AccessibilityEvent accessibilityEvent) {
        c38 c38Var = h38Var.f12124d;
        Object objM12116g = c38Var.f3627i.m12116g(l38.f19064M);
        if (objM12116g == null) {
            objM12116g = null;
        }
        lz3 lz3Var = (lz3) objM12116g;
        Object objM12116g2 = c38Var.f3627i.m12116g(l38.f19060I);
        int i = ((dx8) (objM12116g2 != null ? objM12116g2 : null)) != null ? 1 : 0;
        if (lz3Var != null && lz3Var.f20593b) {
            i |= 4;
        }
        if (lz3Var != null && lz3Var.f20592a) {
            i |= 2;
        }
        accessibilityEvent.setTextChangeTypes(accessibilityEvent.getTextChangeTypes() | i);
    }
}
