package p000;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: ky */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0407ky extends C0370jy {
    @Override // p000.C0370jy, p000.AbstractC0444ly
    /* JADX INFO: renamed from: a */
    public void mo5892a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // p000.AbstractC0444ly
    /* JADX INFO: renamed from: b */
    public boolean mo6418b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
