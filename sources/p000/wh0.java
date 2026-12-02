package p000;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wh0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f38722a;

    /* JADX INFO: renamed from: b */
    public boolean f38723b;

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList f38724c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ byte f38725d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f38726e;

    public wh0(boolean z) {
        this.f38722a = new ArrayList();
        this.f38723b = z;
        this.f38724c = new CopyOnWriteArrayList();
    }

    /* JADX INFO: renamed from: d */
    public final void m11514d() throws Exception {
        boolean zIsTerminated;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f38724c;
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                copyOnWriteArrayList.clear();
                ArrayList arrayList = this.f38722a;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((pr5) obj).m7208e();
                }
                arrayList.clear();
                return;
            }
            AutoCloseable autoCloseable = (AutoCloseable) it.next();
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else if (autoCloseable instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (i == 0) {
                                executorService.shutdownNow();
                                i = 1;
                            }
                        }
                    }
                    if (i != 0) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    px7.m8572i();
                    return;
                }
                ((MediaDrm) autoCloseable).release();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11515e(boolean z) {
        this.f38723b = z;
        ArrayList arrayList = this.f38722a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pr5 pr5Var = (pr5) obj;
            pr5Var.m7209f(pr5Var.f27738e && z);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh0(Object obj, byte b) {
        this(false);
        this.f38725d = b;
        this.f38726e = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wh0(C0690sk c0690sk) {
        this(true);
        this.f38725d = (byte) 3;
        this.f38726e = c0690sk;
    }

    /* JADX INFO: renamed from: a */
    public final void m11511a() {
    }

    /* JADX INFO: renamed from: b */
    public final void m11512b(uh0 uh0Var) {
    }

    /* JADX INFO: renamed from: c */
    public final void m11513c(uh0 uh0Var) {
    }
}
