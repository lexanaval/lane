package p000;

import android.os.Bundle;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class na3 {

    /* JADX INFO: renamed from: a */
    public final Bundle f23476a;

    /* JADX INFO: renamed from: b */
    public final Bundle f23477b;

    /* JADX INFO: renamed from: c */
    public final Set f23478c;

    public na3(Bundle bundle, Bundle bundle2, Set set) {
        this.f23476a = bundle;
        this.f23477b = bundle2;
        this.f23478c = set;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", true);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", true);
        bundle.putInt("androidx.credentials.BUNDLE_KEY_TYPE_PRIORITY_VALUE", 2000);
        bundle2.putInt("androidx.credentials.BUNDLE_KEY_TYPE_PRIORITY_VALUE", 2000);
    }
}
