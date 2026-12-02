package p000;

import android.content.res.AssetFileDescriptor;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m34 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f20779a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20780b;

    public /* synthetic */ m34(Object obj, byte b) {
        this.f20779a = b;
        this.f20780b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.f20779a;
        Object obj = this.f20780b;
        switch (b) {
            case 0:
                return new n34((JsReplyProxyBoundaryInterface) obj);
            default:
                return (AssetFileDescriptor) obj;
        }
    }
}
