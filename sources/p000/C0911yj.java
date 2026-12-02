package p000;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* JADX INFO: renamed from: yj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0911yj {

    /* JADX INFO: renamed from: a */
    public static final C0911yj f41956a = new C0911yj();

    /* JADX INFO: renamed from: a */
    public final void m12653a(View view, kt6 kt6Var) {
        Context context = view.getContext();
        PointerIcon systemIcon = kt6Var instanceof C0470mn ? PointerIcon.getSystemIcon(context, ((C0470mn) kt6Var).f22494b) : PointerIcon.getSystemIcon(context, 1000);
        if (z14.m12812k(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
