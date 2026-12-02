package p000;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i61 implements j61 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13824i;

    /* JADX INFO: renamed from: j */
    public final Object f13825j;

    public /* synthetic */ i61(Object obj, byte b) {
        this.f13824i = b;
        this.f13825j = obj;
    }

    @Override // p000.j61
    /* JADX INFO: renamed from: a */
    public final void mo3286a(Throwable th) {
        byte b = this.f13824i;
        Object obj = this.f13825j;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((y73) obj).mo37c(th);
                break;
            default:
                ((z92) obj).mo1627a();
                break;
        }
    }

    public final String toString() {
        byte b = this.f13824i;
        Object obj = this.f13825j;
        switch (b) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((y73) obj).getClass().getSimpleName() + '@' + iz1.m5334B(this) + ']';
            default:
                return "DisposeOnCancel[" + ((z92) obj) + ']';
        }
    }
}
