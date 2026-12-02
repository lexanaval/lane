package p000;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: renamed from: a3 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0004a3 extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: a */
    public final ct7 f94a;

    public C0004a3(ct7 ct7Var) {
        this.f94a = ct7Var;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        this.f94a.mo2112b(i, new C0931z2(accessibilityNodeInfo), str, bundle);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        C0931z2 c0931z2Mo2120l = this.f94a.mo2120l(i);
        if (c0931z2Mo2120l == null) {
            return null;
        }
        return c0931z2Mo2120l.f42726a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i) {
        this.f94a.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i) {
        C0931z2 c0931z2Mo2121m = this.f94a.mo2121m(i);
        if (c0931z2Mo2121m == null) {
            return null;
        }
        return c0931z2Mo2121m.f42726a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i, int i2, Bundle bundle) {
        return this.f94a.mo2126s(i, i2, bundle);
    }
}
