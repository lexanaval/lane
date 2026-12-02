package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wm2 implements e12 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ qn4 f38961i;

    public wm2(EmojiCompatInitializer emojiCompatInitializer, qn4 qn4Var) {
        this.f38961i = qn4Var;
    }

    @Override // p000.e12
    /* JADX INFO: renamed from: l */
    public final void mo2728l(mn4 mn4Var) {
        (Build.VERSION.SDK_INT >= 28 ? uj1.m10722a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new f61((byte) 1), 500L);
        this.f38961i.m8805f(this);
    }
}
