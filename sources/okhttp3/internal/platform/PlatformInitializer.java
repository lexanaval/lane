package okhttp3.internal.platform;

import android.content.Context;
import java.util.List;
import p000.fn1;
import p000.my3;
import p000.r36;
import p000.wn2;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class PlatformInitializer implements my3 {
    @Override // p000.my3
    /* JADX INFO: renamed from: a */
    public final List mo499a() {
        return wn2.f38991i;
    }

    @Override // p000.my3
    /* JADX INFO: renamed from: b */
    public final Object mo500b(Context context) {
        context.getClass();
        r36 r36Var = r36.f29918a;
        Object obj = r36.f29918a;
        fn1 fn1Var = obj != null ? (fn1) obj : null;
        if (fn1Var != null) {
            fn1Var.mo3029a(context);
        }
        return r36.f29918a;
    }
}
