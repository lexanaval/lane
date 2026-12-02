package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eo8 implements do8, Serializable {

    /* JADX INFO: renamed from: i */
    public final transient Object f8138i = new Object();

    /* JADX INFO: renamed from: j */
    public final do8 f8139j;

    /* JADX INFO: renamed from: k */
    public volatile transient boolean f8140k;

    /* JADX INFO: renamed from: l */
    public transient Object f8141l;

    public eo8(do8 do8Var) {
        this.f8139j = do8Var;
    }

    @Override // p000.do8
    public final Object get() {
        if (!this.f8140k) {
            synchronized (this.f8138i) {
                if (!this.f8140k) {
                    Object obj = this.f8139j.get();
                    this.f8141l = obj;
                    this.f8140k = true;
                    return obj;
                }
            }
        }
        return this.f8141l;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.f8140k) {
            obj = "<supplier that returned " + this.f8141l + ">";
        } else {
            obj = this.f8139j;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
