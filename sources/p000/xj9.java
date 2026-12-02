package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.skiy.lane.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xj9 {

    /* JADX INFO: renamed from: a */
    public static Field f40499a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f40500b = false;

    /* JADX INFO: renamed from: c */
    public static final oj9 f40501c = new oj9();

    /* JADX INFO: renamed from: a */
    public static void m12212a(View view, jn9 jn9Var) {
        WindowInsets windowInsetsM5774b = jn9Var.m5774b();
        if (windowInsetsM5774b != null) {
            WindowInsets windowInsetsM11044a = Build.VERSION.SDK_INT >= 30 ? vj9.m11044a(view, windowInsetsM5774b) : pj9.m8440a(view, windowInsetsM5774b);
            if (windowInsetsM11044a.equals(windowInsetsM5774b)) {
                return;
            }
            jn9.m5773c(view, windowInsetsM11044a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m12213b(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = wj9.f38850d;
            wj9 wj9Var = (wj9) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            if (wj9Var == null) {
                wj9Var = new wj9();
                wj9Var.f38851a = null;
                wj9Var.f38852b = null;
                wj9Var.f38853c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, wj9Var);
            }
            WeakReference weakReference2 = wj9Var.f38853c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                wj9Var.f38853c = new WeakReference(keyEvent);
                SparseArray sparseArray = wj9Var.f38852b;
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    wj9Var.f38852b = sparseArray;
                }
                if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                    sparseArray.removeAt(iIndexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    px7.m8567c();
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static View.AccessibilityDelegate m12214c(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return uj9.m10740a(view);
        }
        if (f40500b) {
            return null;
        }
        if (f40499a == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f40499a = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f40500b = true;
                return null;
            }
        }
        try {
            Object obj = f40499a.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f40500b = true;
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m12215d(View view, int i) {
        Object tag;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            int i2 = Build.VERSION.SDK_INT;
            Object objM10327a = null;
            if (i2 >= 28) {
                tag = tj9.m10327a(view);
            } else {
                tag = view.getTag(R.id.tag_accessibility_pane_title);
                if (!CharSequence.class.isInstance(tag)) {
                    tag = null;
                }
            }
            boolean z = ((CharSequence) tag) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    List<CharSequence> text = accessibilityEventObtain.getText();
                    if (i2 >= 28) {
                        objM10327a = tj9.m10327a(view);
                    } else {
                        Object tag2 = view.getTag(R.id.tag_accessibility_pane_title);
                        if (CharSequence.class.isInstance(tag2)) {
                            objM10327a = tag2;
                        }
                    }
                    text.add((CharSequence) objM10327a);
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            List<CharSequence> text2 = accessibilityEventObtain2.getText();
            if (i2 >= 28) {
                objM10327a = tj9.m10327a(view);
            } else {
                Object tag3 = view.getTag(R.id.tag_accessibility_pane_title);
                if (CharSequence.class.isInstance(tag3)) {
                    objM10327a = tag3;
                }
            }
            text2.add((CharSequence) objM10327a);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m12216e(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            uj9.m10741b(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m12217f(View view, C0302i2 c0302i2) {
        if (c0302i2 == null && (m12214c(view) instanceof C0265h2)) {
            c0302i2 = new C0302i2();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c0302i2 == null ? null : c0302i2.f13626j);
    }

    /* JADX INFO: renamed from: g */
    public static void m12218g(View view, CharSequence charSequence) {
        Object tag;
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            tj9.m10330d(view, charSequence);
        } else {
            C0302i2 c0302i2 = null;
            if (i >= 28) {
                tag = tj9.m10327a(view);
            } else {
                tag = view.getTag(R.id.tag_accessibility_pane_title);
                if (!CharSequence.class.isInstance(tag)) {
                    tag = null;
                }
            }
            if (!TextUtils.equals((CharSequence) tag, charSequence)) {
                View.AccessibilityDelegate accessibilityDelegateM12214c = m12214c(view);
                if (accessibilityDelegateM12214c != null) {
                    c0302i2 = accessibilityDelegateM12214c instanceof C0265h2 ? ((C0265h2) accessibilityDelegateM12214c).f12060a : new C0302i2(accessibilityDelegateM12214c);
                }
                if (c0302i2 == null) {
                    c0302i2 = new C0302i2();
                }
                m12217f(view, c0302i2);
                view.setTag(R.id.tag_accessibility_pane_title, charSequence);
                m12215d(view, 8);
            }
        }
        oj9 oj9Var = f40501c;
        if (charSequence == null) {
            oj9Var.f25692i.remove(view);
            view.removeOnAttachStateChangeListener(oj9Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(oj9Var);
        } else {
            oj9Var.f25692i.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(oj9Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(oj9Var);
            }
        }
    }
}
