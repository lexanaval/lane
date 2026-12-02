package p000;

import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: jn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0358jn implements vp3 {

    /* JADX INFO: renamed from: i */
    public volatile boolean f16459i;

    /* JADX INFO: renamed from: j */
    public final Serializable f16460j;

    /* JADX INFO: renamed from: k */
    public Serializable f16461k;

    public C0358jn() {
        this.f16459i = false;
        this.f16460j = new ConcurrentHashMap();
        this.f16461k = new LinkedBlockingQueue();
    }

    @Override // p000.vp3
    /* JADX INFO: renamed from: g */
    public final synchronized qt4 mo5766g(String str) {
        tn8 tn8Var;
        tn8Var = (tn8) ((ConcurrentHashMap) this.f16460j).get(str);
        if (tn8Var == null) {
            tn8Var = new tn8(str, (LinkedBlockingQueue) this.f16461k, this.f16459i);
            ((ConcurrentHashMap) this.f16460j).put(str, tn8Var);
        }
        return tn8Var;
    }

    public C0358jn(C0308i8 c0308i8) {
        this.f16460j = c0308i8;
    }
}
