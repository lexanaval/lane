package p000;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: renamed from: yx */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0925yx implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ TextView f42484i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Typeface f42485j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f42486k;

    public RunnableC0925yx(TextView textView, Typeface typeface, int i) {
        this.f42484i = textView;
        this.f42485j = typeface;
        this.f42486k = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42484i.setTypeface(this.f42485j, this.f42486k);
    }
}
