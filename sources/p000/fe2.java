package p000;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fe2 {

    /* JADX INFO: renamed from: a */
    public static final Method f9265a;

    /* JADX INFO: renamed from: b */
    public static final Method f9266b;

    /* JADX INFO: renamed from: c */
    public static final Method f9267c;

    /* JADX INFO: renamed from: d */
    public static final boolean f9268d;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
            f9265a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            f9266b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
            f9267c = declaredMethod3;
            declaredMethod3.setAccessible(true);
            f9268d = true;
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
}
