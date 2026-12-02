package p000;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ej4 implements gb7 {

    /* JADX INFO: renamed from: a */
    public volatile Set f7836a;

    /* JADX INFO: renamed from: b */
    public volatile Set f7837b;

    @Override // p000.gb7
    public final Object get() {
        if (this.f7837b == null) {
            synchronized (this) {
                if (this.f7837b == null) {
                    this.f7837b = Collections.newSetFromMap(new ConcurrentHashMap());
                    synchronized (this) {
                        try {
                            Iterator it = this.f7836a.iterator();
                            while (it.hasNext()) {
                                this.f7837b.add(((gb7) it.next()).get());
                            }
                            this.f7836a = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
        return Collections.unmodifiableSet(this.f7837b);
    }
}
