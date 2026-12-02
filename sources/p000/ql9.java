package p000;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ql9 extends AbstractC0553ow {

    /* JADX INFO: renamed from: d */
    public final Pattern f28968d;

    public ql9() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f28968d = Pattern.compile("\\A\\d+");
    }

    @Override // p000.AbstractC0553ow
    /* JADX INFO: renamed from: b */
    public final boolean mo8199b() {
        boolean zMo8199b = super.mo8199b();
        if (!zMo8199b || Build.VERSION.SDK_INT >= 29) {
            return zMo8199b;
        }
        WeakHashMap weakHashMap = pl9.f27482a;
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        if (currentWebViewPackage == null) {
            return false;
        }
        Matcher matcher = this.f28968d.matcher(currentWebViewPackage.versionName);
        return matcher.find() && Integer.parseInt(currentWebViewPackage.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
