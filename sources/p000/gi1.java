package p000;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gi1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f11132m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ji1 f11133n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ScrollCaptureSession f11134o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Rect f11135p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Consumer f11136q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi1(ji1 ji1Var, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, nn1 nn1Var) {
        super(2, nn1Var);
        this.f11133n = ji1Var;
        this.f11134o = scrollCaptureSession;
        this.f11135p = rect;
        this.f11136q = consumer;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((gi1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new gi1(this.f11133n, this.f11134o, this.f11135p, this.f11136q, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f11132m;
        if (!z) {
            yy4.m12769w(obj);
            ScrollCaptureSession scrollCaptureSession = this.f11134o;
            Rect rect = this.f11135p;
            t04 t04Var = new t04(rect.left, rect.top, rect.right, rect.bottom);
            this.f11132m = true;
            obj = this.f11133n.m5706a(scrollCaptureSession, t04Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        this.f11136q.accept(v15.m10878J((t04) obj));
        return dc9.f5870a;
    }
}
