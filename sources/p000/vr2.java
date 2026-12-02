package p000;

import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vr2 {

    /* JADX INFO: renamed from: c */
    public static final C0769up f37478c = new C0769up(14);

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap f37479d = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f37480a;

    /* JADX INFO: renamed from: b */
    public final d65 f37481b;

    public vr2(String str, boolean z) {
        ReentrantLock reentrantLock;
        synchronized (f37478c) {
            LinkedHashMap linkedHashMap = f37479d;
            Object reentrantLock2 = linkedHashMap.get(str);
            if (reentrantLock2 == null) {
                reentrantLock2 = new ReentrantLock();
                linkedHashMap.put(str, reentrantLock2);
            }
            reentrantLock = (ReentrantLock) reentrantLock2;
        }
        this.f37480a = reentrantLock;
        this.f37481b = z ? new d65(str) : null;
    }
}
