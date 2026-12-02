package p000;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class wv8 {
    /* JADX INFO: renamed from: a */
    public static int m11682a(int i, int i2, List list) {
        return (list.hashCode() + i) * i2;
    }

    /* JADX INFO: renamed from: b */
    public static int m11683b(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    /* JADX INFO: renamed from: c */
    public static int m11684c(int i, String str, int i2) {
        return (str.hashCode() + i) * i2;
    }

    /* JADX INFO: renamed from: d */
    public static int m11685d(lx8 lx8Var, int i, int i2) {
        return (lx8Var.hashCode() + i) * i2;
    }

    /* JADX INFO: renamed from: e */
    public static String m11686e(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: f */
    public static String m11687f(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    /* JADX INFO: renamed from: g */
    public static void m11688g(p91 p91Var, r99 r99Var, ho3 ho3Var) {
        ho3Var.m4635a(new n99(p91Var, r99Var));
    }

    /* JADX INFO: renamed from: h */
    public static void m11689h(lb5 lb5Var, float f, k93 k93Var, boolean z) {
        xo4.m12268c(k93Var, ob8.m7964h(lb5Var, f));
        k93Var.m6090p(z);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m11690i(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            }
            if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else if (autoCloseable instanceof MediaDrm) {
                ((MediaDrm) autoCloseable).release();
                return;
            } else {
                px7.m8572i();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m11691j(String str, int i, String str2, ab9 ab9Var) {
        db9.m2295b(ab9Var, str2.concat(kb1.m6164f(i, String.valueOf(str))));
    }

    /* JADX INFO: renamed from: k */
    public static void m11692k(String str, String str2, String str3, ab9 ab9Var) {
        db9.m2295b(ab9Var, str + str2 + str3);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m11693l(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            }
            if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else if (autoCloseable instanceof MediaDrm) {
                ((MediaDrm) autoCloseable).release();
                return;
            } else {
                px7.m8572i();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }
}
