package p000;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pa1 implements Closeable {

    /* JADX INFO: renamed from: i */
    public final i90 f26991i;

    /* JADX INFO: renamed from: j */
    public final Object f26992j;

    /* JADX INFO: renamed from: k */
    public final y73 f26993k;

    /* JADX INFO: renamed from: l */
    public w73 f26994l;

    public pa1(i90 i90Var, Object obj, y73 y73Var) {
        i90Var.getClass();
        obj.getClass();
        this.f26991i = i90Var;
        this.f26992j = obj;
        this.f26993k = y73Var;
        this.f26994l = new gp0((byte) 20);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f26994l.mo240b();
    }
}
