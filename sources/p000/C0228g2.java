package p000;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: g2 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0228g2 extends ClickableSpan {

    /* JADX INFO: renamed from: i */
    public final int f10362i;

    /* JADX INFO: renamed from: j */
    public final C0931z2 f10363j;

    /* JADX INFO: renamed from: k */
    public final int f10364k;

    public C0228g2(int i, C0931z2 c0931z2, int i2) {
        this.f10362i = i;
        this.f10363j = c0931z2;
        this.f10364k = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f10362i);
        this.f10363j.f42726a.performAction(this.f10364k, bundle);
    }
}
