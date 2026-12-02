package p000;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mu1 implements ThreadFactory {

    /* JADX INFO: renamed from: e */
    public static final ThreadFactory f22776e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a */
    public final AtomicLong f22777a = new AtomicLong();

    /* JADX INFO: renamed from: b */
    public final String f22778b;

    /* JADX INFO: renamed from: c */
    public final byte f22779c;

    /* JADX INFO: renamed from: d */
    public final StrictMode.ThreadPolicy f22780d;

    /* JADX WARN: Multi-variable type inference failed */
    public mu1(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        this.f22778b = str;
        this.f22779c = i;
        this.f22780d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f22776e.newThread(new RunnableC0172ek((Object) this, (Object) runnable, (byte) 16));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(this.f22778b + " Thread #" + this.f22777a.getAndIncrement());
        return threadNewThread;
    }
}
