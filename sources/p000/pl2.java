package p000;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pl2 extends ol2 {
    @Override // p000.nl2, p000.ll2
    /* JADX INFO: renamed from: b */
    public void mo6884b(sp8 sp8Var, sp8 sp8Var2, Window window, View view, boolean z, boolean z2) {
        vz4 ln9Var;
        sp8Var.getClass();
        sp8Var2.getClass();
        window.getClass();
        view.getClass();
        yy4.m12768v(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            int i = 0;
            while (true) {
                if (!(i < viewGroup.getChildCount())) {
                    break;
                }
                int i2 = i + 1;
                View childAt = viewGroup.getChildAt(i);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                Object tag = childAt.getTag();
                if (tag instanceof List) {
                    List list = (List) tag;
                    if (list.size() == 4 && (list.get(0) instanceof mc1)) {
                        Iterator it = ((Iterable) tag).iterator();
                        while (it.hasNext()) {
                            it.next();
                        }
                        break;
                    }
                }
                i = i2;
            }
        }
        window.setNavigationBarContrastEnforced(true);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            ln9Var = new mn9(window);
        } else {
            ln9Var = i3 >= 30 ? new ln9(window) : new kn9(window);
        }
        ln9Var.mo6357G(!z);
        ln9Var.mo6356F(!z2);
    }
}
