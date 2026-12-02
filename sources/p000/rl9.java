package p000;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rl9 extends C0516nw {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ byte f30711e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rl9(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.f30711e = b;
    }

    @Override // p000.AbstractC0553ow
    /* JADX INFO: renamed from: b */
    public final boolean mo8199b() {
        switch (this.f30711e) {
            case 0:
                if (!super.mo8199b()) {
                    return false;
                }
                WeakHashMap weakHashMap = pl9.f27482a;
                PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
                if (currentWebViewPackage != null) {
                    return (Build.VERSION.SDK_INT >= 28 ? gn1.m4183g(currentWebViewPackage) : (long) currentWebViewPackage.versionCode) >= 636700000;
                }
                return false;
            case 1:
                if (!super.mo8199b() || !sl9.m9895b("MULTI_PROCESS")) {
                    return false;
                }
                WeakHashMap weakHashMap2 = pl9.f27482a;
                if (sl9.f32523c.mo8199b()) {
                    return ul9.f35870a.getStatics().isMultiProcessEnabled();
                }
                throw sl9.m9894a();
            default:
                if (sl9.m9895b("MULTI_PROFILE")) {
                    return super.mo8199b();
                }
                return false;
        }
    }
}
