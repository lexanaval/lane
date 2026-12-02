package p000;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* JADX INFO: renamed from: vj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTranslationCallbackC0800vj implements ViewTranslationCallback {

    /* JADX INFO: renamed from: a */
    public static final ViewTranslationCallbackC0800vj f37152a = new ViewTranslationCallbackC0800vj();

    public final boolean onClearTranslation(View view) {
        w73 w73Var;
        view.getClass();
        ViewOnAttachStateChangeListenerC0283hk contentCaptureManager$ui = ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f12929m = EnumC0136dk.f6265i;
        n04 n04VarM4581c = contentCaptureManager$ui.m4581c();
        Object[] objArr = n04VarM4581c.f23083c;
        long[] jArr = n04VarM4581c.f23081a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        xe5 xe5Var = ((j38) objArr[(i << 3) + i3]).f15647a.f12124d.f3627i;
                        Object objM12116g = xe5Var.m12116g(l38.f19056E);
                        if (objM12116g == null) {
                            objM12116g = null;
                        }
                        if (objM12116g != null) {
                            Object objM12116g2 = xe5Var.m12116g(b38.f2028n);
                            C0191f2 c0191f2 = (C0191f2) (objM12116g2 != null ? objM12116g2 : null);
                            if (c0191f2 != null && (w73Var = (w73) c0191f2.f8732b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onHideTranslation(View view) {
        y73 y73Var;
        view.getClass();
        ViewOnAttachStateChangeListenerC0283hk contentCaptureManager$ui = ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f12929m = EnumC0136dk.f6265i;
        n04 n04VarM4581c = contentCaptureManager$ui.m4581c();
        Object[] objArr = n04VarM4581c.f23083c;
        long[] jArr = n04VarM4581c.f23081a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        xe5 xe5Var = ((j38) objArr[(i << 3) + i3]).f15647a.f12124d.f3627i;
                        Object objM12116g = xe5Var.m12116g(l38.f19056E);
                        if (objM12116g == null) {
                            objM12116g = null;
                        }
                        if (z14.m12812k(objM12116g, Boolean.TRUE)) {
                            Object objM12116g2 = xe5Var.m12116g(b38.f2027m);
                            C0191f2 c0191f2 = (C0191f2) (objM12116g2 != null ? objM12116g2 : null);
                            if (c0191f2 != null && (y73Var = (y73) c0191f2.f8732b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onShowTranslation(View view) {
        y73 y73Var;
        view.getClass();
        ViewOnAttachStateChangeListenerC0283hk contentCaptureManager$ui = ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f12929m = EnumC0136dk.f6266j;
        n04 n04VarM4581c = contentCaptureManager$ui.m4581c();
        Object[] objArr = n04VarM4581c.f23083c;
        long[] jArr = n04VarM4581c.f23081a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        xe5 xe5Var = ((j38) objArr[(i << 3) + i3]).f15647a.f12124d.f3627i;
                        Object objM12116g = xe5Var.m12116g(l38.f19056E);
                        if (objM12116g == null) {
                            objM12116g = null;
                        }
                        if (z14.m12812k(objM12116g, Boolean.FALSE)) {
                            Object objM12116g2 = xe5Var.m12116g(b38.f2027m);
                            C0191f2 c0191f2 = (C0191f2) (objM12116g2 != null ? objM12116g2 : null);
                            if (c0191f2 != null && (y73Var = (y73) c0191f2.f8732b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
