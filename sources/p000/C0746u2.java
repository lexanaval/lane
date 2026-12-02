package p000;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: u2 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0746u2 {

    /* JADX INFO: renamed from: c */
    public static final C0746u2 f34980c;

    /* JADX INFO: renamed from: d */
    public static final C0746u2 f34981d;

    /* JADX INFO: renamed from: e */
    public static final C0746u2 f34982e;

    /* JADX INFO: renamed from: f */
    public static final C0746u2 f34983f;

    /* JADX INFO: renamed from: g */
    public static final C0746u2 f34984g;

    /* JADX INFO: renamed from: h */
    public static final C0746u2 f34985h;

    /* JADX INFO: renamed from: i */
    public static final C0746u2 f34986i;

    /* JADX INFO: renamed from: j */
    public static final C0746u2 f34987j;

    /* JADX INFO: renamed from: a */
    public final Object f34988a;

    /* JADX INFO: renamed from: b */
    public final int f34989b;

    /* JADX WARN: Code duplicated, block: B:62:0x020a  */
    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        new C0746u2(null, 1, null, null);
        new C0746u2(null, 2, null, null);
        new C0746u2(null, 4, null, null);
        new C0746u2(null, 8, null, null);
        new C0746u2(null, 16, null, null);
        new C0746u2(null, 32, null, null);
        f34980c = new C0746u2(null, 64, null, null);
        f34981d = new C0746u2(null, 128, null, null);
        new C0746u2(null, 256, null, AbstractC0155e3.class);
        new C0746u2(null, 512, null, AbstractC0155e3.class);
        new C0746u2(null, 1024, null, AbstractC0192f3.class);
        new C0746u2(null, 2048, null, AbstractC0192f3.class);
        f34982e = new C0746u2(null, 4096, null, null);
        f34983f = new C0746u2(null, 8192, null, null);
        new C0746u2(null, 16384, null, null);
        new C0746u2(null, 32768, null, null);
        new C0746u2(null, 65536, null, null);
        new C0746u2(null, 131072, null, AbstractC0338j3.class);
        new C0746u2(null, 262144, null, null);
        new C0746u2(null, 524288, null, null);
        new C0746u2(null, 1048576, null, null);
        new C0746u2(null, 2097152, null, AbstractC0376k3.class);
        new C0746u2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null);
        new C0746u2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, AbstractC0266h3.class);
        f34984g = new C0746u2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null);
        f34985h = new C0746u2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null);
        f34986i = new C0746u2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null);
        f34987j = new C0746u2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null);
        int i = Build.VERSION.SDK_INT;
        new C0746u2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null);
        new C0746u2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null);
        new C0746u2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null);
        new C0746u2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null);
        new C0746u2(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null);
        new C0746u2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, AbstractC0303i3.class);
        new C0746u2(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, AbstractC0229g3.class);
        new C0746u2(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null);
        new C0746u2(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null);
        new C0746u2(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null);
        new C0746u2(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null);
        new C0746u2(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null);
        new C0746u2(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null);
        new C0746u2(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null);
        new C0746u2(i >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null);
        new C0746u2(i >= 34 ? AbstractC0337j2.m5476c() : null, R.id.accessibilityActionScrollInDirection, null, null);
        int i2 = l11.f18900a;
        if (i < 36) {
            accessibilityAction = null;
        } else {
            if ((i < 36 ? i * 100000 : Build.VERSION.SDK_INT_FULL) >= 3600001) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_EXTENDED_SELECTION;
            } else {
                accessibilityAction = null;
            }
        }
        new C0746u2(accessibilityAction, R.id.ALT, null, null);
    }

    public C0746u2(Object obj, int i, String str, Class cls) {
        this.f34989b = i;
        if (obj == null) {
            this.f34988a = new AccessibilityNodeInfo.AccessibilityAction(i, str);
        } else {
            this.f34988a = obj;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0746u2)) {
            return false;
        }
        Object obj2 = ((C0746u2) obj).f34988a;
        Object obj3 = this.f34988a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f34988a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strM12856c = C0931z2.m12856c(this.f34989b);
        if (strM12856c.equals("ACTION_UNKNOWN")) {
            Object obj = this.f34988a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strM12856c = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strM12856c);
        return sb.toString();
    }

    public C0746u2(int i, String str) {
        this(null, i, str, null);
    }
}
