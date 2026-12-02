package p000;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sn1 {
    private volatile /* synthetic */ Object current = xn2.f40641i;

    static {
        AtomicReferenceFieldUpdater.newUpdater(sn1.class, Object.class, "current");
    }

    /* JADX INFO: renamed from: a */
    public final Object m9906a(Object obj) {
        return ((Map) this.current).get(obj);
    }
}
