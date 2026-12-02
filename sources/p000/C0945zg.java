package p000;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: renamed from: zg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0945zg implements InterfaceC0523o2 {

    /* JADX INFO: renamed from: a */
    public final AccessibilityManager f43328a;

    public C0945zg(Context context) {
        Object systemService = context.getSystemService("accessibility");
        systemService.getClass();
        this.f43328a = (AccessibilityManager) systemService;
    }
}
