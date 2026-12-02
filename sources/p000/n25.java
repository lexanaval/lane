package p000;

import android.content.Context;
import android.media.session.MediaController;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class n25 {

    /* JADX INFO: renamed from: a */
    public final MediaController f23144a;

    /* JADX INFO: renamed from: b */
    public final Object f23145b = new Object();

    /* JADX INFO: renamed from: c */
    public final ArrayList f23146c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final HashMap f23147d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final c65 f23148e;

    public n25(Context context, c65 c65Var) {
        this.f23148e = c65Var;
        MediaController mediaController = new MediaController(context, c65Var.f3763j);
        this.f23144a = mediaController;
        if (c65Var.m1594a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new pr1(this));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7412a() {
        cq3 cq3VarM1594a = this.f23148e.m1594a();
        if (cq3VarM1594a == null) {
            return;
        }
        ArrayList arrayList = this.f23146c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s35 s35Var = (s35) obj;
            m25 m25Var = new m25(s35Var);
            this.f23147d.put(s35Var, m25Var);
            s35Var.getClass();
            try {
                cq3VarM1594a.mo538d0(m25Var);
                s35Var.m9572a(13, null);
            } catch (RemoteException | SecurityException e) {
                C0863x8.m11927B("MediaControllerCompat", "Dead object in registerCallback.", e);
            }
        }
        arrayList.clear();
    }
}
