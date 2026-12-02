package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import com.skiy.lane.player.NativeLaneMediaSessionService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j55 {

    /* JADX INFO: renamed from: l */
    public static final AtomicReference f15723l = new AtomicReference(null);

    /* JADX INFO: renamed from: a */
    public final Context f15724a;

    /* JADX INFO: renamed from: b */
    public final qn1 f15725b;

    /* JADX INFO: renamed from: c */
    public l55 f15726c;

    /* JADX INFO: renamed from: d */
    public PendingIntent f15727d;

    /* JADX INFO: renamed from: e */
    public final Bundle f15728e;

    /* JADX INFO: renamed from: f */
    public final Bundle f15729f;

    /* JADX INFO: renamed from: g */
    public tx0 f15730g;

    /* JADX INFO: renamed from: h */
    public final fl7 f15731h;

    /* JADX INFO: renamed from: i */
    public final fl7 f15732i;

    /* JADX INFO: renamed from: j */
    public final fl7 f15733j;

    /* JADX INFO: renamed from: k */
    public boolean f15734k;

    public j55(NativeLaneMediaSessionService nativeLaneMediaSessionService, qn1 qn1Var) {
        i55 i55Var = new i55();
        Context applicationContext = nativeLaneMediaSessionService.getApplicationContext();
        applicationContext.getClass();
        this.f15724a = applicationContext;
        this.f15725b = qn1Var;
        du4.m2555o(((bc6) qn1Var.f17149j).mo1026H());
        this.f15726c = i55Var;
        this.f15728e = new Bundle();
        this.f15729f = new Bundle();
        js3 js3Var = ms3.f22705j;
        fl7 fl7Var = fl7.f9570m;
        this.f15731h = fl7Var;
        this.f15732i = fl7Var;
        this.f15733j = fl7Var;
    }
}
