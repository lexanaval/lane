package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class he3 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f12608a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object oq7Var;
        try {
            oq7Var = new ge3(m4480a(Looper.getMainLooper()));
        } catch (Throwable th) {
            oq7Var = new oq7(th);
        }
        if (oq7Var instanceof oq7) {
            oq7Var = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Handler m4480a(Looper looper) throws IllegalAccessException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 28) {
            Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            objInvoke.getClass();
            return (Handler) objInvoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }
}
