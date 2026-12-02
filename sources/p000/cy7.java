package p000;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cy7 implements dy7 {

    /* JADX INFO: renamed from: i */
    public final ScrollFeedbackProvider f5276i;

    public cy7(NestedScrollView nestedScrollView) {
        this.f5276i = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // p000.dy7
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.f5276i.onScrollLimit(i, i2, i3, z);
    }

    @Override // p000.dy7
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.f5276i.onScrollProgress(i, i2, i3, i4);
    }
}
