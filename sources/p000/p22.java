package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p22 extends qr4 {

    /* JADX INFO: renamed from: b */
    public final Object f26674b = new Object();

    /* JADX INFO: renamed from: c */
    public final ExecutorService f26675c = Executors.newFixedThreadPool(4, new o22());

    /* JADX INFO: renamed from: d */
    public volatile Handler f26676d;

    /* JADX INFO: renamed from: N */
    public static Handler m8291N(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return gn1.m4178b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
