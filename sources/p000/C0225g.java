package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: g */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0225g extends CancellationException {

    /* JADX INFO: renamed from: i */
    public final transient Object f10285i;

    public C0225g(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f10285i = obj;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
