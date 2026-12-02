package p000;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.skiy.lane.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: i2 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class C0302i2 {

    /* JADX INFO: renamed from: k */
    public static final View.AccessibilityDelegate f13624k = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: i */
    public final View.AccessibilityDelegate f13625i;

    /* JADX INFO: renamed from: j */
    public final C0265h2 f13626j;

    public C0302i2(View.AccessibilityDelegate accessibilityDelegate) {
        this.f13625i = accessibilityDelegate;
        this.f13626j = new C0265h2(this);
    }

    /* JADX INFO: renamed from: a */
    public ct7 mo4860a(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f13625i.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new ct7(accessibilityNodeProvider, (byte) 2);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void mo4589b(View view, AccessibilityEvent accessibilityEvent) {
        this.f13625i.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: c */
    public void mo4111c(View view, C0931z2 c0931z2) {
        this.f13625i.onInitializeAccessibilityNodeInfo(view, c0931z2.f42726a);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo4590d(View view, int i, Bundle bundle) {
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        for (int i2 = 0; i2 < list.size() && ((AccessibilityNodeInfo.AccessibilityAction) ((C0746u2) list.get(i2)).f34988a).getId() != i; i2++) {
        }
        boolean zPerformAccessibilityAction = this.f13625i.performAccessibilityAction(view, i, bundle);
        if (zPerformAccessibilityAction || i != R.id.accessibility_action_clickable_span || bundle == null) {
            return zPerformAccessibilityAction;
        }
        int i3 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i3)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i4 = 0; clickableSpanArr != null && i4 < clickableSpanArr.length; i4++) {
                if (clickableSpan.equals(clickableSpanArr[i4])) {
                    clickableSpan.onClick(view);
                    return true;
                }
            }
        }
        return false;
    }

    public C0302i2() {
        this(f13624k);
    }
}
