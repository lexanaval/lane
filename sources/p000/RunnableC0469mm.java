package p000;

import android.content.Context;
import android.content.Intent;
import com.skiy.lane.player.NativeLaneMediaSessionService;

/* JADX INFO: renamed from: mm */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0469mm implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22422i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0543om f22423j;

    public /* synthetic */ RunnableC0469mm(C0543om c0543om, byte b) {
        this.f22422i = b;
        this.f22423j = c0543om;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f22422i;
        C0543om c0543om = this.f22423j;
        switch (b) {
            case 0:
                c0543om.m8089d();
                break;
            default:
                if (c0543om.f25857a.f38751j.getValue() == null) {
                    c0543om.f25869m = false;
                    Context context = c0543om.f25860d;
                    context.stopService(new Intent(context, (Class<?>) NativeLaneMediaSessionService.class));
                }
                break;
        }
    }
}
