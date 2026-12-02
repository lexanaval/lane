package p000;

import android.os.Build;
import android.view.SoundEffectConstants;

/* JADX INFO: renamed from: ej */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0171ej implements m83 {

    /* JADX INFO: renamed from: i */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f7790i;

    public C0171ej(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        this.f7790i = viewTreeObserverOnGlobalLayoutListenerC0429lj;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = ((az2) obj).f1869a;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Integer numM4798c = hz2.m4798c(b);
        if (numM4798c != null) {
            int iIntValue = numM4798c.intValue();
            this.f7790i.playSoundEffect(Build.VERSION.SDK_INT >= 31 ? C0219fu.f9996a.m3665a(iIntValue, zBooleanValue) : SoundEffectConstants.getContantForFocusDirection(iIntValue));
        }
        return dc9.f5870a;
    }
}
