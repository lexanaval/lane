package p000;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jr8 {

    /* JADX INFO: renamed from: a */
    public static final Layout.Alignment f16712a;

    /* JADX INFO: renamed from: b */
    public static final Layout.Alignment f16713b;

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (z14.m12812k(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (z14.m12812k(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f16712a = alignment;
        f16713b = alignment2;
    }
}
