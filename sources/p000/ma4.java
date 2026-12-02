package p000;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ma4 extends LinkedHashMap {

    /* JADX INFO: renamed from: i */
    public final v84 f21107i;

    /* JADX INFO: renamed from: j */
    public final wl5 f21108j;

    /* JADX INFO: renamed from: k */
    public final byte f21109k;

    /* JADX WARN: Multi-variable type inference failed */
    public ma4(v84 v84Var, wl5 wl5Var, int i) {
        super(10, 0.75f, true);
        this.f21107i = v84Var;
        this.f21108j = wl5Var;
        this.f21109k = i;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object objMo37c;
        if (this.f21109k == 0) {
            return this.f21107i.mo37c(obj);
        }
        synchronized (this) {
            objMo37c = super.get(obj);
            if (objMo37c == null) {
                objMo37c = this.f21107i.mo37c(obj);
                put(obj, objMo37c);
            }
        }
        return objMo37c;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        entry.getClass();
        boolean z = super.size() > this.f21109k;
        if (z) {
            this.f21108j.mo37c(entry.getValue());
        }
        return z;
    }
}
