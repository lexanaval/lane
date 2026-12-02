package p000;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class w55 {

    /* JADX INFO: renamed from: a */
    public final MediaSession f38235a;

    /* JADX INFO: renamed from: b */
    public final v55 f38236b;

    /* JADX INFO: renamed from: c */
    public final c65 f38237c;

    /* JADX INFO: renamed from: e */
    public final Bundle f38239e;

    /* JADX INFO: renamed from: g */
    public ua6 f38241g;

    /* JADX INFO: renamed from: h */
    public ArrayList f38242h;

    /* JADX INFO: renamed from: i */
    public y45 f38243i;

    /* JADX INFO: renamed from: j */
    public int f38244j;

    /* JADX INFO: renamed from: k */
    public int f38245k;

    /* JADX INFO: renamed from: l */
    public u55 f38246l;

    /* JADX INFO: renamed from: m */
    public i75 f38247m;

    /* JADX INFO: renamed from: d */
    public final Object f38238d = new Object();

    /* JADX INFO: renamed from: f */
    public final RemoteCallbackList f38240f = new RemoteCallbackList();

    public w55(Context context, String str, Bundle bundle) {
        MediaSession mediaSessionMo11392a = mo11392a(context, str, bundle);
        this.f38235a = mediaSessionMo11392a;
        v55 v55Var = new v55(this);
        this.f38236b = v55Var;
        this.f38237c = new c65(mediaSessionMo11392a.getSessionToken(), v55Var);
        this.f38239e = bundle;
        mediaSessionMo11392a.setFlags(3);
    }

    /* JADX INFO: renamed from: a */
    public MediaSession mo11392a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    /* JADX INFO: renamed from: b */
    public i75 mo11393b() {
        i75 i75Var;
        synchronized (this.f38238d) {
            i75Var = this.f38247m;
        }
        return i75Var;
    }

    /* JADX INFO: renamed from: c */
    public void mo11394c(i75 i75Var) {
        synchronized (this.f38238d) {
            this.f38247m = i75Var;
        }
    }
}
