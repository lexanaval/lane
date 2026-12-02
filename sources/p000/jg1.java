package p000;

import android.app.ActionBar;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import com.skiy.lane.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jg1 extends Activity implements mn4 {

    /* JADX INFO: renamed from: i */
    public final qn4 f16181i = new qn4(this, true);

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        if (xj9.m12213b(decorView, keyEvent)) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return super.dispatchKeyEvent(keyEvent);
        }
        onUserInteraction();
        Window window = getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                if (!jo7.f16546t) {
                    try {
                        jo7.f16547u = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                    } catch (NoSuchMethodException unused) {
                    }
                    jo7.f16546t = true;
                }
                Method method = jo7.f16547u;
                boolean zBooleanValue = false;
                if (method != null) {
                    try {
                        Object objInvoke = method.invoke(actionBar, keyEvent);
                        if (objInvoke != null) {
                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                        }
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
                if (zBooleanValue) {
                    return true;
                }
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView2 = window.getDecorView();
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = wj9.f38850d;
            wj9 wj9Var = (wj9) decorView2.getTag(R.id.tag_unhandled_key_event_manager);
            if (wj9Var == null) {
                wj9Var = new wj9();
                wj9Var.f38851a = null;
                wj9Var.f38852b = null;
                wj9Var.f38853c = null;
                decorView2.setTag(R.id.tag_unhandled_key_event_manager, wj9Var);
            }
            if (keyEvent.getAction() == 0) {
                WeakHashMap weakHashMap = wj9Var.f38851a;
                if (weakHashMap != null) {
                    weakHashMap.clear();
                }
                ArrayList arrayList2 = wj9.f38850d;
                if (!arrayList2.isEmpty()) {
                    synchronized (arrayList2) {
                        if (wj9Var.f38851a == null) {
                            wj9Var.f38851a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = wj9.f38850d;
                            View view = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view == null) {
                                arrayList3.remove(size);
                            } else {
                                wj9Var.f38851a.put(view, Boolean.TRUE);
                                for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    wj9Var.f38851a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    }
                }
            }
            View viewM11573a = wj9Var.m11573a(decorView2);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewM11573a != null && !KeyEvent.isModifierKey(keyCode)) {
                    SparseArray sparseArray = wj9Var.f38852b;
                    if (sparseArray == null) {
                        sparseArray = new SparseArray();
                        wj9Var.f38852b = sparseArray;
                    }
                    sparseArray.put(keyCode, new WeakReference(viewM11573a));
                }
            }
            if (viewM11573a != null) {
                return true;
            }
        }
        return keyEvent.dispatch(this, decorView2 != null ? decorView2.getKeyDispatcherState() : null, this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        if (xj9.m12213b(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = jn7.f16491j;
        hn7.m4626b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        this.f16181i.m8806g(en4.f8025k);
        super.onSaveInstanceState(bundle);
    }
}
