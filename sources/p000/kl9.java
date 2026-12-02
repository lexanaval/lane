package p000;

import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kl9 {
    /* JADX INFO: renamed from: a */
    public static rg2 m6330a(WebSettings webSettings) {
        try {
            return new rg2((WebSettingsBoundaryInterface) hz0.m4774f0(WebSettingsBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) tl9.f34357a.f5083j).convertSettings(webSettings)), (byte) 26);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e);
            return new ll9(null, (byte) 26);
        }
    }
}
