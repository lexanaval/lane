package p000;

import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class je3 {
    /* JADX INFO: renamed from: A */
    public static /* bridge */ /* synthetic */ boolean m5651A(Object obj) {
        return obj instanceof JoinOrSplitGesture;
    }

    /* JADX INFO: renamed from: B */
    public static /* bridge */ /* synthetic */ boolean m5652B(Object obj) {
        return obj instanceof DeleteGesture;
    }

    /* JADX INFO: renamed from: C */
    public static /* bridge */ /* synthetic */ boolean m5653C(Object obj) {
        return obj instanceof SelectRangeGesture;
    }

    /* JADX INFO: renamed from: D */
    public static /* bridge */ /* synthetic */ boolean m5654D(Object obj) {
        return obj instanceof DeleteRangeGesture;
    }

    /* JADX INFO: renamed from: i */
    public static /* bridge */ /* synthetic */ DeleteGesture m5663i(Object obj) {
        return (DeleteGesture) obj;
    }

    /* JADX INFO: renamed from: j */
    public static /* bridge */ /* synthetic */ HandwritingGesture m5664j(Object obj) {
        return (HandwritingGesture) obj;
    }

    /* JADX INFO: renamed from: k */
    public static /* bridge */ /* synthetic */ InsertGesture m5665k(Object obj) {
        return (InsertGesture) obj;
    }

    /* JADX INFO: renamed from: l */
    public static /* bridge */ /* synthetic */ JoinOrSplitGesture m5666l(Object obj) {
        return (JoinOrSplitGesture) obj;
    }

    /* JADX INFO: renamed from: m */
    public static /* bridge */ /* synthetic */ RemoveSpaceGesture m5667m(Object obj) {
        return (RemoveSpaceGesture) obj;
    }

    /* JADX INFO: renamed from: n */
    public static /* bridge */ /* synthetic */ SelectGesture m5668n(Object obj) {
        return (SelectGesture) obj;
    }

    /* JADX INFO: renamed from: o */
    public static /* bridge */ /* synthetic */ SelectRangeGesture m5669o(Object obj) {
        return (SelectRangeGesture) obj;
    }

    /* JADX INFO: renamed from: r */
    public static /* bridge */ /* synthetic */ boolean m5672r(Object obj) {
        return obj instanceof InsertGesture;
    }

    /* JADX INFO: renamed from: x */
    public static /* bridge */ /* synthetic */ HandwritingGesture m5678x(Object obj) {
        return (HandwritingGesture) obj;
    }

    /* JADX INFO: renamed from: y */
    public static /* bridge */ /* synthetic */ boolean m5679y(Object obj) {
        return obj instanceof RemoveSpaceGesture;
    }
}
