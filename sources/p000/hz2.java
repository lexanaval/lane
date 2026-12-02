package p000;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hz2 {

    /* JADX INFO: renamed from: a */
    public static final int[] f13538a = new int[2];

    /* JADX INFO: renamed from: b */
    public static final Rect f13539b = new Rect();

    /* JADX INFO: renamed from: a */
    public static final uj7 m4796a(View view, View view2) {
        int[] iArr = f13538a;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        view2.getLocationInWindow(iArr);
        int i3 = iArr[0];
        float f = i2 - iArr[1];
        Rect rect = f13539b;
        view.getFocusedRect(rect);
        float f2 = (i - i3) + rect.left;
        return new uj7(f2, rect.top + f, rect.width() + f2, f + rect.top + rect.height());
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m4797b(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof ViewTreeObserverOnGlobalLayoutListenerC0429lj) {
            return ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    /* JADX INFO: renamed from: c */
    public static final Integer m4798c(int i) {
        if (i == 5) {
            return 33;
        }
        if (i == 6) {
            return 130;
        }
        if (i == 3) {
            return 17;
        }
        if (i == 4) {
            return 66;
        }
        if (i == 1) {
            return 2;
        }
        return i == 2 ? 1 : null;
    }

    /* JADX INFO: renamed from: d */
    public static final az2 m4799d(int i) {
        if (i == 1) {
            return new az2(2);
        }
        if (i == 2) {
            return new az2(1);
        }
        if (i == 17) {
            return new az2(3);
        }
        if (i == 33) {
            return new az2(5);
        }
        if (i == 66) {
            return new az2(4);
        }
        if (i != 130) {
            return null;
        }
        return new az2(6);
    }
}
