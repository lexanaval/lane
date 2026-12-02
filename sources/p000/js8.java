package p000;

import android.graphics.drawable.Drawable;
import android.view.textclassifier.TextClassification;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class js8 extends tr8 {

    /* JADX INFO: renamed from: b */
    public final TextClassification f16747b;

    /* JADX INFO: renamed from: c */
    public final int f16748c;

    /* JADX INFO: renamed from: d */
    public final Drawable f16749d;

    public js8(Object obj, TextClassification textClassification, int i, Drawable drawable) {
        super(obj);
        this.f16747b = textClassification;
        this.f16748c = i;
        this.f16749d = drawable;
    }

    public final String toString() {
        return "TextContextMenuTextClassificationItem(key=" + this.f34580a + ", textClassification=" + this.f16747b + ", index=" + this.f16748c + ", icon=" + this.f16749d + ")";
    }
}
