package p000;

import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import com.skiy.lane.player.NativeLaneMediaSessionService;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: renamed from: lh */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0427lh extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f19752a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19753b;

    public /* synthetic */ C0427lh(Object obj, byte b) {
        this.f19752a = b;
        this.f19753b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C0396kn c0396kn;
        KeyEvent keyEventM12776a;
        byte b = this.f19752a;
        Object obj = this.f19753b;
        switch (b) {
            case 0:
                C0464mh c0464mh = (C0464mh) obj;
                c0464mh.f22224c.execute(new RunnableC0390kh(c0464mh, (byte) 2));
                break;
            case 1:
                C0543om c0543om = (C0543om) obj;
                if (z14.m12812k(intent != null ? intent.getAction() : null, "android.media.AUDIO_BECOMING_NOISY")) {
                    C0433ln c0433ln = c0543om.f25858b;
                    if (c0433ln != null && (c0396kn = (C0396kn) c0433ln.f20072d.getValue()) != null && c0433ln.f20070b.m1609h(c0396kn.f18288c)) {
                        c0433ln.m6921a(c0396kn, 224, null, 1);
                    }
                    c0543om.f25857a.f38732A.mo240b();
                }
                break;
            case 2:
                C0250go c0250go = (C0250go) obj;
                if (!c0250go.f11545m) {
                    c0250go.f11551s = !ValueAnimator.areAnimatorsEnabled();
                    c0250go.m4216e();
                }
                break;
            case 3:
                ((y47) obj).mo3253d(dc9.f5870a);
                break;
            case 4:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (keyEventM12776a = yz1.m12776a(intent)) != null) {
                    ((n25) ((vk1) ((h75) obj).f12316o.f5581k).f37208i).f23144a.dispatchMediaButtonEvent(keyEventM12776a);
                    break;
                }
                break;
            default:
                context.getClass();
                intent.getClass();
                NativeLaneMediaSessionService nativeLaneMediaSessionService = (NativeLaneMediaSessionService) obj;
                WeakReference weakReference = NativeLaneMediaSessionService.f4875B;
                nativeLaneMediaSessionService.m1987r();
                if (!z14.m12812k(intent.getAction(), "android.intent.action.USER_PRESENT")) {
                    nativeLaneMediaSessionService.m1986q((q86) nativeLaneMediaSessionService.m1984o().f38750i.getValue(), true);
                }
                break;
        }
    }
}
