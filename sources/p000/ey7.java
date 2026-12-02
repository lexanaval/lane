package p000;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ey7 {

    /* JADX INFO: renamed from: a */
    public final dy7 f8596a;

    public ey7(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f8596a = new cy7(nestedScrollView);
        } else {
            this.f8596a = new gm7((byte) 2);
        }
    }
}
